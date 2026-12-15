package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class BeschwerdeEinreichenTest {

@Test
@DisplayName("Eine Beschwerde wird eingereicht")
void beschwerdeErstellen() {

    // Arrange
    String beschreibung = "Straßenbeleuchtung funktioniert nicht";
    Kategorie kategorie = Kategorie.INFRASTRUKTUR;

    // Regex-Validierung
    String regex = "^(?=.*\\S).{10,}$";

    // Act
    Beschwerde beschwerde = Beschwerde.einreichen(
        beschreibung,
        kategorie
    );

    // Assert
    assertThat(beschreibung).matches(regex);
    assertThat(beschwerde).isNotNull();
    assertThat(beschwerde.getStatus()).isEqualTo(BeschwerdeStatus.EINGEREICHT);
}
}
