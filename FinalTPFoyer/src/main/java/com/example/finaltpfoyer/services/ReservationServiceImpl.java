package com.example.finaltpfoyer.services;


import com.example.finaltpfoyer.entities.Etudiant;
import com.example.finaltpfoyer.entities.Reservation;
import com.example.finaltpfoyer.repositories.EtudiantRepo;
import com.example.finaltpfoyer.repositories.ReservationRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepo reservationRepo;
    private final EtudiantRepo etudiantRepo;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepo.findAll();
    }

    @Override
    public Reservation updateReservation(Reservation res) {
        return reservationRepo.save(res);
    }

    @Override
    public Reservation retriveReservation(String idReservation) {
        return reservationRepo.findById(Long.parseLong(idReservation)).get();
    }

    @Override
    public Reservation affecterReservationAEtudiant(Long idReserv, Long idEtud) {

        Reservation res = reservationRepo.findById(idReserv)
                .orElseThrow(() -> new RuntimeException("Reservation n'existe pas"));

        Etudiant etd = etudiantRepo.findById(idEtud)
                .orElseThrow(() -> new RuntimeException("Etudiant n'existe pas"));

        res.getEtudiants().add(etd);
        etd.getReservations().add(res);
        reservationRepo.save(res);
        return res;
    }

    @Override
    public List<Reservation> findValidByYear(int year) {
        return reservationRepo.findValidByYear(year);
    }
}
