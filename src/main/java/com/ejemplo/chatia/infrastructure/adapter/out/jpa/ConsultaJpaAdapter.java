package com.ejemplo.chatia.infrastructure.adapter.out.jpa;

import com.ejemplo.chatia.domain.model.Consulta;
import com.ejemplo.chatia.domain.port.out.ConsultaRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ConsultaJpaAdapter implements ConsultaRepositoryPort {

    private final ConsultaJpaRepository repository;

    public ConsultaJpaAdapter(ConsultaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Consulta guardar(Consulta consulta) {
        ConsultaEntity e = new ConsultaEntity();
        e.setPregunta(consulta.getPregunta());
        e.setRespuesta(consulta.getRespuesta());
        e.setFecha(consulta.getFecha());
        ConsultaEntity guardada = repository.save(e);
        consulta.setId(guardada.getId());
        return consulta;
    }

    @Override
    public List<Consulta> listarTodas() {
        return repository.findAll().stream()
                .map(e -> new Consulta(e.getId(), e.getPregunta(),
                        e.getRespuesta(), e.getFecha()))
                .toList();
    }
}
