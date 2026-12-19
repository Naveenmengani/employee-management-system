package com.tatastrive.app;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record EmployeeRequest(
        @NotBlank @Size(max = 100) String name,
        @NotNull @PositiveOrZero @Digits(integer = 12, fraction = 2) BigDecimal salary) {
    void copyTo(Employee target) {
        target.setName(name.strip());
        target.setSalary(salary);
    }
}
