package iftm.microservice.admin_service.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import iftm.microservice.admin_service.dto.AdminVoucherDTO;
import iftm.microservice.admin_service.service.AdminVoucherService;

@ExtendWith(MockitoExtension.class)
class VoucherControllerTest {

    @Mock
    private AdminVoucherService service;

    @InjectMocks
    private VoucherController controller;

    private AdminVoucherDTO voucherDTO;

    @BeforeEach
    void setUp() {
        voucherDTO = new AdminVoucherDTO();
    }

    @Test
    @DisplayName("Deve retornar status 200 e lista de vouchers")
    void deveListarTodosOsVouchers() {
        when(service.listarTodos()).thenReturn(List.of(voucherDTO));

        ResponseEntity<List<AdminVoucherDTO>> response = controller.listarTodos();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        verify(service, times(1)).listarTodos();
    }

    @Test
    @DisplayName("Deve retornar status 200 e o voucher correspondente ao ID")
    void deveBuscarVoucherPorId() {
        Long id = 1L;
        when(service.buscarPorId(id)).thenReturn(voucherDTO);

        ResponseEntity<AdminVoucherDTO> response = controller.buscarPorId(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(voucherDTO, response.getBody());
        verify(service, times(1)).buscarPorId(id);
    }

    @Test
    @DisplayName("Deve criar um voucher e retornar status 201")
    void deveCriarVoucher() {
        when(service.criar(any(AdminVoucherDTO.class))).thenReturn(voucherDTO);

        ResponseEntity<AdminVoucherDTO> response = controller.criar(voucherDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(voucherDTO, response.getBody());
        verify(service, times(1)).criar(any(AdminVoucherDTO.class));
    }

    @Test
    @DisplayName("Deve atualizar um voucher e retornar status 200")
    void deveAtualizarVoucher() {
        Long id = 1L;
        when(service.atualizar(eq(id), any(AdminVoucherDTO.class))).thenReturn(voucherDTO);

        ResponseEntity<AdminVoucherDTO> response = controller.atualizar(id, voucherDTO);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(voucherDTO, response.getBody());
        verify(service, times(1)).atualizar(eq(id), any(AdminVoucherDTO.class));
    }

    @Test
    @DisplayName("Deve excluir um voucher e retornar status 204")
    void deveExcluirVoucher() {
        Long id = 1L;
        doNothing().when(service).excluir(id);

        ResponseEntity<Void> response = controller.excluir(id);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service, times(1)).excluir(id);
    }
}