package com.ejemplo.chatia.domain.model;

import java.time.LocalDateTime;

public class Consulta {

    private Long id;
    private String pregunta;
    private String respuesta;
    private LocalDateTime fecha;

    // 1) Consulta NUEVA: la fecha es "ahora"
    public Consulta(String pregunta, String respuesta) {
        this.pregunta = pregunta;
        this.respuesta = respuesta;
        this.fecha = LocalDateTime.now();
    }

    // 2) Consulta RECONSTRUIDA desde la BD: respeta id y fecha guardados
    public Consulta(Long id, String pregunta, String respuesta, LocalDateTime fecha) {
        this.id = id;
        this.pregunta = pregunta;
        this.respuesta = respuesta;
        this.fecha = fecha;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPregunta() { return pregunta; }
    public String getRespuesta() { return respuesta; }
    public LocalDateTime getFecha() { return fecha; }
}
