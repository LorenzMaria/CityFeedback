package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import java.time.LocalDateTime;

import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;

// Tatsache: die Stadtverwaltung hat eine eingereichte Beschwerde angenommen
public record BeschwerdeAngenommen(
    BeschwerdeId beschwerdeId,
    LocalDateTime angenommenAm
) implements DomainEvent {
}
