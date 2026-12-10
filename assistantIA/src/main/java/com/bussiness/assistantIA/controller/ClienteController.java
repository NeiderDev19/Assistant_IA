package com.bussiness.assistantIA.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bussiness.assistantIA.iService.IClienteService;
import com.bussiness.assistantIA.model.Cliente;

import lombok.AllArgsConstructor;

@RestController 
@RequestMapping ("/clientes")
@AllArgsConstructor 
public class ClienteController {

    private final IClienteService clienteService;

    @GetMapping("/{documento}")
    public Cliente obtenerClientePorDocumento(@PathVariable String documento) {
        return clienteService.buscarClientePorDocumento(documento);
    }

}
