package org.fanidiyassine.beneficiaireservice.command.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.fanidiyassine.beneficiaireservice.command.commands.AddBeneficiaireCommand;
import org.fanidiyassine.beneficiaireservice.command.dtos.AddBeneficiaireRequestDTO;
import org.fanidiyassine.beneficiaireservice.query.entities.Beneficiaire;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commande/beneficiaires")
public class BeneficiaireCommandController {
    private CommandGateway commandGateway;
    public BeneficiaireCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }
    @PostMapping("/add")
    public CompletableFuture<String> addBeneficiaire(@RequestBody AddBeneficiaireRequestDTO request) {
        return commandGateway.send(new AddBeneficiaireCommand(
                UUID.randomUUID().toString(),
                request.nom(),
                request.prenom(),
                request.RIB(),
                request.personType()
        ));
    }
}
