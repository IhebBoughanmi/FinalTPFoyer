package com.example.finaltpfoyer.controllers;

import com.example.finaltpfoyer.entities.Universite;
import com.example.finaltpfoyer.services.IUniversitesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="Gestion Universites")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/Universites")


public class UniversitesController {

    private final IUniversitesService iuniversitesService;

    @Operation(description = "Récupérer les unis")
    @GetMapping("/ListUnis")
    public List<Universite> retrieveAllUniversites(){
        return iuniversitesService.retrieveAllUniversites();
    }

    @Operation(description = "Ajouter Uni")
    @PostMapping("/addUni")
    public Universite addUniversite(@RequestBody Universite e){
        Universite universite = iuniversitesService.addUniversite(e);
        return universite;
    }

    @Operation(description = "Update Uni")
    @PutMapping("/updateuni")
    public Universite updateUniversite(@RequestBody Universite u){
        return iuniversitesService.updateUniversite(u);
    }

    @Operation(description = "Retrive uni with id")
    @GetMapping("/retrieveUniversitebyid/{idUniversite}")
    public Universite retrieveUniversite(@RequestBody Long idUniversite){
        return iuniversitesService.retrieveUniversite(idUniversite);
    }

    @Operation(description = "affecter foyer a universite")
    @PutMapping("/foyerauniverite/{idUniversite}/{idFoyer}")
    public Universite affecterFoyerAUniversite(@PathVariable Long idUniversite,@PathVariable Long idFoyer){
        return iuniversitesService.affecterFoyerAUniversite(idUniversite,idFoyer);
    }

    @DeleteMapping("/desfoyerauniverite/{idUniversite}/{idFoyer}")
    @Operation(description = "désaffecter foyer de université")
    public void desaffectfoyerdeuniversite(@PathVariable Long idUniversite,
                                           @PathVariable Long idFoyer) {
        iuniversitesService.desaffectfoyerdeuniversite(idUniversite, idFoyer);
    }

}
