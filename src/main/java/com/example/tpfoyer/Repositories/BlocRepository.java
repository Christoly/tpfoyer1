package com.example.tpfoyer.Repositories;

import com.example.tpfoyer.Entity.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlocRepository
        extends JpaRepository<Bloc,Long> {
}
