package com.example.tpfoyer.Services;

import com.example.tpfoyer.Entity.Chambre;

import java.util.List;

public interface IChambreService {

    public List<Chambre> retrieveAllChambre();
    public Chambre retrieveChambre(Long ChambreId);
    public Chambre addChambre(Chambre c);
    public void removeChambre(Long ChambreId);
    public Chambre modifyChambre(Chambre chambre);

}
