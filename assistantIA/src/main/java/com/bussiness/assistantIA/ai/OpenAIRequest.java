package com.bussiness.assistantIA.ai;

import java.util.List;

public record OpenAIRequest(String model,Object input,List<Tool> tools,
         String previous_response_id
) {

    public record Tool(
            String type,
            String name,
            String description,
            Parameters parameters
    ) {
    }

    public record Parameters(
            String type,
            java.util.Map<String, Object> properties,
            List<String> required
    ) {
    }

    public record FunctionCallOutput(
            String type,
            String call_id,
            String output
    ) {
    }
    

}
