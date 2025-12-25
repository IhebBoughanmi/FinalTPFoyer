package com.example.finaltpfoyer.controllers;

import com.example.finaltpfoyer.entities.*;
import com.example.finaltpfoyer.services.ChambreMapperService;
import com.example.finaltpfoyer.services.IChambreService;
import com.example.finaltpfoyer.services.Imapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="Gestion Chambre")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/chambre")

public class ChambreController {

    private final IChambreService iChambreService;
    private final Imapper imapper;
    private final ChambreMapperService chambreMapperService;

    @Operation(description="Récupérer une chambres")
    @GetMapping("/getchambre/{idChambre}")
    public Chambre recupererChambre(@PathVariable long idChambre) {
        return iChambreService.retrieveChambre(idChambre);
    }

    @Operation(description="Ajouter une chambres")
    @PostMapping("/addChambre")
    public Chambre ajouterChambre(@RequestBody Chambre c) {
        return iChambreService.addChambre(c);
    }

    @Operation(description="Supprimer une chambres")
    @DeleteMapping("/supprimerChambre/{idChambre}")
    public void supprimerChambre(@PathVariable long idChambre) {
        iChambreService.removeChambre(idChambre);
    }

    @Operation(description="Récupérer toutes les chambres")
    @GetMapping("/getAll")
    public List<Chambre> getAllChambre() {
        return iChambreService.retrieveAllChambres();
    }

    @Operation(description="Mise à jour d'une chambre")
    @PutMapping("/updateChambre")
    public Chambre updateChambre(@RequestBody Chambre c) {
        return iChambreService.modifyChambre(c);
    }

    @GetMapping("/getchambredto/{idChambre}")
    public ChambreDTO recupererChambreDTO(@PathVariable long idChambre)
    {
        return imapper.getChambredto(idChambre);
    }
    @GetMapping("/getchambredtoMap/{idChambre}")
    public ChambredtoMapDtruct recupererChambreMAPSTRUCT(@PathVariable long idChambre)
    {
        return chambreMapperService.getCham(idChambre);
    }

    @GetMapping("/listdeschambres/{numeroChambre}/{typeChambre}")
    public List<Chambre> findByNumeroChambreAndTypeC(@PathVariable long numeroChambre, @PathVariable TypeChambre typeChambre)
    {
        return iChambreService.findByNumeroChambreAndTypeC(numeroChambre, typeChambre);
    }

    @GetMapping("/chambrebyblocsid/{idBloc}/{typeC}")
    public List<Chambre> findChambreByBlocIdBlocAndTypeC(@PathVariable long idBloc, @PathVariable TypeChambre typeC)
    {
        return iChambreService.findChambreByBlocIdBlocAndTypeC(idBloc, typeC);
    }

    @GetMapping("/findbytype/{typeC}")
    public List<Chambre>findAllByTypeC(@PathVariable TypeChambre typeC)
    {
        return iChambreService.findAllByTypeC(typeC);
    }

    @GetMapping("/findbybloc/{idBloc}")
    public List<Chambre>findChambresByBlocJPQL(@PathVariable long idBloc)
    {
        return iChambreService.findChambresByBlocJPQL(idBloc);
    }

    @GetMapping("/countnbrchambresparbloc/{idBloc}")
    public long countChambresParbloc(@PathVariable long idBloc)
    {
        return iChambreService.countChambresByBloc(idBloc);
    }
}
