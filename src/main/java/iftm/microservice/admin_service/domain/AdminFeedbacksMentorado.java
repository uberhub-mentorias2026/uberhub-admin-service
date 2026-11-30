package iftm.microservice.admin_service.domain;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "ADMIN_FEEDBACKS_MENTORADO",
    uniqueConstraints = {
        @UniqueConstraint(name = "UQ_ADMIN_FEEDBACK_MENTORADO_UUID", columnNames = {"FEEDBACK_UUID"}),
        @UniqueConstraint(name = "UQ_ADMIN_FEEDBACK_MENTORADO_MENTORIA", columnNames = {"MENTORIA_ID"})
    },
    indexes = {
        @Index(name = "IX_ADMIN_FEEDBACK_MENTORADO_MENTOR_DATA", columnList = "MENTOR_UUID, ENVIADO_EM")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminFeedbacksMentorado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "FEEDBACK_UUID", nullable = false, length = 36)
    private String feedbackUuid;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "MENTORIA_ID",
        nullable = false,
        foreignKey = @ForeignKey(name = "FK_ADMIN_FEEDBACK_MENTORADO_MENTORIA")
    )
    private AdminMentorias mentoria;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "MENTOR_UUID", nullable = false, length = 36)
    private String mentorUuid;

    @Column(name = "NOTA", nullable = false)
    private Integer nota;

    @Column(name = "SCORE_ESPECIALIDADE")
    private Integer scoreEspecialidade;

    @Column(name = "COMENTARIO", columnDefinition = "TEXT")
    private String comentario;

    @Column(name = "ENVIADO_EM", nullable = false)
    private LocalDateTime enviadoEm;

    @CreationTimestamp
    @Column(name = "CRIADO_EM", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column(name = "ATUALIZADO_EM", nullable = false)
    private LocalDateTime atualizadoEm;
    
}