package com.example.finaltpfoyer.services;

import com.example.finaltpfoyer.entities.Chambre;
import com.example.finaltpfoyer.entities.ChambredtoMapDtruct;
import com.example.finaltpfoyer.repositories.ChambreRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChambreMapperService {
    private final ChambreRepo chambreRepo;
    private final com.example.finaltpfoyer.services.ChambreMapper chambreMapper;

    public ChambredtoMapDtruct getCham(long id){
        Chambre c= chambreRepo.findById(id).orElseThrow();
        return chambreMapper.toDto(c);
    }
}
