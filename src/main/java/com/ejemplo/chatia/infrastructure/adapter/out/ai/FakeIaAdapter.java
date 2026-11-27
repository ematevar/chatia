package com.ejemplo.chatia.infrastructure.adapter.out.ai;

import com.ejemplo.chatia.domain.port.out.IaPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo")
public class FakeIaAdapter implements IaPort {

    @Override
    public String preguntar(String mensaje) {
        return "[IA simulada] Recibí tu pregunta: \"" + mensaje
                + "\". Esta respuesta no consumió saldo de OpenAI.";
    }

    @Override
    public String resumir(String texto) {
        long cantidad = texto.lines().filter(l -> l.startsWith("Pregunta:")).count();
        return "[IA simulada] Resumen en 3 líneas:\n"
                + "1. Se analizaron " + cantidad + " consultas almacenadas en el historial.\n"
                + "2. Todas las interacciones fueron procesadas correctamente mediante IaPort.\n"
                + "3. Este resumen se generó en modo demo sin consumir cuota de API.";
    }
}
