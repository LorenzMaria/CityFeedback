package de.CityFeedbackSystem.beschwerdemanagement.application.services;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import de.CityFeedbackSystem.beschwerdemanagement.domain.events.DomainEvent;
import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.repositories.BeschwerdeRepository;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BenutzerId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;

// Anwendungsfälle rund um Beschwerden, enthält selbst keine Fachregeln,
// sondern koordiniert Aggregat, Repository und Veröffentlichung der Events
@Service
public class BeschwerdeService {

    private final BeschwerdeRepository beschwerdeRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BeschwerdeService(BeschwerdeRepository beschwerdeRepository, ApplicationEventPublisher eventPublisher) {
        this.beschwerdeRepository = beschwerdeRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public BeschwerdeId beschwerdeEinreichen(BenutzerId benutzerId, String beschreibung, Kategorie kategorie) {
        // Die Prüfung der Eingaben passiert im Aggregat, bei Fehlern wird hier nichts gespeichert
        Beschwerde beschwerde = Beschwerde.einreichen(benutzerId, beschreibung, kategorie);

        // Entscheidung aus Übung 4: erst speichern, dann die Events veröffentlichen
        beschwerdeRepository.speichern(beschwerde);
        veroeffentlicheEvents(beschwerde);

        return beschwerde.getId();
    }

    private void veroeffentlicheEvents(Beschwerde beschwerde) {
        for (DomainEvent event : beschwerde.getDomainEvents()) {
            eventPublisher.publishEvent(event);
        }
        beschwerde.clearDomainEvents();
    }
}
