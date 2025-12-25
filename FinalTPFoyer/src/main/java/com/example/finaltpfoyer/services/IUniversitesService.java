package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Universite;

import java.util.List;

public interface IUniversitesService {

    public List<Universite> retrieveAllUniversites();
    public Universite addUniversite(Universite e);
    public Universite updateUniversite(Universite u);
    public Universite retrieveUniversite(Long idUniversite);
    public Universite affecterFoyerAUniversite(Long idUniv, Long idFoyer);
    public void desaffectfoyerdeuniversite(Long idUniv, Long idFoyer);
}
