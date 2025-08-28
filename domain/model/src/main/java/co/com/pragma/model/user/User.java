package co.com.pragma.model.user;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {
    private Long id;
    private Long idRol;
    private String name;
    private String lastname;
    private String email;
    private String phoneNumber;
    private BigDecimal baseSalary;

    /*
    * birthDate
    * homeAddress
    * */
}
