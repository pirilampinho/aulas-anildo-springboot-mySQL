package com.mySQL.mySQLVendas.controller;

import com.mySQL.mySQLVendas.model.Estado;
import com.mySQL.mySQLVendas.repository.EstadoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estado")
public class EstadoController {
    private final EstadoRepository estadoRepository;

    public EstadoController(EstadoRepository estadoRepository) {
        this.estadoRepository = estadoRepository;
    }

    @GetMapping("/ola")
    public String oo() {
        return "Olá mundo";
    }

    @GetMapping
    public ResponseEntity<List<Estado>> listar() {
        List<Estado> estados = estadoRepository.findAll();
        return ResponseEntity.ok(estados);
    }

    @PostMapping
    public ResponseEntity<String> criar(@RequestBody Estado estado) {
        Estado estadoCriado = estadoRepository.save(estado);
        return ResponseEntity.status(HttpStatus.CREATED).body("Ninja criado com sucesso: " + estadoCriado.getSigla() + " (ID): " + estadoCriado.getId());
    }
}
