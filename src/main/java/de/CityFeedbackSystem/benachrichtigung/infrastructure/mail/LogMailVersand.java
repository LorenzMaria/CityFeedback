package de.CityFeedbackSystem.benachrichtigung.infrastructure.mail;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import de.CityFeedbackSystem.benachrichtigung.domain.ports.MailVersand;

// Setzt MailVersand um, indem Empfänger, Betreff und Nachricht ins Log geschrieben werden
@Component
public class LogMailVersand implements MailVersand {

    private static final Logger LOG = LoggerFactory.getLogger(LogMailVersand.class);

    @Override
    public void senden(UUID empfaengerId, String betreff, String nachricht) {
        LOG.info("Mail an Benutzer {} | Betreff: {} | {}", empfaengerId, betreff, nachricht);
    }
}
