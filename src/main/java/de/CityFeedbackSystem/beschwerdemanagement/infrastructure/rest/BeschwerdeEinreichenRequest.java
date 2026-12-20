package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.rest;

import java.util.UUID;

import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;

// Daten, die das Frontend als JSON an POST /api/beschwerden schickt
public record BeschwerdeEinreichenRequest(UUID benutzerId, String beschreibung, Kategorie kategorie) {
}
