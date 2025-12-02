package com.example.petmarket.controller;

import com.example.petmarket.model.Consulta;
import com.example.petmarket.repository.ConsultaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaRepository consultaRepository;

    public ConsultaController(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    @GetMapping
    public List<Consulta> listar() {
        return consultaRepository.findAll();
    }

    @PostMapping
    public Consulta guardar(@RequestBody Consulta consulta) {
        return consultaRepository.save(consulta);
    }

    @GetMapping("/{id}")
    public Consulta buscarPorId(@PathVariable Integer id) {
        return consultaRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        consultaRepository.deleteById(id);
    }
}

