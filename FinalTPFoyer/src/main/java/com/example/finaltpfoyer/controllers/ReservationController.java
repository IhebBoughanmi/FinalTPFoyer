package com.example.finaltpfoyer.controllers;

import com.example.finaltpfoyer.entities.Reservation;
import com.example.finaltpfoyer.services.IReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@Tag(name="Gestion Reservation")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/Reservation")

public class ReservationController {
    private final IReservationService ireservationService;

    @Operation(description = "Récupérer les Réservations")
    @GetMapping("/getReservations")
    public List<Reservation> retrieveAllReservations() {
        return ireservationService.retrieveAllReservations();
    }

    @Operation(description = "Update réservations")
    @PostMapping("/updatereservatios")
    public Reservation updateReservation(@RequestBody Reservation res) {
        return ireservationService.updateReservation(res);
    }

    @Operation(description = "Retrive 1 reservation")
    @GetMapping("/retrivereservation/{idReservation}")
    public Reservation retriveReservation(@RequestParam String idReservation) {
        return ireservationService.retriveReservation(idReservation);
    }

    @Operation(description = "reservation A Etudiant")
    @PutMapping("/reservationaetud/{idReserv}/{idEtudiant}")
    public Reservation affecterReservationAEtudiant(@PathVariable Long idReserv, @PathVariable Long idEtudiant) {
        return ireservationService.affecterReservationAEtudiant(idReserv,idEtudiant);
    }

    @GetMapping("/findValidByYear/{year}")
    public List<Reservation> findValidByYear(@PathVariable int year){
        return ireservationService.findValidByYear(year);
    }
}
