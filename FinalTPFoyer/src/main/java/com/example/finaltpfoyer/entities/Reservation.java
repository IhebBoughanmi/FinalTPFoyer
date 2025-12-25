package com.example.finaltpfoyer.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long idReservation;

    private LocalDate anneeUniversitaire;

    private boolean estValide;

    @ManyToMany
    Set<Etudiant> etudiants;

}
