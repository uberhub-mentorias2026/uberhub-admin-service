package iftm.microservice.admin_service.dto;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor 
@NoArgsConstructor 
@Builder 
public class MetricasDashboardDTO {

    private long novosCadastros;
    private long mentoriasPendentes;
    private long mentoriasRealizadasNoMes;
    private long mentoresPendentes;
    private long vouchersAtivos;

    // Analytics (null quando ainda não há dados)
    private Double taxaConclusao;          // %
    private Double npsMentores;            // -100 a 100
    private Double tempoMedioMatchHoras;   // horas
    private Double taxaNoShow;             // %
    private Instant geradoEm;
}
