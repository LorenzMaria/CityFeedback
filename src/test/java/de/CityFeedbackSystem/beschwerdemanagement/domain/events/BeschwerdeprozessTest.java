package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Fachamt;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.FachamtId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.StatusHistorie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.events.BeschwerdeTestFixtures.testBenutzer;
import static org.assertj.core.api.Assertions.assertThat;

public class BeschwerdeprozessTest {
    @Test
@DisplayName("Eine Beschwerde durchläuft den vollständigen Lebenszyklus")
void vollstaendigenBeschwerdeprozessDurchlaufen() {

    // Arrange
    Beschwerde beschwerde = Beschwerde.einreichen(
        testBenutzer(),
        "Straßenbeleuchtung funktioniert nicht",
        Kategorie.INFRASTRUKTUR
    );

    Fachamt fachamt = new Fachamt(
        FachamtId.neu(),
        "Tiefbauamt",
        Set.of(Kategorie.INFRASTRUKTUR)
    );

    // Act
    beschwerde.annehmen();
    beschwerde.weiterleiten(fachamt);
    beschwerde.bearbeitungBeginnen();
    beschwerde.abschliessen();

    // Assert
    assertThat(beschwerde.getStatus())
        .isEqualTo(BeschwerdeStatus.ERLEDIGT);

    assertThat(beschwerde.getStatusHistorie())
        .extracting(StatusHistorie::status)
        .containsExactly(
            BeschwerdeStatus.EINGEREICHT,
            BeschwerdeStatus.ANGENOMMEN,
            BeschwerdeStatus.WEITERGELEITET,
            BeschwerdeStatus.IN_BEARBEITUNG,
            BeschwerdeStatus.ERLEDIGT
        );
}
}
