package arnav.eticketsystem.model;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table (name = "users",
        uniqueConstraints = @UniqueConstraint(name = "user_email",
                columnNames = "email"))
public class User {
    @Id
    @GeneratedValue
    private Long id;
    @Column (nullable = false)
    private String name;
    @Column (nullable = false)
    private String email;
}
