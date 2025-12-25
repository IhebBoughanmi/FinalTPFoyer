package com.example.finaltpfoyer.controllers;

import com.example.finaltpfoyer.entities.Foyer;
import com.example.finaltpfoyer.services.IFoyerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name="Gestion Foyer")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/Foyer")

public class FoyerController {
    private final IFoyerService ifoyerService;

    @Operation(description = "List foyer")
    @GetMapping("/ListFoyers")
    public List<Foyer> retriveAllFoyers(){
        return ifoyerService.retriveAllFoyers();
    }

    @Operation(description = "add foyer")
    @PostMapping("/addfoyer")
    public Foyer addFoyer(@RequestBody Foyer f){
        return ifoyerService.addFoyer(f);
    }

    @Operation(description = "update foyer")
    @PostMapping("/updatefoyer")
    public Foyer updateFoyer(@RequestBody Foyer f){
        return ifoyerService.updateFoyer(f);
    }

    @Operation(description = "Retrive foyer")
    @PostMapping("/retrivefoyer/{idFoyer}")
    public Foyer retriveFoyer(@RequestBody long idFoyer){
        return ifoyerService.retrieveFoyer(idFoyer);
    }

    @Operation(description = "Remove foyer")
    @DeleteMapping("/removefoyer/{idFoyer}")
    public void removeFoyer(@RequestBody long idFoyer){
        ifoyerService.removeFoyer(idFoyer);
    }

    @Operation(description = "foyer + blocs associes")
    @PostMapping("/ajouterfoyeretblocsassoc")
    public Foyer ajouterFoyerEtBlocsAssocies(@RequestBody Foyer f){
        Foyer foyer= ifoyerService.ajouterFoyerEtBlocsAssocies(f);
        return foyer;
    }

}
