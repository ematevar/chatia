package com.ejemplo.chatia.domain.port.in;

import com.ejemplo.chatia.domain.model.Consulta;
import java.util.List;

public interface ChatUseCase {
    Consulta conversar(String mensaje);
    List<Consulta> historial();
    String chiste(String tema);
    String resumen();
}
