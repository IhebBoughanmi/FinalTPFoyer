package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Foyer;

import java.util.List;

public interface IFoyerService {

    public List<Foyer> retriveAllFoyers();
    public Foyer addFoyer(Foyer f);
    public Foyer updateFoyer(Foyer f);
    public Foyer retrieveFoyer(long idFoyer);
    public void removeFoyer(long idFoyer);
    public Foyer ajouterFoyerEtBlocsAssocies(Foyer f);
}
