package com.bussiness.assistantIA.ai;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.bussiness.assistantIA.dto.AIResponse;
import com.bussiness.assistantIA.iService.AIService;
import com.bussiness.assistantIA.model.Cliente;

import lombok.AllArgsConstructor;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class OpenAIService implements AIService {

    private final RestClient openAIClient;
    private final ObjectMapper objectMapper;
    private final String companyContext;
    private final ClienteTool clienteTool;

    public OpenAIService(RestClient openAIClient, ObjectMapper objectMapper, String companyContext,
            ClienteTool clienteTool) {
        this.openAIClient = openAIClient;
        this.objectMapper = objectMapper;
        this.companyContext = companyContext;
        this.clienteTool = clienteTool;
    }

    @Value("${OPENAI_API_KEY}")
    private String openAIKey;

    @Override
    public AIResponse generateResponse(String message) {
        // Aquí puedes implementar la lógica para generar una respuesta utilizando
        // OpenAI
        String prompt = """
                Información de la empresa:
                %s

                Pregunta del usuario:
                %s
                """.formatted(companyContext, message);

        OpenAIRequest request = new OpenAIRequest(
                "gpt-5.6-luna",
                prompt,
                List.of(consultarClienteTool()), null);

        String response = openAIClient.post().uri("/responses").header("Authorization", "Bearer " + openAIKey)
                .header("Content-Type", "application/json")
                .body(request)
                .retrieve()
                .body(String.class);

        try {
            JsonNode root = objectMapper.readTree(response);

            String responseId = root.path("id").asText();

            System.out.println("RESPONSE ID:");
            System.out.println(responseId);

            JsonNode usage = root.path("usage");

            int inputTokens = usage.path("input_tokens").asInt();
            int outputTokens = usage.path("output_tokens").asInt();
            int totalTokens = usage.path("total_tokens").asInt();

            System.out.println("Input Tokens: " + inputTokens);
            System.out.println("Output Tokens: " + outputTokens);
            System.out.println("Total Tokens: " + totalTokens);

            double inputCost = inputTokens * 0.20 / 1_000_000;
            double outputCost = outputTokens * 1.20 / 1_000_000;
            double totalCost = inputCost + outputCost;

            System.out.println("Total Cost: $" + totalCost);

            JsonNode output = root.path("output");
            System.out.println("OUTPUT COMPLETO:");
            System.out.println(output.toPrettyString());

            for (JsonNode item : output) {

                if ("function_call".equals(item.path("type").asText())) {

                    System.out.println("La IA quiere ejecutar: "
                            + item.path("name").asText());

                    String arguments = item.path("arguments").asText();

                    System.out.println("Argumentos: " + arguments);

                    JsonNode argumentsJson = objectMapper.readTree(arguments);

                    String documento = argumentsJson.path("documento").asText();

                    Cliente cliente = clienteTool.buscarClientePorDocumento(documento);

                    System.out.println("CLIENTE ENCONTRADO:");
                    System.out.println(cliente);

                    String resultadoTool = objectMapper.writeValueAsString(cliente);

                    System.out.println("RESULTADO PARA LA IA:");
                    System.out.println(resultadoTool);

                    String callId = item.path("call_id").asText();

                    OpenAIRequest.FunctionCallOutput functionCallOutput = new OpenAIRequest.FunctionCallOutput(
                            "function_call_output",
                            callId,
                            resultadoTool);

                    OpenAIRequest secondRequest = new OpenAIRequest(
                            "gpt-5.6-luna",
                            List.of(functionCallOutput),
                            null,
                            responseId);

                    String secondResponse = openAIClient.post()
                            .uri("/responses")
                            .header("Authorization", "Bearer " + openAIKey)
                            .header("Content-Type", "application/json")
                            .body(secondRequest)
                            .retrieve()
                            .body(String.class);

                    System.out.println("SEGUNDA RESPUESTA:");
                    System.out.println(secondResponse);

                    JsonNode secondRoot = objectMapper.readTree(secondResponse);

                    JsonNode secondOutput = secondRoot.path("output");

                    for (JsonNode secondItem : secondOutput) {

                        if ("message".equals(secondItem.path("type").asText())) {

                            for (JsonNode contentItem : secondItem.path("content")) {

                                if ("output_text".equals(contentItem.path("type").asText())) {

                                    String finalText = contentItem.path("text").asText();

                                    System.out.println("RESPUESTA FINAL:");
                                    System.out.println(finalText);

                                    return new AIResponse(
                                            finalText,
                                            inputTokens,
                                            outputTokens,
                                            totalTokens,
                                            totalCost);
                                }
                            }
                        }
                    }

                    List<OpenAIRequest.FunctionCallOutput> toolOutputs = List.of(functionCallOutput);

                    System.out.println("CALL ID:");
                    System.out.println(callId);

                    System.out.println("FUNCTION CALL OUTPUT:");
                    System.out.println(objectMapper.writeValueAsString(functionCallOutput));
                }
            }

            String text = "";

            for (JsonNode item : output) {

                if ("message".equals(item.path("type").asText())) {

                    JsonNode content = item.path("content");

                    for (JsonNode contentItem : content) {

                        if ("output_text".equals(contentItem.path("type").asText())) {
                            text = contentItem.path("text").asText();
                            break;
                        }
                    }
                }
            }

            return new AIResponse(text, inputTokens, outputTokens, totalTokens, totalCost);
        } catch (Exception e) {
            throw new RuntimeException("Error parsing OpenAI response", e);
        }
    }

    private OpenAIRequest.Tool consultarClienteTool() {

        return new OpenAIRequest.Tool(
                "function",
                "consultarCliente",
                "Consulta la información de un cliente utilizando su documento.",
                new OpenAIRequest.Parameters(
                        "object",
                        Map.of(
                                "documento", Map.of(
                                        "type", "string",
                                        "description", "Documento del cliente")),
                        List.of("documento")));
    }

}
