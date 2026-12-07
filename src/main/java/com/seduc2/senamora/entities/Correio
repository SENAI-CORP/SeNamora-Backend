package com.seduc2.senamora.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
public class Correio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "O campus SENAI é obrigatório")
    private String campusSenai;
    private String localTag;
    @NotBlank(message = "A mensagem do recado é obrigatória")
    private String mensagem;
    private String apelidoAutor;
    private int curtidas = 0;
    private LocalDateTime dataEnvio = LocalDateTime.now();
    @ManyToOne
    private Usuario usuarioAutor;

    public Correio() {
    }

    public Correio(String campusSenai, String localTag, String mensagem, String apelidoAutor, int curtidas, LocalDateTime dataEnvio, Usuario usuarioAutor) {
        this.campusSenai = campusSenai;
        this.localTag = localTag;
        this.mensagem = mensagem;
        this.apelidoAutor = apelidoAutor;
        this.curtidas = curtidas;
        this.dataEnvio = dataEnvio;
        this.usuarioAutor = usuarioAutor;
    }


    public Correio(Long id, String campusSenai, String localTag, String mensagem, String apelidoAutor, int curtidas, LocalDateTime dataEnvio, Usuario usuarioAutor) {
        this.id = id;
        this.campusSenai = campusSenai;
        this.localTag = localTag;
        this.mensagem = mensagem;
        this.apelidoAutor = apelidoAutor;
        this.curtidas = curtidas;
        this.dataEnvio = dataEnvio;
        this.usuarioAutor = usuarioAutor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCampusSenai() {
        return campusSenai;
    }

    public void setCampusSenai(String campusSenai) {
        this.campusSenai = campusSenai;
    }

    public String getLocalTag() {
        return localTag;
    }

    public void setLocalTag(String localTag) {
        this.localTag = localTag;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getApelidoAutor() {
        return apelidoAutor;
    }

    public void setApelidoAutor(String apelidoAutor) {
        this.apelidoAutor = apelidoAutor;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    public LocalDateTime getDataEnvio() {
        return dataEnvio;
    }

    public void setDataEnvio(LocalDateTime dataEnvio) {
        this.dataEnvio = dataEnvio;
    }

    public Usuario getUsuarioAutor() {
        return usuarioAutor;
    }

    public void setUsuarioAutor(Usuario usuarioAutor) {
        this.usuarioAutor = usuarioAutor;
    }
}
