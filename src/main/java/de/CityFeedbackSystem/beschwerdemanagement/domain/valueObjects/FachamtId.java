package de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects;

import java.util.Objects;
import java.util.UUID;

// Identität eines Fachamts, bleibt über den ganzen Lebenszyklus gleich
public record FachamtId(UUID wert) {

    public FachamtId {
        Objects.requireNonNull(wert, "FachamtId darf nicht null sein");
    }

    public static FachamtId neu() {
        return new FachamtId(UUID.randomUUID());
    }
}
