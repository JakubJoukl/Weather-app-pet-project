package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Table(name = "USER")
@Entity
public class User {
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String middleName;
    private String surname;
}
