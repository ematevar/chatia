package com.ejemplo.chatia.application.service;

import com.ejemplo.chatia.domain.exception.MensajeInvalidoException;
import com.ejemplo.chatia.domain.model.Consulta;
import com.ejemplo.chatia.domain.port.in.ChatUseCase;
import com.ejemplo.chatia.domain.port.out.ConsultaRepositoryPort;
import com.ejemplo.chatia.domain.port.out.IaPort;
import java.util.List;
import java.util.stream.Collectors;

public class ChatService implements ChatUseCase {

    private final IaPort iaPort;
    private final ConsultaRepositoryPort repositorio;

    public ChatService(IaPort iaPort, ConsultaRepositoryPort repositorio) {
        this.iaPort = iaPort;
        this.repositorio = repositorio;
    }

    @Override
    public Consulta conversar(String mensaje) {
        // Regla de negocio: se valida ANTES de gastar saldo en la IA
        if (mensaje == null || mensaje.isBlank()) {
            throw new MensajeInvalidoException("El campo 'mensaje' es obligatorio");
        }
        if (mensaje.length() > 1000) {
            throw new MensajeInvalidoException("El mensaje no debe superar 1000 caracteres");
        }
        String respuesta = iaPort.preguntar(mensaje);
        return repositorio.guardar(new Consulta(mensaje, respuesta));
    }

    @Override
    public List<Consulta> historial() {
        return repositorio.listarTodas();
    }

    @Override
    public String chiste(String tema) {
        if (tema == null || tema.isBlank()) {
            throw new MensajeInvalidoException("El parámetro 'tema' es obligatorio");
        }
        return iaPort.preguntar("Cuéntame un chiste corto sobre " + tema);
    }

    @Override
    public String resumen() {
        List<Consulta> consultas = repositorio.listarTodas();
        if (consultas.isEmpty()) {
            return "No hay conversaciones registradas para resumir.";
        }
        String conversacion = consultas.stream()
                .map(c -> "Pregunta: " + c.getPregunta() + "\nRespuesta: " + c.getRespuesta())
                .collect(Collectors.joining("\n---\n"));
        return iaPort.resumir(conversacion);
    }
}
