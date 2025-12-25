package com.example.finaltpfoyer.repositories;

import com.example.finaltpfoyer.entities.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface BlocRepo extends JpaRepository<Bloc, Long> {

}