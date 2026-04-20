package br.com.arthur.spring_project.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "treino")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class TreinoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

}
