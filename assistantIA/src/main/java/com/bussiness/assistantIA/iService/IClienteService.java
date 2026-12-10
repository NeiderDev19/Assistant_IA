package com.bussiness.assistantIA.iService;

import com.bussiness.assistantIA.model.Cliente;

public interface IClienteService {

    Cliente buscarClientePorDocumento(String documento);

}
