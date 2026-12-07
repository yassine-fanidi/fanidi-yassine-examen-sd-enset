package org.fanidiyassine.virementservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.fanidiyassine.virementservice.query.entities.Virement;
import org.fanidiyassine.virementservice.query.queries.GetAllVirements;
import org.fanidiyassine.virementservice.query.repositories.VirementRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VirementQueryHandler {
    private VirementRepository virementRepository;
    public VirementQueryHandler(VirementRepository virementRepository) {
        this.virementRepository = virementRepository;
    }

    @QueryHandler
    public List<Virement> handle(GetAllVirements query) {
        return virementRepository.findAll();
    }
}
