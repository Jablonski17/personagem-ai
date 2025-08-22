package br.com.fiap.personajaos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 3, max = 40)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Species species;

    @NotNull
    @Min(1)
    @Max(100)
    private Integer startingLevel;

    @NotBlank
    @Size(max = 60)
    private String specialAbility;

    @Size(max = 280)
    private String bio;

    @NotNull
    @PastOrPresent
    private LocalDate creationDate;
}
