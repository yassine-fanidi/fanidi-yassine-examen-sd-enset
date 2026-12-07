package org.fanidiyassine.virementservice.command.dtos;

import org.fanidiyassine.virementservice.enums.VirementStatus;

public record UpdateVirementStatusRequestDTO(
        String virementId,
        VirementStatus virementStatus
) {
}
