package iftm.microservice.admin_service.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "ANALYTICS_EVENTOS")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class AnalyticsEvento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false, updatable = false)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "EVENTO_UUID", length = 36, nullable = false, unique = true, updatable = false, columnDefinition = "CHAR(36)")
    private String eventoUuid;

    @Column(name = "TIPO_EVENTO", length = 120, nullable = false)
    private String tipoEvento;

    @Column(name = "AGREGADO_UUID", length = 36, columnDefinition = "CHAR(36)")
    private String agregadoUuid;

    @Column(name = "SERVICO_ORIGEM", length = 80, nullable = false)
    private String servicoOrigem;

    @Column(name = "DATA_HORA", nullable = false, columnDefinition = "DATETIME(3)")
    private LocalDateTime dataHora;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "DADOS", nullable = false, columnDefinition = "JSON")
    @Builder.Default
    private Map<String, Object> dados = new HashMap<>();

    @CreationTimestamp
    @Column(name = "RECEBIDO_EM", nullable = false, updatable = false, columnDefinition = "DATETIME(3)")
    private LocalDateTime recebidoEm;
}