package com.example.petmarket.controller;

import com.example.petmarket.model.Mascota;
import com.example.petmarket.repository.MascotaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private final MascotaRepository mascotaRepository;

    public MascotaController(MascotaRepository mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }

    @GetMapping
    public List<Mascota> listar() {
        return mascotaRepository.findAll();
    }

    @PostMapping
    public Mascota guardar(@RequestBody Mascota mascota) {
        return mascotaRepository.save(mascota);
    }

    @GetMapping("/{id}")
    public Mascota buscarPorId(@PathVariable Integer id) {
        return mascotaRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        mascotaRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Mascota actualizar(@PathVariable Integer id, @RequestBody Mascota mascotaActualizada) {
        return mascotaRepository.findById(id).map(mascota -> {
            mascota.setNombre(mascotaActualizada.getNombre());
            mascota.setEspecie(mascotaActualizada.getEspecie());
            mascota.setRaza(mascotaActualizada.getRaza());
            mascota.setEdad(mascotaActualizada.getEdad());
            mascota.setPeso(mascotaActualizada.getPeso());
            mascota.setSexo(mascotaActualizada.getSexo());
            mascota.setObservaciones(mascotaActualizada.getObservaciones());
            mascota.setCliente(mascotaActualizada.getCliente());
            return mascotaRepository.save(mascota);
        }).orElse(null);
    }
}
