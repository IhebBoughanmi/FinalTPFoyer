package com.example.finaltpfoyer.repositories;

import com.example.finaltpfoyer.entities.Bloc;
import com.example.finaltpfoyer.entities.Chambre;
import com.example.finaltpfoyer.entities.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ChambreRepo extends JpaRepository<Chambre, Long> {


    List<Chambre> findByNumeroChambreAndTypeC(long numeroChambre, TypeChambre typeC);

    List<Chambre> findChambreByBlocIdBlocAndTypeC(long idBloc, TypeChambre typeC);

    //Récupérer toutes les chambres d’un type donné
    @Query("SELECT c FROM Chambre c WHERE c.typeC = :typeC")
    List<Chambre> findAllByTypeC(@Param("typeC") TypeChambre typeC);

    //Lister les chambres appartenant à un bloc donné
    @Query("SELECT c FROM Chambre c WHERE c.bloc.idBloc = :idBloc")
    List<Chambre> findChambresByBlocJPQL(@Param("idBloc") Long idBloc);

    //Compter le nombre de chambres dans un bloc
    @Query("SELECT COUNT(c) FROM Chambre c WHERE c.bloc.idBloc = :idBloc")
    long countChambresByBloc(@Param("idBloc") Long idBloc);

}
