package co.com.pragma.api.dto;

import java.math.BigDecimal;

public record UserRequestDTO(
        String name,
        String lastname,
        String email,
        String phoneNumber,
        BigDecimal baseSalary
) {
}
