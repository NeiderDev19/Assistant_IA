package com.bussiness.assistantIA.service;

import org.springframework.stereotype.Service;

import com.bussiness.assistantIA.iService.IClienteService;
import com.bussiness.assistantIA.model.Cliente;
import com.bussiness.assistantIA.repository.ClienteRepository;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class ClienteService implements IClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    public Cliente buscarClientePorDocumento(String documento) {
        return clienteRepository.findByDocumento(documento);
    }

    

    

}
