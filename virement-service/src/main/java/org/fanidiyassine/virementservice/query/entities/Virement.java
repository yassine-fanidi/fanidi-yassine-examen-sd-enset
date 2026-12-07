package org.fanidiyassine.virementservice.query.entities;


import org.fanidiyassine.virementservice.enums.VirementStatus;
import org.fanidiyassine.virementservice.enums.VirementType;

import java.time.Instant;

public class Virement {
    private String id;
    private String beneficaireId;
    private String debitedRIB;
    private double montant;
    private String description;
    private Instant date;
    private VirementType virementType;
    private VirementStatus virementStatus;
}
