package org.fanidiyassine.virementservice.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.fanidiyassine.virementservice.command.commands.AddVirementCommand;
import org.fanidiyassine.virementservice.command.commands.UpdateVirementStatusCommand;
import org.fanidiyassine.virementservice.enums.VirementStatus;
import org.fanidiyassine.virementservice.enums.VirementType;
import org.fanidiyassine.virementservice.events.VirementCreatedEvent;
import org.fanidiyassine.virementservice.events.VirementStatusUpdatedStatusEvent;

@Aggregate
@Slf4j
public class VirementAggregate {
    @AggregateIdentifier
    private String virementId;
    private String beneficaireId;
    private String debitedRIB;
    private double montant;
    private String description;
    private VirementType virementType;
    private VirementStatus virementStatus;

    public VirementAggregate() {}

    @CommandHandler
    public VirementAggregate(AddVirementCommand command) {
        log.info("######### AddVirementCommand Received #########");

        if (command.getMontant() <= 100.0) {
            throw new IllegalArgumentException("Le montant du virement doit être strictement supérieur à 100 DH.");
        }

        // Vérification simulée du solde du compte source
        if (command.getDebitedRIB() == null || command.getDebitedRIB().isEmpty()) {
            throw new IllegalStateException("Solde insuffisant sur le compte source (" + command.getDebitedRIB() + ") pour couvrir le montant de " + command.getMontant() + " DH.");
        }

        AggregateLifecycle.apply(new VirementCreatedEvent(
                command.getId(),
                command.getBeneficaireId(),
                command.getDebitedRIB(),
                command.getMontant(),
                command.getDescription(),
                command.getVirementType(),
                VirementStatus.PENDING
        ));
    }

    @EventSourcingHandler
    public void on(VirementCreatedEvent event) {
        log.info("######### Command Side VirementCreatedEvent Received #########");
        this.virementId = event.getId();
        this.beneficaireId = event.getBeneficaireId();
        this.debitedRIB = event.getDebitedRIB();
        this.montant = event.getMontant();
        this.description = event.getDescription();
        this.virementType = event.getVirementType();
        this.virementStatus = event.getVirementStatus();
    }

    @CommandHandler
    public void handle(UpdateVirementStatusCommand command) {
        log.info("########## UpdateVirementStatusCommand Received #########");
        if (command.getVirementStatus() == null) {
            throw new RuntimeException("VirementStatus sended is null");
        }
        if(command.getVirementStatus().equals(this.virementStatus)) {
            throw new RuntimeException("VirementStatus sended is the same as VirementStatus");
        }
        AggregateLifecycle.apply(new VirementStatusUpdatedStatusEvent(
                command.getVirementId(),
                command.getVirementStatus()
        ));
    }

    @EventSourcingHandler
    public void on(VirementStatusUpdatedStatusEvent event){
        log.info("########### Command Side  VirementStatusUpdatedStatusEvent Received #########");
        this.virementStatus = event.getVirementStatus();
    }
}
