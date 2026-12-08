package iftm.microservice.admin_service.repository;

import iftm.microservice.admin_service.domain.AnalyticsEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnalyticsEventoRepository extends JpaRepository<AnalyticsEvento, Long> {

    Optional<AnalyticsEvento> findByEventoUuid(String eventoUuid);
}