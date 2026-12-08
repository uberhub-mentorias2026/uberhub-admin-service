package iftm.microservice.admin_service.controller;

import iftm.microservice.admin_service.dto.AdminEventoProcessadoResponseDTO;
import iftm.microservice.admin_service.service.AdminLogsService;
import iftm.microservice.admin_service.utils.StatusProcessamento;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminLogsController {

    private final AdminLogsService logsService;

    /**
     * Exemplo: GET /admin/logs?status=FALHA&servicoOrigem=mentoria-service
     *              &de=2026-12-01T00:00:00&page=0&size=20
     */
    @GetMapping("/logs")
    public ResponseEntity<Page<AdminEventoProcessadoResponseDTO>> listarLogs(
            @RequestParam(required = false) StatusProcessamento status,
            @RequestParam(required = false) String servicoOrigem,
            @RequestParam(required = false) String tipoEvento,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime de,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime ate,
            @PageableDefault(size = 20, sort = "recebidoEm", direction = Sort.Direction.DESC) Pageable pageable) {

        return ResponseEntity.ok(logsService.listar(status, servicoOrigem, tipoEvento, de, ate, pageable));
    }
}