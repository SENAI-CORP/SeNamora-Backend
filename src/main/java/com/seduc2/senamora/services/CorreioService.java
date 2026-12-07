package com.seduc2.senamora.services;

import com.seduc2.senamora.entities.Correio;
import com.seduc2.senamora.repositories.CorreioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CorreioService {

    @Autowired
    private CorreioRepository repository;

    public List<Correio> listarTodos() {
        return repository.findAllByOrderByDataEnvioDesc();
    }

    public List<Correio> listarPorCampus(String campusSenai) {
        return repository.findByCampusSenaiOrderByDataEnvioDesc(campusSenai);
    }

    @Transactional
    public Correio postarRecado(Correio recado) {
        if (recado.getLocalTag() == null || recado.getLocalTag().isBlank()) {
            recado.setLocalTag("Correio • Campus");
        }
        if (recado.getApelidoAutor() == null || recado.getApelidoAutor().isBlank()) {
            recado.setApelidoAutor("Admirador(a) Secreto(a)");
        }
        recado.setCurtidas(0);
        recado.setDataEnvio(LocalDateTime.now());
        return repository.save(recado);
    }

    @Transactional
    public Correio curtirRecado(Long id) {
        Correio recado = repository.getReferenceById(id);
        recado.setCurtidas(recado.getCurtidas() + 1);
        return repository.save(recado);
    }

    @Transactional
    public void deletarRecado(Long id) {
        repository.deleteById(id);
    }
}
