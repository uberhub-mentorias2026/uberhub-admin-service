package iftm.microservice.admin_service.controller;

import iftm.microservice.admin_service.dto.AnalyticsEventoRequestDTO;
import iftm.microservice.admin_service.dto.AnalyticsEventoResponseDTO;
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

    /** 201 = evento novo | 200 = UUID já recebido antes (não duplica). */
    @PostMapping("/record-event")
    public ResponseEntity<AnalyticsEventoResponseDTO> registrarEvento(
            @RequestBody @Valid AnalyticsEventoRequestDTO dto) {

        AnalyticsService.Resultado r = analyticsService.registrarEvento(dto);
        return ResponseEntity
                .status(r.criado() ? HttpStatus.CREATED : HttpStatus.OK)
                .body(r.evento());
    }
}