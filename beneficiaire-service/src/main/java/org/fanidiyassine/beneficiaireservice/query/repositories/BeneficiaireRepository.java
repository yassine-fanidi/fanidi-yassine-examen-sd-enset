package org.fanidiyassine.beneficiaireservice.query.repositories;

import org.fanidiyassine.beneficiaireservice.query.entities.Beneficiaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaireRepository extends JpaRepository<Beneficiaire, String> {
}
