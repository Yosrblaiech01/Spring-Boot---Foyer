package tn.esprit.projet_foyer.dto;


import lombok.*;
import tn.esprit.projet_foyer.entities.TypeCambre;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChambreDTO {
    private TypeCambre typeCambre;
    private String nomBloc;




}
