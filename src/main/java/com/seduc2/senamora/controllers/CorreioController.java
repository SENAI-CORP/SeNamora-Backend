package com.seduc2.senamora.controllers;

import com.seduc2.senamora.entities.Correio;
import com.seduc2.senamora.services.CorreioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/correio")
@CrossOrigin(origins = "*")
public class CorreioController {

    @Autowired
    private CorreioService service;

    @GetMapping
    public List<Correio> listar(@RequestParam(required = false) String campus) {
        if (campus != null && !campus.isBlank()) {
            return service.listarPorCampus(campus);
        }
        return service.listarTodos();
    }

    @PostMapping
    public Correio postar(@Valid @RequestBody Correio recado) {
        return service.postarRecado(recado);
    }

    @PutMapping("/{id}/curtir")
    public Correio curtir(@PathVariable Long id) {
        return service.curtirRecado(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletarRecado(id);
    }
}
