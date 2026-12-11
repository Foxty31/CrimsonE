package com.crimsone.camps.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "participante")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Participante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grupo")
    private Grupo grupo;

    private String adicional1;
    private String adicional2;
    private String adicional3;
}
