package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Chambre;
import com.example.finaltpfoyer.entities.ChambreDTO;

public interface Imapper {
    public ChambreDTO getChambredto(long id);
    public ChambreDTO convertToDTO(Chambre chambre);
}
