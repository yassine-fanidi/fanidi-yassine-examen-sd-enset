package org.fanidiyassine.beneficiaireservice.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.QueryHandler;
import org.fanidiyassine.beneficiaireservice.query.entities.Beneficiaire;
import org.fanidiyassine.beneficiaireservice.query.queries.GetAllBeneficiaires;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
public class BeneficiaireQueryController {
    private QueryGateway queryGateway;
    public BeneficiaireQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/beneficaires")
    public CompletableFuture<List<Beneficiaire>> getBeneficiaires(){
        return queryGateway.query(new GetAllBeneficiaires(), ResponseTypes.multipleInstancesOf(Beneficiaire.class));
    }
}
