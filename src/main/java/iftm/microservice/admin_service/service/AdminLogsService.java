package iftm.microservice.admin_service.service;

import iftm.microservice.admin_service.domain.AdminEventoProcessado;
import iftm.microservice.admin_service.dto.AdminEventoProcessadoResponseDTO;
import iftm.microservice.admin_service.dto.mapper.AdminEventoProcessadoMapper;
import iftm.microservice.admin_service.repository.AdminEventoProcessadoRepository;
import iftm.microservice.admin_service.utils.StatusProcessamento;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminLogsService {

    private final AdminEventoProcessadoRepository repository;

    @Transactional(readOnly = true)
    public Page<AdminEventoProcessadoResponseDTO> listar(
            StatusProcessamento status,
            String servicoOrigem,
            String tipoEvento,
            LocalDateTime de,
            LocalDateTime ate,
            Pageable pageable) {

        Specification<AdminEventoProcessado> filtro = (root, query, cb) -> {
            List<Predicate> p = new ArrayList<>();
            if (status != null)                                    p.add(cb.equal(root.get("statusProcessamento"), status));
            if (servicoOrigem != null && !servicoOrigem.isBlank()) p.add(cb.equal(root.get("servicoOrigem"), servicoOrigem));
            if (tipoEvento != null && !tipoEvento.isBlank())       p.add(cb.equal(root.get("tipoEvento"), tipoEvento));
            if (de != null)                                        p.add(cb.greaterThanOrEqualTo(root.get("recebidoEm"), de));
            if (ate != null)                                       p.add(cb.lessThanOrEqualTo(root.get("recebidoEm"), ate));
            return cb.and(p.toArray(new Predicate[0]));
        };

        return repository.findAll(filtro, pageable).map(AdminEventoProcessadoMapper::toResponse);
    }
}