
package iftm.microservice.admin_service.repository;

import java.time.LocalDateTime;

import org.springframework.stereotype.Repository;

import iftm.microservice.admin_service.utils.MentoriaStatus;
import iftm.microservice.admin_service.utils.StatusAprovacao;
import iftm.microservice.admin_service.utils.StatusSessao;
import iftm.microservice.admin_service.utils.StatusVoucher;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

@Repository 
@AllArgsConstructor 
public class DashboardRepository {
    
    private final EntityManager entityManager;

    public long contarVouchersAtivos(LocalDateTime agora){
            return entityManager.createQuery("""
            SELECT COUNT(v) FROM AdminVoucher v
            WHERE v.status = :status
              AND (v.dataExpiracao IS NULL OR v.dataExpiracao > :agora)
            """, Long.class)
            .setParameter("status", StatusVoucher.ATIVO)
            .setParameter("agora", agora)
            .getSingleResult();
    }

     public long contarMentoresPendentes() {
        return entityManager.createQuery("""
                SELECT COUNT(m) FROM AdminMentores m
                WHERE m.statusAprovacao = :status
                """, Long.class)
                .setParameter("status", StatusAprovacao.PENDENTE)
                .getSingleResult();
    }


    public long contarMentoriasPendentes(){
        return entityManager.createQuery("""
            SELECT COUNT(mentorias) FROM AdminMentorias mentorias
            WHERE mentorias.status = :status
            """, Long.class)
            .setParameter("status", MentoriaStatus.PENDENTE)
            .getSingleResult();

    }

    public long contarNovosCadastros(LocalDateTime desde){
        return entityManager.createQuery("""
            SELECT COUNT(u) FROM AdminUsuarios u
            WHERE u.criadoEm >= :desde
            """,Long.class)
            .setParameter("desde", desde)
            .getSingleResult();
    }

    /** Sessões concluídas (DATA_CONCLUSAO) entre o início do mês e agora. */
    public long contarMentoriasRealizadasNoMes(LocalDateTime inicioMes, LocalDateTime agora) {
        return entityManager.createQuery("""
            SELECT COUNT(s) FROM AdminSessoes s
            WHERE s.status = :status
              AND s.dataConclusao >= :inicio
              AND s.dataConclusao <= :agora
            """, Long.class)
            .setParameter("status", StatusSessao.CONCLUIDA)
            .setParameter("inicio", inicioMes)
            .setParameter("agora", agora)
            .getSingleResult();
    }

    // ---------- Analytics ----------

    /** % de mentorias CONCLUIDA entre as já encerradas. Null se nenhuma encerrou. */
    public Double calcularTaxaConclusao() {
        return toDouble(entityManager.createNativeQuery("""
            SELECT 100.0 * SUM(STATUS = 'CONCLUIDA') / NULLIF(COUNT(*), 0)
            FROM ADMIN_MENTORIAS
            WHERE STATUS IN ('CONCLUIDA','EXPIRADA','CANCELADA','NO_SHOW')
            """).getSingleResult());
    }

    /** NPS (-100 a 100): % notas 9-10 menos % notas 0-6. Null se não há feedback. */
    public Double calcularNpsMentores() {
        return toDouble(entityManager.createNativeQuery("""
            SELECT 100.0 * (SUM(NOTA >= 9) - SUM(NOTA <= 6)) / NULLIF(COUNT(*), 0)
            FROM ADMIN_FEEDBACKS_MENTORADO
            """).getSingleResult());
    }

    /**
     * Horas médias entre a solicitação e o agendamento.
     * Aproximação: não existe coluna com a data do match, então usamos DATA_AGENDADA.
     */
    public Double calcularTempoMedioMatchHoras() {
        return toDouble(entityManager.createNativeQuery("""
            SELECT AVG(TIMESTAMPDIFF(MINUTE, DATA_CRIACAO_ORIGEM, DATA_AGENDADA)) / 60.0
            FROM ADMIN_MENTORIAS
            WHERE DATA_AGENDADA IS NOT NULL
            """).getSingleResult());
    }

    /** % de sessões NO_SHOW entre as que já aconteceram (CONCLUIDA ou NO_SHOW). */
    public Double calcularTaxaNoShow() {
        return toDouble(entityManager.createNativeQuery("""
            SELECT 100.0 * SUM(STATUS = 'NO_SHOW') / NULLIF(COUNT(*), 0)
            FROM ADMIN_SESSOES
            WHERE STATUS IN ('CONCLUIDA','NO_SHOW')
            """).getSingleResult());
    }

    private static Double toDouble(Object valor) {
        if (valor == null) return null;
        double d = ((Number) valor).doubleValue();
        return Math.round(d * 10) / 10.0; // 1 casa decimal
    }


}