package iftm.microservice.admin_service.repository;

import iftm.microservice.admin_service.domain.AdminEventoProcessado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminEventoProcessadoRepository
        extends JpaRepository<AdminEventoProcessado, Long>,
                JpaSpecificationExecutor<AdminEventoProcessado> {

    Optional<AdminEventoProcessado> findByEventoUuid(String eventoUuid);
}