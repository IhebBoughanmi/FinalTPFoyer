package com.example.finaltpfoyer.repositories;

import com.example.finaltpfoyer.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface ReservationRepo extends JpaRepository<Reservation, Long> {

    //Récupérer les réservations valides pour une année universitaire donnée
    @Query("""
           SELECT r
           FROM Reservation r
           WHERE r.estValide = true
             AND FUNCTION('year', r.anneeUniversitaire) = :year
           """)
    List<Reservation> findValidByYear(@Param("year") int year);
}