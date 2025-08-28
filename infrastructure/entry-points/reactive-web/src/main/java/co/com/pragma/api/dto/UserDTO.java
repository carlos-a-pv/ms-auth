package co.com.pragma.api.dto;

import java.math.BigDecimal;

public record UserDTO(
        String name, String lastname, String  email, String phoneNumber, BigDecimal baseSalary
) {
}
