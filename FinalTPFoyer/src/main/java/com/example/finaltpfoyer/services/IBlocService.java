package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Bloc;

import java.util.List;

public interface IBlocService {

    public List<Bloc> retrieveBlocs();
    public Bloc updateBloc (Bloc bloc);
    public Bloc addBloc (Bloc bloc);
    public Bloc retrieveBloc (long idBloc);
    public void removeBloc (long idBloc);
}
