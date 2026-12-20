package de.CityFeedbackSystem.beschwerdemanagement.domain.repositories;

import java.util.Optional;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;

// Port: beschreibt nur, was die Domäne braucht, wie gespeichert wird, entscheidet die Infrastruktur
public interface BeschwerdeRepository {

    void speichern(Beschwerde beschwerde);

    // Leer, wenn es keine Beschwerde mit dieser ID gibt
    Optional<Beschwerde> findeNachId(BeschwerdeId id);
}
