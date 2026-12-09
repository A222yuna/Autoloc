package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.Entity.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // RequestDto -> Entité (création)
    @Mapping(target = "idClient", ignore = true)          // généré par la base
    @Mapping(target = "numPermis", ignore = true)         // pas dans le DTO
    @Mapping(target = "reservations", ignore = true)      // relation, pas dans le DTO
    @Mapping(target = "dateInscription", expression = "java(java.time.LocalDate.now())")
    Client toEntity(ClientRequestDto dto);

    // Entité -> ResponseDto (consultation)
    ClientResponseDto toResponseDto(Client client);
}