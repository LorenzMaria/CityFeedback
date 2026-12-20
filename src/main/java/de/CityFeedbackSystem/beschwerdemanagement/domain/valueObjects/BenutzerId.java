package de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects;

import java.util.Objects;
import java.util.UUID;

// Verweis auf ein Benutzerkonto, die Beschwerde kennt nur die ID und nicht das ganze Konto
public record BenutzerId(UUID wert) {

    public BenutzerId {
        Objects.requireNonNull(wert, "BenutzerId darf nicht null sein");
    }

    public static BenutzerId neu() {
        return new BenutzerId(UUID.randomUUID());
    }
}
