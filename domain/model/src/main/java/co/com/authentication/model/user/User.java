package co.com.authentication.model.user;

import co.com.authentication.model.user.exception.UserNotFoundException;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {

    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String address;
    private String phone;
    private String email;
    private BigDecimal baseSalary;

    public void validate() {
        if (firstName == null || firstName.isBlank()) {
            throw new UserNotFoundException("First name is required");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new UserNotFoundException("Last name is required");
        }
        if (baseSalary == null
                || baseSalary.compareTo(BigDecimal.ZERO) < 0
                || baseSalary.compareTo(BigDecimal.valueOf(15_000_000)) > 0) {
            throw new UserNotFoundException("Base salary must be between 0 and 15,000,000");
        }
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new UserNotFoundException("Email has an invalid format");
        }
    }
}
