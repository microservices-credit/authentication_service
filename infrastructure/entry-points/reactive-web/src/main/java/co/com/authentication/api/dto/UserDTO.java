package co.com.authentication.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UserDTO(
        Long id,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String address,
        String phone,
        String email,
        BigDecimal baseSalary
) { }
