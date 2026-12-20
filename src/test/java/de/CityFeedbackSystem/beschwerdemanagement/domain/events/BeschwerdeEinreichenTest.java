package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.events.BeschwerdeTestFixtures.testBenutzer;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class BeschwerdeEinreichenTest {

    @Test
    @DisplayName("Eine Beschwerde wird eingereicht")
    void beschwerdeErstellen() {

        // Arrange
        String beschreibung = "Straßenbeleuchtung funktioniert nicht";
        Kategorie kategorie = Kategorie.INFRASTRUKTUR;

        // Act
        Beschwerde beschwerde = Beschwerde.einreichen(testBenutzer(), beschreibung, kategorie);

        // Assert
        assertThat(beschwerde.getStatus()).isEqualTo(BeschwerdeStatus.EINGEREICHT);
        assertThat(beschwerde.getBeschreibung()).isEqualTo(beschreibung);
        assertThat(beschwerde.getKategorie()).isEqualTo(kategorie);
        assertThat(beschwerde.getId()).isNotNull();
        assertThat(beschwerde.getEingereichtVon()).isEqualTo(testBenutzer());
        assertThat(beschwerde.getEingereichtAm()).isNotNull();
    }

    @Test
    @DisplayName("Zwei eingereichte Beschwerden bekommen unterschiedliche IDs")
    void sollteJederBeschwerdeEigeneIdGeben() {

        // Act
        Beschwerde erste = Beschwerde.einreichen(testBenutzer(), "Straßenbeleuchtung funktioniert nicht", Kategorie.INFRASTRUKTUR);
        Beschwerde zweite = Beschwerde.einreichen(testBenutzer(), "Straßenbeleuchtung funktioniert nicht", Kategorie.INFRASTRUKTUR);

        // Assert
        assertThat(erste.getId()).isNotEqualTo(zweite.getId());
    }

    // Negativtests: die Regex-Regel aus Übung 4 wird jetzt in der Domäne geprüft

    @Test
    @DisplayName("Eine leere Beschreibung wird abgelehnt")
    void sollteLeereBeschreibungAblehnen() {
        assertThatThrownBy(() -> Beschwerde.einreichen(testBenutzer(), "", Kategorie.INFRASTRUKTUR))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Eine Beschreibung nur aus Leerzeichen wird abgelehnt")
    void sollteBeschreibungNurAusLeerzeichenAblehnen() {
        assertThatThrownBy(() -> Beschwerde.einreichen(testBenutzer(), "            ", Kategorie.INFRASTRUKTUR))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Eine Beschreibung mit weniger als 10 Zeichen wird abgelehnt")
    void sollteZuKurzeBeschreibungAblehnen() {
        assertThatThrownBy(() -> Beschwerde.einreichen(testBenutzer(), "Laterne", Kategorie.INFRASTRUKTUR))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Eine Beschreibung mit genau 10 Zeichen wird angenommen")
    void sollteBeschreibungMitGenauZehnZeichenAnnehmen() {
        Beschwerde beschwerde = Beschwerde.einreichen(testBenutzer(), "Laterne ab", Kategorie.INFRASTRUKTUR);

        assertThat(beschwerde.getStatus()).isEqualTo(BeschwerdeStatus.EINGEREICHT);
    }

    @Test
    @DisplayName("Eine Beschwerde ohne Beschreibung wird abgelehnt")
    void sollteFehlendeBeschreibungAblehnen() {
        assertThatThrownBy(() -> Beschwerde.einreichen(testBenutzer(), null, Kategorie.INFRASTRUKTUR))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Eine Beschwerde ohne Kategorie wird abgelehnt")
    void sollteFehlendeKategorieAblehnen() {
        assertThatThrownBy(() -> Beschwerde.einreichen(testBenutzer(), "Straßenbeleuchtung funktioniert nicht", null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Eine Beschwerde ohne einreichende Person wird abgelehnt")
    void sollteFehlendeEinreichendePersonAblehnen() {
        assertThatThrownBy(() -> Beschwerde.einreichen(null, "Straßenbeleuchtung funktioniert nicht", Kategorie.INFRASTRUKTUR))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
