package com.example.tpfoyer.Repositories;

import com.example.tpfoyer.Entity.Etudiant;
import com.example.tpfoyer.Entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository
        extends JpaRepository<Reservation,Long> {
}
