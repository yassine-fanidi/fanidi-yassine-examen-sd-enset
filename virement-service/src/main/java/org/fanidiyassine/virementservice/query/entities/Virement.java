package org.fanidiyassine.virementservice.query.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.fanidiyassine.virementservice.enums.VirementStatus;
import org.fanidiyassine.virementservice.enums.VirementType;

import java.time.Instant;

@Entity @AllArgsConstructor @NoArgsConstructor @Getter @Setter @Builder
public class Virement {
    @Id
    private String id;
    private String beneficaireId;
    private String debitedRIB;
    private double montant;
    private String description;
    private Instant date;
    private VirementType virementType;
    private VirementStatus virementStatus;
}
