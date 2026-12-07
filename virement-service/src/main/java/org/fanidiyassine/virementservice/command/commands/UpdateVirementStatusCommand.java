package org.fanidiyassine.virementservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.fanidiyassine.virementservice.enums.VirementStatus;

@Getter @AllArgsConstructor
public class UpdateVirementStatusCommand {
    @TargetAggregateIdentifier
    private String virementId;
    private VirementStatus virementStatus;
}
