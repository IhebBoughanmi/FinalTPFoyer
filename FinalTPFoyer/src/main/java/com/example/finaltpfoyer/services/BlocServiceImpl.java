package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Bloc;
import com.example.finaltpfoyer.repositories.BlocRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor

public class BlocServiceImpl implements IBlocService {
	private final BlocRepo blocRepo;


    @Override
    public List<Bloc> retrieveBlocs() {
        return blocRepo.findAll();
    }

    @Override
    public Bloc updateBloc(Bloc blocId) {
        return blocRepo.findById(blocId.getIdBloc()).orElse(null);
    }

    @Override
    public Bloc addBloc(Bloc b) {
        return blocRepo.save(b);
    }

    @Override
    public Bloc retrieveBloc(long idBloc) {
        return  blocRepo.findById(idBloc).orElse(null);
    }

    @Override
    public void removeBloc(long idBloc) {
        blocRepo.deleteById(idBloc);
    }
}
