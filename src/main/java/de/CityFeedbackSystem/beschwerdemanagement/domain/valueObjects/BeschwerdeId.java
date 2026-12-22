package de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects;

import java.util.Objects;
import java.util.UUID;

// Identität einer Beschwerde, bleibt über den ganzen Lebenszyklus gleich
public record BeschwerdeId(UUID wert) {

    public BeschwerdeId {
        Objects.requireNonNull(wert, "BeschwerdeId darf nicht null sein");
    }

    public static BeschwerdeId neu() {
        return new BeschwerdeId(UUID.randomUUID());
    }
}
