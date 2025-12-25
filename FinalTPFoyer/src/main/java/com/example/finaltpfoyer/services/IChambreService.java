package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Bloc;
import com.example.finaltpfoyer.entities.Chambre;
import com.example.finaltpfoyer.entities.TypeChambre;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IChambreService {

    public long countChambresByBloc(@Param("idBloc") Long idBloc);
    public List<Chambre>findChambresByBlocJPQL(long idBloc);
    public List<Chambre>findAllByTypeC(TypeChambre typeC);
    public List<Chambre> findChambreByBlocIdBlocAndTypeC(long idBloc, TypeChambre typeC);
    public List<Chambre> findByNumeroChambreAndTypeC(long numeroChambre, TypeChambre typeC);
    public List<Chambre> retrieveAllChambres();
    public Chambre retrieveChambre(Long chambreId);
    public Chambre addChambre(Chambre c);
    public void removeChambre(Long chambreId);
    public Chambre modifyChambre(Chambre chambre);
}
