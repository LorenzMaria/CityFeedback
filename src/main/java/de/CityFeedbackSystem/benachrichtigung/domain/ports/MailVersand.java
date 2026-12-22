package de.CityFeedbackSystem.benachrichtigung.domain.ports;

import java.util.UUID;

// Port zum Versenden einer Mail an eine Person, die Umsetzung liegt in der Infrastruktur
public interface MailVersand {

    void senden(UUID empfaengerId, String betreff, String nachricht);
}
