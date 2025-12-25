package com.example.finaltpfoyer.repositories;

import com.example.finaltpfoyer.entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UniversiteRepo extends JpaRepository<Universite, Long> {

}