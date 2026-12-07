package com.seduc2.senamora.repositories;

import com.seduc2.senamora.entities.Correio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CorreioRepository extends JpaRepository<Correio, Long> {
    List<Correio> findAllByOrderByDataEnvioDesc();
    List<Correio> findByCampusSenaiOrderByDataEnvioDesc(String campusSenai);
}
