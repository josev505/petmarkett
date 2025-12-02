package com.example.petmarket.service;

import com.example.petmarket.model.Cita;
import com.example.petmarket.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CitaService {
    private final CitaRepository citaRepository;

    public CitaService(CitaRepository citaRepository){
        this.citaRepository = citaRepository;
    }

    public List<Cita> listarTodas(){
        return citaRepository.findAll();
    }

    public Optional<Cita> buscarPorId(Integer id){
        return citaRepository.findById(id);
    }

    public Cita crearCita(Cita cita){
        return citaRepository.save(cita);
    }

    public Cita actualizarCita(Integer id, Cita cita){
        cita.setId(id);
        return citaRepository.save(cita);
    }

    public void eliminarCita(Integer id){
        citaRepository.deleteById(id);
    }
}
