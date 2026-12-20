package de.CityFeedbackSystem.benachrichtigung.application.services;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import de.CityFeedbackSystem.benachrichtigung.domain.ports.MailVersand;
import de.CityFeedbackSystem.beschwerdemanagement.domain.events.BeschwerdeEingereicht;

// Policy aus Übung 3, Prozess 2, Schritt 3:
// immer wenn eine Beschwerde eingereicht wurde, bekommt die Person eine Eingangsbestätigung
@Component
public class EingangsbestaetigungListener {

    private final MailVersand mailVersand;

    public EingangsbestaetigungListener(MailVersand mailVersand) {
        this.mailVersand = mailVersand;
    }

    // TransactionalEventListener läuft erst, wenn die Beschwerde wirklich gespeichert ist,
    // scheitert das Speichern, wird auch keine Bestätigung verschickt
    @TransactionalEventListener
    public void beiBeschwerdeEingereicht(BeschwerdeEingereicht event) {
        UUID empfaengerId = event.eingereichtVon().wert();
        String betreff = "Eingangsbestätigung Ihrer Beschwerde";
        String nachricht = "Vielen Dank, Ihre Beschwerde mit der Nummer " + event.beschwerdeId().wert()
            + " ist bei uns eingegangen und wird geprüft.";
        mailVersand.senden(empfaengerId, betreff, nachricht);
    }
}
