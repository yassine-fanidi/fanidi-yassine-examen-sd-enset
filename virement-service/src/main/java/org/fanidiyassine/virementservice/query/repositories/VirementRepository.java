package org.fanidiyassine.virementservice.query.repositories;

import org.fanidiyassine.virementservice.query.entities.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepository extends JpaRepository<Virement,String> {
}
