package iftm.microservice.admin_service.dto;

import iftm.microservice.admin_service.utils.StatusProcessamento;

import java.time.LocalDateTime;

public record AdminEventoProcessadoResponseDTO(
        Long id,
        String eventoUuid,
        String servicoOrigem,
        String tipoEvento,
        StatusProcessamento statusProcessamento,
        Integer tentativas,
        LocalDateTime recebidoEm,
        LocalDateTime processadoEm,
        String erro
) {}