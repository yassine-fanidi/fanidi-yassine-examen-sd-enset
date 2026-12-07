package org.fanidiyassine.beneficiaireservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.fanidiyassine.beneficiaireservice.enums.PersonType;

@Entity @AllArgsConstructor @NoArgsConstructor @Getter @Setter @Builder
public class Beneficiaire {
    @Id
    private String id;
    private String nom;
    private String prenom;
    private String RIB;
    private PersonType personType;
}
