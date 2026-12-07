package iftm.microservice.admin_service.dto;

import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

class AdminVoucherDTOTest {

    @Test
    void aceitaCodigoNoFormatoDeQuatroBlocos() {
        AdminVoucherDTO dto = new AdminVoucherDTO();
        dto.setCodigo("DEMO-2026-0001");

        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            assertTrue(validator.validate(dto).isEmpty());
        }
    }

    @Test
    void rejeitaCodigoForaDoFormatoDeQuatroBlocos() {
        AdminVoucherDTO dto = new AdminVoucherDTO();
        dto.setCodigo("ABC-2026-0001");

        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            assertTrue(validator.validate(dto).stream()
                    .anyMatch(violation -> violation.getPropertyPath().toString().equals("codigo")));
        }
    }
}
