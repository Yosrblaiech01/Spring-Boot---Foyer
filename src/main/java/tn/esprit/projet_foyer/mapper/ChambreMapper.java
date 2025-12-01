package tn.esprit.projet_foyer.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.projet_foyer.dto.ChambreDTO;
import tn.esprit.projet_foyer.entities.Chambre;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ChambreMapper {
    @Mapping(source = "blocs.nomBloc", target = "nomBloc")
    @Mapping(source = "typeCambre", target = "typeCambre")
    ChambreDTO toDto(Chambre chambre);

    List<ChambreDTO> toDtoList(List<Chambre> chambres);

}
