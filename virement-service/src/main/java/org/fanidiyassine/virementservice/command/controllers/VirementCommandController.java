package org.fanidiyassine.virementservice.command.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.fanidiyassine.virementservice.command.commands.AddVirementCommand;
import org.fanidiyassine.virementservice.command.commands.UpdateVirementStatusCommand;
import org.fanidiyassine.virementservice.command.dtos.AddVirementRequestDTO;
import org.fanidiyassine.virementservice.command.dtos.UpdateVirementStatusRequestDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/virements")
public class VirementCommandController {
    private CommandGateway commandGateway;
    public VirementCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addVirement(@RequestBody AddVirementRequestDTO request){
        return commandGateway.send(new AddVirementCommand(
                UUID.randomUUID().toString(),
                request.beneficaireId(),
                request.debitedRIB(),
                request.montant(),
                request.description(),
                request.virementType()
        ));
    }

    @PostMapping("updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateVirementStatusRequestDTO request){
        return commandGateway.send(new UpdateVirementStatusCommand(
                request.virementId(),
                request.virementStatus()
        ));
    }
}
