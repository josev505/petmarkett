package com.example.petmarket.service;

import com.example.petmarket.model.Cliente;
import com.example.petmarket.repository.ClienteRepository;
import org.springframework.stereotype.Service;


import java.util.*;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarTodas(){
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(Integer id){
        return clienteRepository.findById(id);
    }

    public Cliente crearCliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public Cliente actualizarCliente(Integer id, Cliente cliente){
        cliente.setId(id);
        return clienteRepository.save(cliente);
    }

    public void eliminarCliente(Integer id){
        clienteRepository.deleteById(id);
    }
}


