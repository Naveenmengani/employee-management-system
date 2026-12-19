package com.tatastrive.app;

import java.math.BigDecimal;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EmployeeFlowTest {
    @Autowired EmployeeService service;
    @Autowired Validator validator;

    @Test
    void createEditDeleteAndRejectMissingId() {
        var input = new EmployeeRequest("Asha Rao", new BigDecimal("32000.00"));
        assertTrue(validator.validate(input).isEmpty());
        int id = service.create(input).getId();
        service.update(id, new EmployeeRequest("Asha Rao", new BigDecimal("35000.00")));
        var saved = service.find(id);
        assertEquals(0, new BigDecimal("35000").compareTo(saved.getSalary()));
        service.delete(id);
        var error = assertThrows(ResponseStatusException.class, () -> service.find(id));
        assertEquals(404, error.getStatusCode().value());
    }

    @Test
    void rejectsBlankName() {
        assertFalse(validator.validate(new EmployeeRequest(" ", new BigDecimal("32000.00"))).isEmpty());
    }
}
