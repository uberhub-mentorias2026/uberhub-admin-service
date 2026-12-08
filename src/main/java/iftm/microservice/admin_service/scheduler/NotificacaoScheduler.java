package iftm.microservice.admin_service.scheduler;

import iftm.microservice.admin_service.domain.AdminNotificacoes;
import iftm.microservice.admin_service.dto.NotificacaoEventoDTO;
import iftm.microservice.admin_service.repository.AdminNotificacoesRepository;
import iftm.microservice.admin_service.service.AdminNotificacoesService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificacaoScheduler {

    private final AdminNotificacoesRepository repository;
    private final AdminNotificacoesService notificacoesService;

    // Roda a cada 15 minutos (900.000 ms)
    @Scheduled(fixedRate = 900000)
    public void processarLembretesAutomaticos() {
        LocalDateTime agora = LocalDateTime.now();
        log.info("Iniciando varredura de lembretes automáticos às {}", agora);

        // 1. Lembrete de 24h antes da mentoria
        processarJanelaLembrete(
                "MENTORIA_AGENDADA",
                "LEMBRETE_SESSAO_24H",
                agora.plusHours(23).plusMinutes(45),
                agora.plusHours(24).plusMinutes(15)
        );

        // 2. Lembrete de 1h antes da mentoria
        processarJanelaLembrete(
                "MENTORIA_AGENDADA",
                "LEMBRETE_SESSAO_1H",
                agora.plusMinutes(45),
                agora.plusHours(1).plusMinutes(15)
        );

        // 3. Mentoria expirada após 7 dias sem agendamento
        processarJanelaLembrete(
                "NOVA_MENTORIA_ATRIBUIDA",
                "MENTORIA_EXPIRADA",
                agora.minusDays(7).minusMinutes(15),
                agora.minusDays(7)
        );
    }

    private void processarJanelaLembrete(
            String tipoOrigem,
            String tipoLembrete,
            LocalDateTime inicioJanela,
            LocalDateTime fimJanela
    ) {
        List<AdminNotificacoes> eventos = repository.findByTipoNotificacaoAndDataHoraEventoBetween(
                tipoOrigem, inicioJanela, fimJanela
        );

        for (AdminNotificacoes original : eventos) {
            if (original.getEventoUuid() == null) {
                continue;
            }

            boolean jaEnviado = repository.existsByEventoUuidAndTipoNotificacao(
                    original.getEventoUuid(), tipoLembrete
            );
            boolean foiCancelada = repository.existsByEventoUuidAndTipoNotificacao(
                    original.getEventoUuid(), "MENTORIA_CANCELADA"
            );

            if (!jaEnviado && !foiCancelada) {
                Map<String, Object> dados = new HashMap<>();

                NotificacaoEventoDTO dto = new NotificacaoEventoDTO(
                        original.getEventoUuid(),
                        "uberhub-admin-service-scheduler",
                        tipoLembrete,
                        original.getUsuarioDestinoUuid(),
                        original.getDataHoraEvento(),
                        dados
                );

                notificacoesService.processarEDisparar(dto);
                log.info("Lembrete {} disparado para o evento {}", tipoLembrete, original.getEventoUuid());
            }
        }
    }
}