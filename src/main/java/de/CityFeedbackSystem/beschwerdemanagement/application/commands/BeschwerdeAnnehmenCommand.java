package de.CityFeedbackSystem.beschwerdemanagement.application.commands;

import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;

// Beschreibt den Auftrag, eine eingereichte Beschwerde anzunehmen
// Ob der Statusübergang erlaubt ist, prüft das Aggregat beim Annehmen
public record BeschwerdeAnnehmenCommand(
    BeschwerdeId beschwerdeId
) {
}
