package de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects;

import java.util.Objects;
import java.util.UUID;

// Verweist über eine UUID auf das Benutzerkonto, das die Beschwerde eingereicht hat
public record BenutzerId(UUID wert) {

    public BenutzerId {
        Objects.requireNonNull(wert, "BenutzerId darf nicht null sein");
    }

    public static BenutzerId neu() {
        return new BenutzerId(UUID.randomUUID());
    }
}
