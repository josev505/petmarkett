package com.example.petmarket.service;

import com.example.petmarket.model.Mascota;
import com.example.petmarket.repository.MascotaRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MascotaService {
    private final MascotaRepository mascotaRepository;

    public MascotaService(MascotaRepository mascotaRepository){
        this.mascotaRepository = mascotaRepository;
    }

    public List<Mascota> listarTodas(){
        return mascotaRepository.findAll();
    }

    public Optional<Mascota> buscarPorId(Integer id){
        return mascotaRepository.findById(id);
    }

    public Mascota crearMascota(Mascota mascota){
        return mascotaRepository.save(mascota);
    }

    public Mascota actualizarMascota(Integer id, Mascota mascota){
        mascota.setId(id);
        return mascotaRepository.save(mascota);
    }

    public void eliminarMascota(Integer id){
        mascotaRepository.deleteById(id);
    }
}

