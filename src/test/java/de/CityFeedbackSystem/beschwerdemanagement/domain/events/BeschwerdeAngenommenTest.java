package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import de.CityFeedbackSystem.beschwerdemanagement.domain.exception.UngueltigerBeschwerdeStatusException;
import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.StatusHistorie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.model.BeschwerdeTestFixtures.neueBeschwerde;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Prüft, dass eine angenommene Beschwerde das Event BeschwerdeAngenommen mit ihren Daten erzeugt
class BeschwerdeAngenommenTest {

    @Test
    @DisplayName("Beim Annehmen entsteht genau ein Event BeschwerdeAngenommen")
    void sollteBeimAnnehmenEventErzeugen() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();
        beschwerde.clearDomainEvents();

        // Act
        beschwerde.annehmen();

        // Assert
        List<DomainEvent> events = beschwerde.getDomainEvents();
        assertThat(events).hasSize(1);
        assertThat(events.get(0)).isInstanceOf(BeschwerdeAngenommen.class);
    }

    @Test
    @DisplayName("Das Event enthält die ID und den Zeitpunkt der Annahme")
    void sollteEventMitDatenDerBeschwerdeFuellen() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();
        beschwerde.clearDomainEvents();

        // Act
        beschwerde.annehmen();

        // Assert
        BeschwerdeAngenommen event = (BeschwerdeAngenommen) beschwerde.getDomainEvents().get(0);
        List<StatusHistorie> historie = beschwerde.getStatusHistorie();
        assertThat(event.beschwerdeId()).isEqualTo(beschwerde.getId());
        assertThat(event.angenommenAm()).isEqualTo(historie.get(historie.size() - 1).geaendertAm());
    }

    @Test
    @DisplayName("Ein ungültiges zweites Annehmen erzeugt kein weiteres Event")
    void sollteBeiUngueltigemUebergangKeinEventErzeugen() {

        // Arrange
        Beschwerde beschwerde = neueBeschwerde();
        beschwerde.annehmen();
        beschwerde.clearDomainEvents();

        // Act & Assert
        assertThatThrownBy(beschwerde::annehmen)
            .isInstanceOf(UngueltigerBeschwerdeStatusException.class);
        assertThat(beschwerde.getDomainEvents()).isEmpty();
    }
}
