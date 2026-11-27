package com.ejemplo.chatia.domain.port.out;

import com.ejemplo.chatia.domain.model.Consulta;
import java.util.List;

public interface ConsultaRepositoryPort {
    Consulta guardar(Consulta consulta);
    List<Consulta> listarTodas();
}
