package com.example.tpfoyer.Repositories;

import com.example.tpfoyer.Entity.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChambreRepository
         extends JpaRepository<Chambre,Long> {

}
