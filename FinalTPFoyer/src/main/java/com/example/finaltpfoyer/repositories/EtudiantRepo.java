package com.example.finaltpfoyer.repositories;

import com.example.finaltpfoyer.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EtudiantRepo extends JpaRepository<Etudiant, Long> {

}