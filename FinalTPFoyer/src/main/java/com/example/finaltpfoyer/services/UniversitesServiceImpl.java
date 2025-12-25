package com.example.finaltpfoyer.services;


import com.example.finaltpfoyer.entities.Foyer;
import com.example.finaltpfoyer.entities.Universite;
import com.example.finaltpfoyer.repositories.FoyerRepo;
import com.example.finaltpfoyer.repositories.UniversiteRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor

public class UniversitesServiceImpl implements IUniversitesService{

   private final UniversiteRepo universiteRepo;
   private final FoyerRepo foyerRepo;


    @Override
    public List<Universite> retrieveAllUniversites() {
        return List.of();
    }

    @Override
    public Universite addUniversite(Universite e) {
        universiteRepo.save(e);
        return e;
    }

    @Override
    public Universite updateUniversite(Universite u) {
        return universiteRepo.save(u);
    }

    @Override
    public Universite retrieveUniversite(Long idUniversite) {
        return universiteRepo.findById(idUniversite).get();
    }

    @Override
    public Universite affecterFoyerAUniversite(Long idUniv, Long idFoyer) {
        Universite universite =  universiteRepo.findById(idUniv).get();
        Foyer foyer = foyerRepo.findById(idFoyer).get();
        universite.setFoyer(foyer);
        universiteRepo.save(universite);
        return universite;
    }

    @Override
    public void desaffectfoyerdeuniversite(Long idUniv, Long idFoyer) {

        Universite u = universiteRepo.findById(idUniv)
                .orElseThrow(() -> new RuntimeException("Université n'existe pas"));

        if (u.getFoyer() != null && u.getFoyer().getIdFoyer() == idFoyer) {
            u.setFoyer(null);
            universiteRepo.save(u);
        }
    }


}
