package org.fanidiyassine.virementservice.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.fanidiyassine.virementservice.query.entities.Virement;
import org.fanidiyassine.virementservice.query.queries.GetAllVirements;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
public class VirementQueryController {
    private QueryGateway queryGateway;
    public VirementQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/virements")
    public CompletableFuture<List<Virement>> getVirements() {
        return queryGateway.query(new GetAllVirements(), ResponseTypes.multipleInstancesOf(Virement.class));
    }
}
