package org.fanidiyassine.virementservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.fanidiyassine.virementservice.enums.VirementStatus;
import org.fanidiyassine.virementservice.enums.VirementType;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class AddVirementCommand {
    @TargetAggregateIdentifier
    private String id;
    private String beneficaireId;
    private String debitedRIB;
    private double montant;
    private String description;
    private VirementType virementType;
}
