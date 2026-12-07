package org.fanidiyassine.beneficiaireservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.fanidiyassine.beneficiaireservice.enums.PersonType;

@Getter @AllArgsConstructor
public class AddBeneficiaireCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String RIB;
    private PersonType personType;
}
