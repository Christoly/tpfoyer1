package com.example.tpfoyer.Repositories;

import com.example.tpfoyer.Entity.Foyer;
import com.example.tpfoyer.Entity.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UniversiteRepository
        extends JpaRepository<Universite,Long> {
}
