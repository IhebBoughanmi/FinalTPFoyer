package com.example.finaltpfoyer.services;


import com.example.finaltpfoyer.entities.Chambre;
import com.example.finaltpfoyer.entities.ChambredtoMapDtruct;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChambreMapper {
    @Mapping(target = "number", source="numeroChambre")
    ChambredtoMapDtruct toDto(Chambre chambre);
    public ChambredtoMapDtruct getChambre(Long id);

}