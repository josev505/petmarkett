package com.example.petmarket.service;

import com.example.petmarket.model.Tratamiento;
import com.example.petmarket.repository.TratamientoRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TratamientoService {
    private final TratamientoRepository tratamientoRepository;

    public TratamientoService(TratamientoRepository tratamientoRepository){
        this.tratamientoRepository = tratamientoRepository;
    }

    public List<Tratamiento> listarTodas(){
        return tratamientoRepository.findAll();
    }

    public Optional<Tratamiento> buscarPorId(Integer id){
        return tratamientoRepository.findById(id);
    }

    public Tratamiento crearTratamiento(Tratamiento tratamiento){
        return tratamientoRepository.save(tratamiento);
    }

    public Tratamiento actualizarTratamiento(Integer id, Tratamiento tratamiento){
        tratamiento.setId(id);
        return tratamientoRepository.save(tratamiento);
    }

    public void eliminarTratamiento(Integer id){
        tratamientoRepository.deleteById(id);
    }
}
