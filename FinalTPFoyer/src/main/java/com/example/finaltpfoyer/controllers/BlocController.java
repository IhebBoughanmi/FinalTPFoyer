package com.example.finaltpfoyer.controllers;

import com.example.finaltpfoyer.entities.Bloc;
import com.example.finaltpfoyer.services.IBlocService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name="Gestion Bloc")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/Bloc")

public class BlocController {
    private final IBlocService iBlocService;

    @Operation(description="Récupérer les blocs")
    @GetMapping("/getbloc")
    public List<Bloc> retrieveBlocs () {
        return iBlocService.retrieveBlocs();
    }

    @Operation(description="Mise à jour d'un bloc")
    @PutMapping("/updateupdateBloc")
    public Bloc updateBloc(@RequestBody Bloc b) {
        return iBlocService.updateBloc(b);
    }

    @Operation(description="Ajouter un bloc")
    @PostMapping("/addBloc")
    public Bloc ajouterBloc(@RequestBody Bloc b) {
        return iBlocService.addBloc(b);
    }

    @Operation(description="Récupérer un bloc")
    @GetMapping("/getbloc/{idBloc}")
    public Bloc recupererBloc(@PathVariable long idBloc) {
        return iBlocService.retrieveBloc(idBloc);
    }

    @Operation(description="Supprimer un bloc")
    @DeleteMapping("/supprimerBloc/{idBloc}")
    public void supprimerBloc(@PathVariable long idBloc) {
        iBlocService.removeBloc(idBloc);
    }
}
