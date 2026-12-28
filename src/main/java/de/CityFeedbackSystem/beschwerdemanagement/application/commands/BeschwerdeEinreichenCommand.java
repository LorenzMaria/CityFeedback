package de.CityFeedbackSystem.beschwerdemanagement.application.commands;

import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BenutzerId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;

// Beschreibt den Auftrag, eine Beschwerde einzureichen, mit allen wesentlichen Angaben (Benutzer, Beschreibung, Kategorie)
// Die Werte prüft das Aggregat beim Einreichen
public record BeschwerdeEinreichenCommand(
    BenutzerId benutzerId,
    String beschreibung,
    Kategorie kategorie
) {
}
