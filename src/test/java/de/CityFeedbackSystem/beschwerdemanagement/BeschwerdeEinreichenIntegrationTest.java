package de.CityFeedbackSystem.beschwerdemanagement;

import de.CityFeedbackSystem.benachrichtigung.domain.ports.MailVersand;
import de.CityFeedbackSystem.beschwerdemanagement.application.commands.BeschwerdeEinreichenCommand;
import de.CityFeedbackSystem.beschwerdemanagement.application.services.BeschwerdeService;
import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.repositories.BeschwerdeRepository;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import de.CityFeedbackSystem.beschwerdemanagement.infrastructure.persistence.BeschwerdeJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.model.BeschwerdeTestFixtures.testBenutzer;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Integrationstest für den ganzen Weg: Service, Datenbank, Event und Eingangsbestätigung
// Jeder Test committet seine Transaktion, erst danach ruft Spring den EingangsbestaetigungListener auf
@SpringBootTest
class BeschwerdeEinreichenIntegrationTest {

    @Autowired
    private BeschwerdeService beschwerdeService;

    @Autowired
    private BeschwerdeRepository beschwerdeRepository;

    @Autowired
    private BeschwerdeJpaRepository beschwerdeJpaRepository;

    @Autowired
    private FakeMailVersand fakeMailVersand;

    @BeforeEach
    void setUp() {
        fakeMailVersand.leeren();
    }

    @Test
    @DisplayName("Eine eingereichte Beschwerde wird gespeichert und die Person bekommt eine Eingangsbestätigung")
    void sollteBeschwerdeSpeichernUndEingangsbestaetigungSenden() {

        // Act
        BeschwerdeId id = beschwerdeService.beschwerdeEinreichen(new BeschwerdeEinreichenCommand(
            testBenutzer(),
            "Straßenbeleuchtung funktioniert nicht",
            Kategorie.INFRASTRUKTUR
        ));

        // Assert: Beschwerde liegt in der Datenbank
        Optional<Beschwerde> gespeichert = beschwerdeRepository.findeNachId(id);
        assertThat(gespeichert).isPresent();
        assertThat(gespeichert.get().getStatus()).isEqualTo(BeschwerdeStatus.EINGEREICHT);

        // Assert: genau eine Eingangsbestätigung an die richtige Person mit der Beschwerde-Nummer
        assertThat(fakeMailVersand.getGesendeteMails()).hasSize(1);
        GesendeteMail mail = fakeMailVersand.getGesendeteMails().get(0);
        assertThat(mail.empfaengerId()).isEqualTo(testBenutzer().wert());
        assertThat(mail.betreff()).contains("Eingangsbestätigung");
        assertThat(mail.nachricht()).contains(id.wert().toString());
    }

    @Test
    @DisplayName("Bei ungültiger Beschreibung wird nichts gespeichert und keine Bestätigung verschickt")
    void sollteBeiUngueltigerBeschreibungNichtsSpeichernUndNichtsSenden() {

        // Arrange
        long anzahlVorher = beschwerdeJpaRepository.count();

        // Act & Assert
        assertThatThrownBy(() -> beschwerdeService.beschwerdeEinreichen(
            new BeschwerdeEinreichenCommand(testBenutzer(), "kurz", Kategorie.INFRASTRUKTUR)))
            .isInstanceOf(IllegalArgumentException.class);

        assertThat(beschwerdeJpaRepository.count()).isEqualTo(anzahlVorher);
        assertThat(fakeMailVersand.getGesendeteMails()).isEmpty();
    }

    @Test
    @DisplayName("Bei zu langer Beschreibung meldet die Domäne den Fehler, bevor die Datenbank etwas merkt")
    void sollteBeiZuLangerBeschreibungNichtsSpeichernUndNichtsSenden() {

        // Arrange
        long anzahlVorher = beschwerdeJpaRepository.count();
        String zuLang = "a".repeat(Beschwerde.MAX_BESCHREIBUNG_LAENGE + 1);

        // Act & Assert
        assertThatThrownBy(() -> beschwerdeService.beschwerdeEinreichen(
            new BeschwerdeEinreichenCommand(testBenutzer(), zuLang, Kategorie.INFRASTRUKTUR)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("höchstens");

        assertThat(beschwerdeJpaRepository.count()).isEqualTo(anzahlVorher);
        assertThat(fakeMailVersand.getGesendeteMails()).isEmpty();
    }

    // Ersetzt im Test den LogMailVersand, damit wir prüfen können, was verschickt wurde
    @TestConfiguration
    static class FakeMailVersandKonfiguration {

        @Bean
        @Primary
        FakeMailVersand fakeMailVersand() {
            return new FakeMailVersand();
        }
    }

    record GesendeteMail(UUID empfaengerId, String betreff, String nachricht) {
    }

    // Merkt sich alle Mails in einer Liste, die der Test danach auswertet
    static class FakeMailVersand implements MailVersand {

        private final List<GesendeteMail> gesendeteMails = new ArrayList<>();

        @Override
        public void senden(UUID empfaengerId, String betreff, String nachricht) {
            gesendeteMails.add(new GesendeteMail(empfaengerId, betreff, nachricht));
        }

        List<GesendeteMail> getGesendeteMails() {
            return gesendeteMails;
        }

        void leeren() {
            gesendeteMails.clear();
        }
    }
}
