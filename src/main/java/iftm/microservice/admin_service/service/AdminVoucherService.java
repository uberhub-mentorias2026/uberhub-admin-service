package iftm.microservice.admin_service.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import iftm.microservice.admin_service.domain.AdminVoucher;
import iftm.microservice.admin_service.dto.AdminVoucherDTO;
import iftm.microservice.admin_service.dto.mapper.AdminVoucherMapper;
import iftm.microservice.admin_service.repository.AdminVoucherRepository;
import iftm.microservice.admin_service.utils.StatusVoucher;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdminVoucherService {

    private final AdminVoucherRepository repository;
    private final AdminVoucherMapper mapper;

    @Transactional(readOnly = true)
    public List<AdminVoucherDTO> listarTodos() {
        return mapper.toDtoList(repository.findAll());
    }

    @Transactional(readOnly = true)
    public AdminVoucherDTO buscarPorId(Long id) {
        return mapper.toDto(buscarEntidade(id));
    }

    @Transactional
    public AdminVoucherDTO criar(AdminVoucherDTO dto) {
        validarCodigoDisponivel(dto.getCodigo(), null);

        AdminVoucher voucher = mapper.toEntity(dto);
        voucher.setId(null);
        if (voucher.getStatus() == null) {
            voucher.setStatus(StatusVoucher.ATIVO);
        }

        return mapper.toDto(repository.save(voucher));
    }

    @Transactional
    public AdminVoucherDTO atualizar(Long id, AdminVoucherDTO dto) {
        AdminVoucher voucher = buscarEntidade(id);
        validarCodigoDisponivel(dto.getCodigo(), id);
        mapper.updateEntity(dto, voucher);

        return mapper.toDto(repository.save(voucher));
    }

    @Transactional
    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private AdminVoucher buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Voucher não encontrado com ID: " + id));
    }

    private void validarCodigoDisponivel(String codigo, Long idAtual) {
        repository.findByCodigo(codigo).ifPresent(existente -> {
            if (!existente.getId().equals(idAtual)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT, "Já existe um voucher com esse código.");
            }
        });
    }

}
