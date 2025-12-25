package com.example.finaltpfoyer.repositories;

import com.example.finaltpfoyer.entities.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface FoyerRepo extends JpaRepository<Foyer, Long> {

}