package de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects;

import java.time.LocalDateTime;
import java.util.Objects;

// Ein Eintrag in der Historie: welcher Status wann erreicht wurde
public record StatusHistorie(BeschwerdeStatus status, LocalDateTime geaendertAm) {

    public StatusHistorie {
        Objects.requireNonNull(status, "status darf nicht null sein");
        Objects.requireNonNull(geaendertAm, "geaendertAm darf nicht null sein");
    }
}
