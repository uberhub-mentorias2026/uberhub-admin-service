package iftm.microservice.admin_service.service;

import iftm.microservice.admin_service.domain.AdminEventoProcessado;
import iftm.microservice.admin_service.dto.AdminEventoProcessadoRequestDTO;
import iftm.microservice.admin_service.dto.AdminEventoProcessadoResponseDTO;
import iftm.microservice.admin_service.dto.mapper.AdminEventoProcessadoMapper;
import iftm.microservice.admin_service.repository.AdminEventoProcessadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final AdminEventoProcessadoRepository repository;

    /** Resultado do registro: o evento e se ele foi criado agora (false = já existia). */
    public record Resultado(AdminEventoProcessadoResponseDTO evento, boolean criado) {}

    public Resultado registrarEvento(AdminEventoProcessadoRequestDTO dto) {
        AdminEventoProcessado novo = dto.toEntity();

        // Idempotência: se o mesmo UUID já foi recebido, devolve o existente
        Optional<AdminEventoProcessado> existente = repository.findByEventoUuid(novo.getEventoUuid());
        if (existente.isPresent()) {
            return new Resultado(AdminEventoProcessadoMapper.toResponse(existente.get()), false);
        }

        try {
            novo.marcarComoProcessado();
            AdminEventoProcessado salvo = repository.saveAndFlush(novo);
            return new Resultado(AdminEventoProcessadoMapper.toResponse(salvo), true);
        } catch (DataIntegrityViolationException ex) {
            // Duas requisições com o mesmo UUID ao mesmo tempo: a outra ganhou a corrida
            AdminEventoProcessado jaSalvo = repository.findByEventoUuid(novo.getEventoUuid())
                    .orElseThrow(() -> ex);
            return new Resultado(AdminEventoProcessadoMapper.toResponse(jaSalvo), false);
        }
    }
}