package iftm.microservice.admin_service.dto;

import iftm.microservice.admin_service.domain.AnalyticsEvento;

import java.time.LocalDateTime;
import java.util.Map;

public record AnalyticsEventoResponseDTO(
        Long id,
        String eventoUuid,
        String tipoEvento,
        String agregadoUuid,
        String servicoOrigem,
        LocalDateTime dataHora,
        Map<String, Object> dados,
        LocalDateTime recebidoEm
) {
    public static AnalyticsEventoResponseDTO fromEntity(AnalyticsEvento e) {
        return new AnalyticsEventoResponseDTO(
                e.getId(),
                e.getEventoUuid(),
                e.getTipoEvento(),
                e.getAgregadoUuid(),
                e.getServicoOrigem(),
                e.getDataHora(),
                e.getDados(),
                e.getRecebidoEm()
        );
    }
}