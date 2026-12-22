package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import java.time.LocalDateTime;

import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BenutzerId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;

// Tatsache: eine Bürgerin oder ein Bürger hat eine neue Beschwerde eingereicht
public record BeschwerdeEingereicht(
    BeschwerdeId beschwerdeId,
    BenutzerId eingereichtVon,
    Kategorie kategorie,
    LocalDateTime eingereichtAm
) implements DomainEvent {
}
