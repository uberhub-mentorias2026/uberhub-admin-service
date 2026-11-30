package iftm.microservice.admin_service.dto;

import java.time.LocalDateTime;

import iftm.microservice.admin_service.domain.AdminFeedbacksMentorado;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminFeedbacksMentoradoDTO {

    private String feedbackUuid;

    @NotNull(message = "O ID da mentoria é obrigatório.")
    private Long mentoriaId;

    @NotBlank(message = "O UUID do mentor é obrigatório.")
    private String mentorUuid;

    @NotNull(message = "A nota geral é obrigatória.")
    @Min(value = 0, message = "A nota mínima é 0.")
    @Max(value = 10, message = "A nota máxima é 10.")
    private Integer nota;

    @Min(value = 0, message = "O score mínimo é 0.")
    @Max(value = 10, message = "O score máximo é 10.")
    private Integer scoreEspecialidade;

    private String comentario;

    @NotNull(message = "A data de envio é obrigatória.")
    private LocalDateTime enviadoEm;

    public AdminFeedbacksMentoradoDTO(AdminFeedbacksMentorado entity) {
        this.feedbackUuid = entity.getFeedbackUuid();
        this.mentoriaId = entity.getMentoria() != null ? entity.getMentoria().getId() : null;
        this.mentorUuid = entity.getMentorUuid();
        this.nota = entity.getNota();
        this.scoreEspecialidade = entity.getScoreEspecialidade();
        this.comentario = entity.getComentario();
        this.enviadoEm = entity.getEnviadoEm();
    }
    
}