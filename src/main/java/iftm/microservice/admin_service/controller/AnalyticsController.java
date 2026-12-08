package iftm.microservice.admin_service.controller;

import iftm.microservice.admin_service.dto.AdminEventoProcessadoRequestDTO;
import iftm.microservice.admin_service.dto.AdminEventoProcessadoResponseDTO;
import iftm.microservice.admin_service.service.AnalyticsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    /**
     * Registra um evento de negócio (uso interno entre microsserviços).
     * 201 = evento novo gravado | 200 = UUID já recebido antes (nada foi duplicado).
     */
    @PostMapping("/record-event")
    public ResponseEntity<AdminEventoProcessadoResponseDTO> registrarEvento(
            @RequestBody @Valid AdminEventoProcessadoRequestDTO dto) {

        AnalyticsService.Resultado r = analyticsService.registrarEvento(dto);
        HttpStatus status = r.criado() ? HttpStatus.CREATED : HttpStatus.OK;
        return ResponseEntity.status(status).body(r.evento());
    }
}