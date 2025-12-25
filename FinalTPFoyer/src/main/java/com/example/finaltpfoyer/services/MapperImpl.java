package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Chambre;
import com.example.finaltpfoyer.entities.ChambreDTO;
import com.example.finaltpfoyer.repositories.ChambreRepo;
import com.example.finaltpfoyer.services.Imapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MapperImpl implements Imapper {
    private final ChambreRepo chambrerepo;
    @Override
    public ChambreDTO getChambredto(long id) {
        Chambre chambre =chambrerepo.findById(id).orElseThrow(null);
        return convertToDTO(chambre);
    }

    @Override
    public ChambreDTO convertToDTO(Chambre chambre) {
        ChambreDTO dto = new ChambreDTO();
        dto.setNumeroChambre(chambre.getNumeroChambre());
        return dto;
    }
}