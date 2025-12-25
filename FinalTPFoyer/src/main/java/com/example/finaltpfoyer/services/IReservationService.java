package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Reservation;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    public List<Reservation> retrieveAllReservations();
    public Reservation updateReservation(Reservation res);
    public Reservation retriveReservation (String idReservation);
    public Reservation affecterReservationAEtudiant(Long idReserv, Long idEtud);
    public List<Reservation> findValidByYear(int year);
}
