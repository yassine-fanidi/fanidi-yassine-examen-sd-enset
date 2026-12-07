package org.fanidiyassine.beneficiaireservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.fanidiyassine.beneficiaireservice.events.BeneficiaireCreatedEvent;
import org.fanidiyassine.beneficiaireservice.query.entities.Beneficiaire;
import org.fanidiyassine.beneficiaireservice.query.repositories.BeneficiaireRepository;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BeneficiaireEventHandler {
    private BeneficiaireRepository  beneficiaireRepository;
    public BeneficiaireEventHandler(BeneficiaireRepository  beneficiaireRepository) {
        this.beneficiaireRepository = beneficiaireRepository;
    }

    @EventHandler
    public Beneficiaire on(BeneficiaireCreatedEvent event){
        log.info("########## Query Side BeneficiaireCreatedEvent Received");
        Beneficiaire beneficiaire = new Beneficiaire(
                event.getBeneficiaireId(),
                event.getNom(),
                event.getPrenom(),
                event.getRIB(),
                event.getPersonType()
        );
        return beneficiaireRepository.save(beneficiaire);
    }
}
