package com.example.finaltpfoyer.controllers;

import com.example.finaltpfoyer.entities.Etudiant;
import com.example.finaltpfoyer.services.IEtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="Gestion Etudiant")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/Etudiant")

public class EtudiantController {

private final IEtudiantService iEtudiantService;

    @Operation(description="Récupérer les Etudiant")
    @GetMapping("/getEtudiant")
    public List<Etudiant> retrieveAllEtudiants () {
        return iEtudiantService.retrieveAllEtudiants();
    }

    @Operation(description="Ajouter des Etudiants")
    @PostMapping("/addEtudiants")
    public List<Etudiant> addEtudiants(@RequestBody List<Etudiant> etudiants) {
        return iEtudiantService.addEtudiants(etudiants);
    }

    @Operation(description="Mise à jour d'un Etudiant")
    @PutMapping("/updateEtudiant")
    public Etudiant updateEtudiant(@RequestBody Etudiant e) {
        return iEtudiantService.updateEtudiant(e);
    }

    @Operation(description="Récupérer un Etudiant")
    @GetMapping("/getetudiant/{idEtudiant}")
    public Etudiant retrieveEtudiant(@PathVariable long idEtudiant) {
        return iEtudiantService.retrieveEtudiant(idEtudiant);
     }

    @Operation(description="Supprimer un Etudiant")
    @DeleteMapping("/supprimerEtudiant/{idEtudiant}")
    public void removeEtudiant(@PathVariable long idEtudiant) {
        iEtudiantService.removeEtudiant(idEtudiant);
    }

}
