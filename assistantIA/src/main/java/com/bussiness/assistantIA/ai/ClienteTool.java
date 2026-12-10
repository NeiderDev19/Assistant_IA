package com.bussiness.assistantIA.ai;

import org.springframework.stereotype.Component;

import com.bussiness.assistantIA.model.Cliente;
import com.bussiness.assistantIA.service.ClienteService;

import lombok.AllArgsConstructor;


@Component 
@AllArgsConstructor 
public class ClienteTool {

    private final ClienteService clienteService;

    public Cliente buscarClientePorDocumento(String documento) {
        return clienteService.buscarClientePorDocumento(documento);
    }



}
