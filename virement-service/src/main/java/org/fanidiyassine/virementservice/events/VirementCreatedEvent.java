package org.fanidiyassine.virementservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.fanidiyassine.virementservice.enums.VirementStatus;
import org.fanidiyassine.virementservice.enums.VirementType;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class VirementCreatedEvent {
    private String id;
    private String beneficaireId;
    private String debitedRIB;
    private double montant;
    private String description;
    private VirementType virementType;
    private VirementStatus virementStatus;
}
