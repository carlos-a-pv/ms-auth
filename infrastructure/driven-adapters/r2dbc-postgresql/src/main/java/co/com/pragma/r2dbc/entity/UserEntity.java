package co.com.pragma.r2dbc.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserEntity {
        @Id
        @Column("id")
        private Long id;
        @Column("name")
        private String name;
        @Column("lastname")
        private String lastname;
        @Column("email")
        private String email;
        @Column("phonenumber")
        private String phoneNumber;
        @Column("idrol")
        private Long idRol;
        @Column("basesalary")
        private BigDecimal baseSalary;
}
