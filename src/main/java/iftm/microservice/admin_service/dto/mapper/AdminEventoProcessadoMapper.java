package iftm.microservice.admin_service.dto.mapper;

import iftm.microservice.admin_service.domain.AdminEventoProcessado;
import iftm.microservice.admin_service.dto.AdminEventoProcessadoResponseDTO;

public final class AdminEventoProcessadoMapper {

    private AdminEventoProcessadoMapper() {}

    // Request -> Entity já é feito pelo AdminEventoProcessadoRequestDTO.toEntity()

    public static AdminEventoProcessadoResponseDTO toResponse(AdminEventoProcessado e) {
        return new AdminEventoProcessadoResponseDTO(
                e.getId(),
                e.getEventoUuid(),
                e.getServicoOrigem(),
                e.getTipoEvento(),
                e.getStatusProcessamento(),
                e.getTentativas(),
                e.getRecebidoEm(),
                e.getProcessadoEm(),
                e.getErro()
        );
    }
}