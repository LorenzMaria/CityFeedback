package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.model.BeschwerdeTestFixtures.neueBeschwerde;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.model.BeschwerdeTestFixtures.testBenutzer;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Prüft, dass eine eingereichte Beschwerde das Event BeschwerdeEingereicht mit ihren Daten erzeugt
// und wie die Event-Liste geleert und geschützt wird
class BeschwerdeEingereichtTest {

    @Test
    @DisplayName("Beim Einreichen entsteht genau ein Event BeschwerdeEingereicht")
    void sollteBeimEinreichenEventErzeugen() {

        // Act
        Beschwerde beschwerde = neueBeschwerde();

        // Assert
        List<DomainEvent> events = beschwerde.getDomainEvents();
        assertThat(events).hasSize(1);
        assertThat(events.get(0)).isInstanceOf(BeschwerdeEingereicht.class);
    }

    @Test
    @DisplayName("Das Event enthält die Daten der eingereichten Beschwerde")
    void sollteEventMitDatenDerBeschwerdeFuellen() {

        // Act
        Beschwerde beschwerde = neueBeschwerde();

        // Assert
        BeschwerdeEingereicht event = (BeschwerdeEingereicht) beschwerde.getDomainEvents().get(0);
        assertThat(event.beschwerdeId()).isEqualTo(beschwerde.getId());
        assertThat(event.eingereichtVon()).isEqualTo(testBenutzer());
        assertThat(event.kategorie()).isEqualTo(Kategorie.INFRASTRUKTUR);
        assertThat(event.eingereichtAm()).isEqualTo(beschwerde.getEingereichtAm());
    }

    @Test
    @DisplayName("Nach dem Leeren sind keine Events mehr vorhanden")
    void sollteEventsNachDemLeerenEntfernen() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();

        // Act
        beschwerde.clearDomainEvents();

        // Assert
        assertThat(beschwerde.getDomainEvents()).isEmpty();
    }

    @Test
    @DisplayName("Annehmen erzeugt kein weiteres Event BeschwerdeEingereicht")
    void sollteBeimAnnehmenKeinWeiteresEingereichtEventErzeugen() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();
        beschwerde.clearDomainEvents();

        // Act
        beschwerde.annehmen();

        // Assert
        assertThat(beschwerde.getDomainEvents()).noneMatch(BeschwerdeEingereicht.class::isInstance);
    }

    @Test
    @DisplayName("Die Event-Liste kann von außen nicht verändert werden")
    void sollteEventListeVorAenderungenSchuetzen() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();

        // Act & Assert
        assertThatThrownBy(() -> beschwerde.getDomainEvents().clear())
            .isInstanceOf(UnsupportedOperationException.class);
        assertThat(beschwerde.getDomainEvents()).hasSize(1);
    }
}
