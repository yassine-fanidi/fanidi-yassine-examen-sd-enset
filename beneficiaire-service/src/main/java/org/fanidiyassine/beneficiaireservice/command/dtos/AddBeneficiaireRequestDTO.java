package org.fanidiyassine.beneficiaireservice.command.dtos;

import org.fanidiyassine.beneficiaireservice.enums.PersonType;

public record AddBeneficiaireRequestDTO(
         String nom,
         String prenom,
         String RIB,
         PersonType personType
) {
}
