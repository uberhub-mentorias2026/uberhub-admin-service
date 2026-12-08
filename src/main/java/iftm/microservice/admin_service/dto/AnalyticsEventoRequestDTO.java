package iftm.microservice.admin_service.dto;

import iftm.microservice.admin_service.domain.AnalyticsEvento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsEventoRequestDTO {

    @NotBlank(message = "O UUID do evento é obrigatório")
    @Size(min = 36, max = 36, message = "O UUID deve conter exatamente 36 caracteres")
    private String eventoUuid;

    @NotBlank(message = "O tipo do evento é obrigatório")
    @Size(max = 120, message = "O tipo do evento deve ter no máximo 120 caracteres")
    private String tipoEvento;

    @Size(min = 36, max = 36, message = "O UUID do agregado deve conter exatamente 36 caracteres")
    private String agregadoUuid; // opcional

    @NotBlank(message = "O serviço de origem é obrigatório")
    @Size(max = 80, message = "O serviço de origem deve ter no máximo 80 caracteres")
    private String servicoOrigem;

    private LocalDateTime dataHora; // opcional: se não vier, usa agora

    private Map<String, Object> dados; // opcional: se não vier, grava {}

    public AnalyticsEvento toEntity() {
        return AnalyticsEvento.builder()
                .eventoUuid(this.eventoUuid)
                .tipoEvento(this.tipoEvento)
                .agregadoUuid(this.agregadoUuid)
                .servicoOrigem(this.servicoOrigem)
                .dataHora(this.dataHora != null ? this.dataHora : LocalDateTime.now())
                .dados(this.dados != null ? this.dados : new HashMap<>())
                .build();
    }
}