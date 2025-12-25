package com.example.finaltpfoyer.services;


import com.example.finaltpfoyer.entities.Etudiant;
import com.example.finaltpfoyer.repositories.EtudiantRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class EtudiantServiceImpl implements IEtudiantService{

    private final EtudiantRepo etudiantRepo;

    @Override
    public List<Etudiant> retrieveAllEtudiants(){
        return etudiantRepo.findAll();
    }

    @Override
    public List<Etudiant> addEtudiants(List<Etudiant> etudiants){
        return etudiantRepo.saveAll(etudiants);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant e){
        return etudiantRepo.save(e);
    }

    @Override
    public Etudiant retrieveEtudiant(Long idEtudiant) {
        return etudiantRepo.findById(idEtudiant).orElse(null);
    }

    @Override
    public void removeEtudiant(Long idEtudiant) {
        etudiantRepo.deleteById(idEtudiant);
    }
}
