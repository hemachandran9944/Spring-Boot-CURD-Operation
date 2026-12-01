package Spring.Boot.CURD.Operation.modules;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "users")
public class CTSmodules {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotBlank
    @NotNull
    private String name;

    @NotBlank
    @NotNull
    @Email
    private String gmail;


    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private float mark;


    @NotBlank
    private String title;

    private Boolean completed;

}
