package com.example.finaltpfoyer.services;


import com.example.finaltpfoyer.entities.Bloc;
import com.example.finaltpfoyer.entities.Chambre;
import com.example.finaltpfoyer.entities.TypeChambre;
import com.example.finaltpfoyer.repositories.ChambreRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ChambreServiceImpl implements IChambreService {


    private final ChambreRepo  chambreRepo;


    @Override
    public long countChambresByBloc(Long idBloc) {
        return chambreRepo.countChambresByBloc(idBloc);
    }

    @Override
    public List<Chambre> findChambresByBlocJPQL(long idBloc) {
        return chambreRepo.findChambresByBlocJPQL(idBloc);
    }

    @Override
    public List<Chambre> findAllByTypeC(TypeChambre typeC) {
        return chambreRepo.findAllByTypeC(typeC);
    }

    @Override
    public List<Chambre> findChambreByBlocIdBlocAndTypeC(long idBloc, TypeChambre typeC) {
        return chambreRepo.findChambreByBlocIdBlocAndTypeC(idBloc, typeC);
    }

    @Override
    public List<Chambre> findByNumeroChambreAndTypeC(long numeroChambre, TypeChambre typeC) {
        return chambreRepo.findByNumeroChambreAndTypeC(numeroChambre, typeC);
    }

    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepo.findAll();
    }

    @Override
    public Chambre retrieveChambre(Long chambreId) {
        return chambreRepo.findById(chambreId).orElse(null);
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepo.save(c);
    }

    @Override
    public void removeChambre(Long chambreId) {
        chambreRepo.deleteById(chambreId);
    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {
        return chambreRepo.save(chambre);
    }

}
