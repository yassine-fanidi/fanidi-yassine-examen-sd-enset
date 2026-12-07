package org.fanidiyassine.virementservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.fanidiyassine.virementservice.events.VirementCreatedEvent;
import org.fanidiyassine.virementservice.events.VirementStatusUpdatedStatusEvent;
import org.fanidiyassine.virementservice.query.entities.Virement;
import org.fanidiyassine.virementservice.query.repositories.VirementRepository;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class VirementEventHandler {
    private VirementRepository virementRepository;
    public VirementEventHandler(VirementRepository virementRepository) {
        this.virementRepository = virementRepository;
    }

    @EventHandler
    public void on(VirementCreatedEvent event, EventMessage eventMessage){
        log.info("########### Query Side VirementCreatedEvent Received #########");
        Virement virement = new Virement(
                event.getId(),
                event.getBeneficaireId(),
                event.getDebitedRIB(),
                event.getMontant(),
                event.getDescription(),
                eventMessage.getTimestamp(),
                event.getVirementType(),
                event.getVirementStatus()
        );
        virementRepository.save(virement);
    }

    @EventHandler
    public void on(VirementStatusUpdatedStatusEvent event){
        log.info("########### Query Side VirementStatusUpdatedStatusEvent Received #########");
        Virement virement = virementRepository.findById(event.getVirementId()).get();
        virement.setVirementStatus(event.getVirementStatus());
        virementRepository.save(virement);
    }
}
