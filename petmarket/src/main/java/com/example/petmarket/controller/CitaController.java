package com.example.petmarket.controller;

import com.example.petmarket.model.Cita;
import com.example.petmarket.repository.CitaRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {

    private final CitaRepository citaRepository;

    public CitaController(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    @GetMapping
    public List<Cita> listar() {
        return citaRepository.findAll();
    }

    @PostMapping
    public Cita guardar(@RequestBody Cita cita) {
        return citaRepository.save(cita);
    }
    @PostMapping("/citas")
    public ResponseEntity<Cita> crearCita(@RequestBody Cita cita) {
        return ResponseEntity.ok(citaRepository.save(cita));
    }

    @GetMapping("/{id}")
    public Cita buscarPorId(@PathVariable Integer id) {
        return citaRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        citaRepository.deleteById(id);
    }
}
