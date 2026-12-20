package de.CityFeedbackSystem.benachrichtigung.domain.ports;

import java.util.UUID;

// Port: niemand hängt direkt vom Mail-Anbieter ab, die Umsetzung liegt in der Infrastruktur
public interface MailVersand {

    void senden(UUID empfaengerId, String betreff, String nachricht);
}
