package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Bloc;
import com.example.finaltpfoyer.entities.Foyer;
import com.example.finaltpfoyer.repositories.BlocRepo;
import com.example.finaltpfoyer.repositories.EtudiantRepo;
import com.example.finaltpfoyer.repositories.FoyerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class FoyerServiceImpl implements IFoyerService {

    private final FoyerRepo foyerRepo;
    private final BlocRepo blocRepo;

    @Override
    public List<Foyer> retriveAllFoyers() {
        return foyerRepo.findAll();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepo.save(f);
    }

    @Override
    public Foyer updateFoyer(Foyer f) {
        return foyerRepo.save(f);
    }

    @Override
    public Foyer retrieveFoyer(long idFoyer) {
        return foyerRepo.findById(idFoyer).get();
    }

    @Override
    public void removeFoyer(long idFoyer) {
        foyerRepo.deleteById(idFoyer);
    }

    @Override
    public Foyer ajouterFoyerEtBlocsAssocies(Foyer f) {

        if (f.getBlocs() != null) {
            f.getBlocs().forEach(b -> b.setFoyer(f));
        }
        return foyerRepo.save(f);
    }

}
