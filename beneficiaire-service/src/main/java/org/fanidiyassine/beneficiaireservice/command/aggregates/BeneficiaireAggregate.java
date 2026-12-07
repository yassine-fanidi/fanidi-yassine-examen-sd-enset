package org.fanidiyassine.beneficiaireservice.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.fanidiyassine.beneficiaireservice.command.commands.AddBeneficiaireCommand;
import org.fanidiyassine.beneficiaireservice.enums.PersonType;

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
        log.info("############# AddBeneficiaireCommand Received");

        AggregateLifecycle.apply(new BeneficiaireCreatedEvent());
    }
}
