package com.example.tpfoyer.Repositories;

import com.example.tpfoyer.Entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantRepository
        extends JpaRepository<Etudiant,Long> {
}
