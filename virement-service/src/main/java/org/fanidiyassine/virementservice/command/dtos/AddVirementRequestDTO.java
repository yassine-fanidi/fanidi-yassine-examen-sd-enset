package org.fanidiyassine.virementservice.command.dtos;

import org.fanidiyassine.virementservice.enums.VirementStatus;
import org.fanidiyassine.virementservice.enums.VirementType;

import java.time.Instant;

public record AddVirementRequestDTO(
        String beneficaireId,
        String debitedRIB,
        double montant,
        String description,
        VirementType virementType
) {
}
