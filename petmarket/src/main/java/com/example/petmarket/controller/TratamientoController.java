package com.example.petmarket.controller;

import com.example.petmarket.model.Tratamiento;
import com.example.petmarket.repository.TratamientoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tratamientos")
public class TratamientoController {

    private final TratamientoRepository tratamientoRepository;

    public TratamientoController(TratamientoRepository tratamientoRepository) {
        this.tratamientoRepository = tratamientoRepository;
    }

    @GetMapping
    public List<Tratamiento> listar() {
        return tratamientoRepository.findAll();
    }

    @PostMapping
    public Tratamiento guardar(@RequestBody Tratamiento tratamiento) {
        return tratamientoRepository.save(tratamiento);
    }

    @GetMapping("/{id}")
    public Tratamiento buscarPorId(@PathVariable Integer id) {
        return tratamientoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        tratamientoRepository.deleteById(id);
    }
}
