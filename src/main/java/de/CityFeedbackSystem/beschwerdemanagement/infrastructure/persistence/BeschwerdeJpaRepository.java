package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.persistence;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

// Spring Data erzeugt die Umsetzung automatisch, z.B. save() und findById()
public interface BeschwerdeJpaRepository extends JpaRepository<BeschwerdeJpaEntity, UUID> {
}
