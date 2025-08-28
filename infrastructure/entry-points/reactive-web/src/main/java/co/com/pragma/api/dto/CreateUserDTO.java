package co.com.pragma.api.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public record CreateUserDTO(
        String name, String lastname, String  email, String phoneNumber, BigDecimal baseSalary, BigInteger idRol
) {
}
