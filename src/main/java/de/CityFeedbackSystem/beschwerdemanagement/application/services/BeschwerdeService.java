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

// Anwendungsfälle rund um Beschwerden: erzeugt das Aggregat, speichert es über das Repository
// und veröffentlicht danach seine Events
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
        // Das Aggregat prüft die Eingaben und wirft bei ungültigen Werten eine Exception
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
