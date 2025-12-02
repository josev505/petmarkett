package com.example.petmarket.service;

import com.example.petmarket.model.Consulta;
import com.example.petmarket.repository.ConsultaRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ConsultaService {
    private final ConsultaRepository consultaRepository;

    public ConsultaService(ConsultaRepository consultaRepository){
        this.consultaRepository = consultaRepository;
    }

    public List<Consulta> listarTodas(){
        return consultaRepository.findAll();
    }

    public Optional<Consulta> buscarPorId(Integer id){
        return consultaRepository.findById(id);
    }

    public Consulta crearConsulta(Consulta consulta){
        return consultaRepository.save(consulta);
    }

    public Consulta actualizarConsulta(Integer id, Consulta consulta){
        consulta.setId(id);
        return consultaRepository.save(consulta);
    }

    public void eliminarConsulta(Integer id){
        consultaRepository.deleteById(id);
    }
}
