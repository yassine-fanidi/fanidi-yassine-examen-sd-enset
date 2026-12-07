package org.fanidiyassine.beneficiaireservice.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.fanidiyassine.beneficiaireservice.command.commands.AddBeneficiaireCommand;
import org.fanidiyassine.beneficiaireservice.enums.PersonType;
import org.fanidiyassine.beneficiaireservice.events.BeneficiaireCreatedEvent;

@Aggregate
@Slf4j
public class BeneficiaireAggregate {
    @AggregateIdentifier
    private String beneficiaireId;
    private String nom;
    private String prenom;
    private String RIB;
    private PersonType personType;

    public BeneficiaireAggregate() {}

    @CommandHandler
    public BeneficiaireAggregate(AddBeneficiaireCommand command) {
        log.info("############# AddBeneficiaireCommand Received #############");

        validerReglesMetier(command);

        AggregateLifecycle.apply(new BeneficiaireCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrenom(),
                command.getRIB(),
                command.getPersonType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaireCreatedEvent event) {
        log.info("############# Command Side BeneficiaireCreatedEvent Received #############");
        this.beneficiaireId = event.getBeneficiaireId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.RIB = event.getRIB();
        this.personType = event.getPersonType();
    }

    // --- Méthodes privées de validation (POC) ---

    private void validerReglesMetier(AddBeneficiaireCommand command) {
        if (command.getNom() == null || command.getNom().isBlank() ||
                command.getPrenom() == null || command.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le nom et le prénom du bénéficiaire sont obligatoires.");
        }

        if (command.getPersonType() == null) {
            throw new IllegalArgumentException("Le type de personne (PHYSIQUE / MORALE) est obligatoire.");
        }

        if (command.getRIB() == null || command.getRIB().isBlank()) {
            throw new IllegalArgumentException("Le RIB fourni est invalide ou rejeté par le service bancaire : " + command.getRIB());
        }
    }
}
