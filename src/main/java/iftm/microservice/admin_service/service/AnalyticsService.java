package iftm.microservice.admin_service.service;

import iftm.microservice.admin_service.domain.AnalyticsEvento;
import iftm.microservice.admin_service.dto.AnalyticsEventoRequestDTO;
import iftm.microservice.admin_service.dto.AnalyticsEventoResponseDTO;
import iftm.microservice.admin_service.repository.AnalyticsEventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final AnalyticsEventoRepository repository;

    /** O evento e se ele foi criado agora (false = UUID já existia). */
    public record Resultado(AnalyticsEventoResponseDTO evento, boolean criado) {}

    public Resultado registrarEvento(AnalyticsEventoRequestDTO dto) {
        // Idempotência: mesmo UUID não grava duas vezes
        Optional<AnalyticsEvento> existente = repository.findByEventoUuid(dto.getEventoUuid());
        if (existente.isPresent()) {
            return new Resultado(AnalyticsEventoResponseDTO.fromEntity(existente.get()), false);
        }

        try {
            AnalyticsEvento salvo = repository.saveAndFlush(dto.toEntity());
            return new Resultado(AnalyticsEventoResponseDTO.fromEntity(salvo), true);
        } catch (DataIntegrityViolationException ex) {
            // Duas requisições com o mesmo UUID ao mesmo tempo: a outra gravou primeiro
            AnalyticsEvento jaSalvo = repository.findByEventoUuid(dto.getEventoUuid())
                    .orElseThrow(() -> ex);
            return new Resultado(AnalyticsEventoResponseDTO.fromEntity(jaSalvo), false);
        }
    }
}