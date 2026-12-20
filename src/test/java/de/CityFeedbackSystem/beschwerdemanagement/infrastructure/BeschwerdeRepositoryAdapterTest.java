package de.CityFeedbackSystem.beschwerdemanagement.infrastructure;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Fachamt;
import de.CityFeedbackSystem.beschwerdemanagement.domain.repositories.BeschwerdeRepository;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.StatusHistorie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.temporal.ChronoUnit;
import java.util.Optional;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.model.BeschwerdeTestFixtures.neueBeschwerde;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.model.BeschwerdeTestFixtures.zustaendigesFachamt;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

// Integrationstest: prüft das Speichern und Laden über JPA mit der echten H2-Datenbank
@SpringBootTest
class BeschwerdeRepositoryAdapterTest {

    @Autowired
    private BeschwerdeRepository beschwerdeRepository;

    @Test
    @DisplayName("Eine neu eingereichte Beschwerde wird gespeichert und wieder geladen")
    void sollteNeueBeschwerdeSpeichernUndLaden() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();

        // Act
        beschwerdeRepository.speichern(beschwerde);
        Optional<Beschwerde> geladen = beschwerdeRepository.findeNachId(beschwerde.getId());

        // Assert
        assertThat(geladen).isPresent();
        Beschwerde ergebnis = geladen.get();
        assertThat(ergebnis.getId()).isEqualTo(beschwerde.getId());
        assertThat(ergebnis.getEingereichtVon()).isEqualTo(beschwerde.getEingereichtVon());
        assertThat(ergebnis.getBeschreibung()).isEqualTo(beschwerde.getBeschreibung());
        assertThat(ergebnis.getKategorie()).isEqualTo(beschwerde.getKategorie());
        assertThat(ergebnis.getStatus()).isEqualTo(BeschwerdeStatus.EINGEREICHT);
        assertThat(ergebnis.getZustaendigesFachamt()).isEmpty();
        // Die Datenbank speichert die Zeit nicht beliebig genau, deshalb nur auf die Millisekunde genau vergleichen
        assertThat(ergebnis.getEingereichtAm()).isCloseTo(beschwerde.getEingereichtAm(), within(1, ChronoUnit.MILLIS));
    }

    @Test
    @DisplayName("Statuswechsel, Historie und Fachamt bleiben beim erneuten Speichern erhalten")
    void sollteGeaenderteBeschwerdeVollstaendigSpeichern() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();
        beschwerdeRepository.speichern(beschwerde);
        Fachamt fachamt = zustaendigesFachamt();
        beschwerde.annehmen();
        beschwerde.weiterleiten(fachamt);

        // Act
        beschwerdeRepository.speichern(beschwerde);
        Beschwerde geladen = beschwerdeRepository.findeNachId(beschwerde.getId()).get();

        // Assert
        assertThat(geladen.getStatus()).isEqualTo(BeschwerdeStatus.WEITERGELEITET);
        assertThat(geladen.getZustaendigesFachamt()).contains(fachamt.getId());
        assertThat(geladen.getStatusHistorie())
            .extracting(StatusHistorie::status)
            .containsExactly(
                BeschwerdeStatus.EINGEREICHT,
                BeschwerdeStatus.ANGENOMMEN,
                BeschwerdeStatus.WEITERGELEITET
            );
        for (int i = 0; i < beschwerde.getStatusHistorie().size(); i++) {
            assertThat(geladen.getStatusHistorie().get(i).geaendertAm())
                .isCloseTo(beschwerde.getStatusHistorie().get(i).geaendertAm(), within(1, ChronoUnit.MILLIS));
        }
    }

    @Test
    @DisplayName("Eine geladene Beschwerde bringt keine Events mit, weil nichts Neues passiert ist")
    void sollteBeimLadenKeineEventsErzeugen() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();
        beschwerdeRepository.speichern(beschwerde);

        // Act
        Beschwerde geladen = beschwerdeRepository.findeNachId(beschwerde.getId()).get();

        // Assert
        assertThat(geladen.getDomainEvents()).isEmpty();
    }

    @Test
    @DisplayName("Für eine unbekannte ID wird nichts gefunden")
    void sollteBeiUnbekannterIdNichtsFinden() {
        assertThat(beschwerdeRepository.findeNachId(BeschwerdeId.neu())).isEmpty();
    }
}
