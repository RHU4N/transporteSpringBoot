package com.example.transporte.controllers;

import com.example.transporte.entities.Transporte;
import com.example.transporte.repositories.TransporteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TransporteController {

    private final TransporteRepository transporteRepository;

    public TransporteController(TransporteRepository transporteRepository) {
        this.transporteRepository = transporteRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transporte CreateSelecao(@RequestBody Transporte t) {
        Transporte transporte = transporteRepository.save(t);
        return transporteRepository.save(transporte);
    }

    @GetMapping
    public List<Transporte> findAll(){
        return transporteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Transporte findById(@PathVariable long id){
        return transporteRepository.findById(id).orElseThrow(() -> new RuntimeException("Transporte não encontrado"));
    }

    @PutMapping("/{id}")
    public Transporte updateTransporte(@PathVariable long id, @RequestBody Transporte t) {
        Transporte transporte = transporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transporte não encontrado"));
        transporte.setNome(t.getNome());
        transporte.setCapacidade(t.getCapacidade());
        transporte.setTipo(t.getTipo());
        transporte.setValor(t.getValor());
        return transporteRepository.save(transporte);
    }

    @DeleteMapping("/{id}")
    public String deleteTransporte(@PathVariable long id){
        transporteRepository.deleteById(id);
        return "Transporte excluido";
    }
}
