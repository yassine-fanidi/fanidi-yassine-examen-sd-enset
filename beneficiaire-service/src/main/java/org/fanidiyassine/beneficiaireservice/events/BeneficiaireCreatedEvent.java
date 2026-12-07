package org.fanidiyassine.beneficiaireservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.fanidiyassine.beneficiaireservice.enums.PersonType;

@Getter
@AllArgsConstructor
public class BeneficiaireCreatedEvent {
    private String beneficiaireId;
    private String nom;
    private String prenom;
    private String RIB;
    private PersonType personType;
}
