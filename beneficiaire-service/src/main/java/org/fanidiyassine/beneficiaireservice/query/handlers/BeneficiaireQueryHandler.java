package org.fanidiyassine.beneficiaireservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.fanidiyassine.beneficiaireservice.query.entities.Beneficiaire;
import org.fanidiyassine.beneficiaireservice.query.queries.GetAllBeneficiaires;
import org.fanidiyassine.beneficiaireservice.query.repositories.BeneficiaireRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaireQueryHandler {
    private BeneficiaireRepository beneficiaireRepository;
    public BeneficiaireQueryHandler(BeneficiaireRepository beneficiaireRepository) {
        this.beneficiaireRepository = beneficiaireRepository;
    }
    @QueryHandler
    public List<Beneficiaire> handle(GetAllBeneficiaires query){
        return beneficiaireRepository.findAll();
    }
}
