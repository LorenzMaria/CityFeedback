package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.rest;

import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import de.CityFeedbackSystem.beschwerdemanagement.application.services.BeschwerdeService;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BenutzerId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;

// Nimmt unter POST /api/beschwerden neue Beschwerden entgegen, reicht sie über den BeschwerdeService ein
// und gibt die neue ID zurück
@RestController
public class BeschwerdeController {

    private final BeschwerdeService beschwerdeService;

    public BeschwerdeController(BeschwerdeService beschwerdeService) {
        this.beschwerdeService = beschwerdeService;
    }

    @PostMapping("/api/beschwerden")
    public ResponseEntity<Map<String, UUID>> beschwerdeEinreichen(@RequestBody BeschwerdeEinreichenRequest request) {
        BeschwerdeId id = beschwerdeService.beschwerdeEinreichen(
            new BenutzerId(request.benutzerId()),
            request.beschreibung(),
            request.kategorie());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id.wert()));
    }
}
