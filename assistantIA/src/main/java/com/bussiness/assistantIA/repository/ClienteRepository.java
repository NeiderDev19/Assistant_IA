package com.bussiness.assistantIA.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bussiness.assistantIA.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Puedes agregar métodos de consulta personalizados aquí si es necesario
    Cliente findByDocumento(String documento);

}
