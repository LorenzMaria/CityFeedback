package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Fachamt;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BenutzerId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.FachamtId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import java.util.Set;
import java.util.UUID;

public final class BeschwerdeTestFixtures {

    // Feste ID, damit Tests den Wert gezielt vergleichen können
    private static final BenutzerId TEST_BENUTZER =
        new BenutzerId(UUID.fromString("11111111-1111-1111-1111-111111111111"));

    private BeschwerdeTestFixtures() {
    }

    public static BenutzerId testBenutzer() {
        return TEST_BENUTZER;
    }

    public static Beschwerde neueBeschwerde() {
        return Beschwerde.einreichen(TEST_BENUTZER, "Straßenbeleuchtung funktioniert nicht", Kategorie.INFRASTRUKTUR);
    }

    public static Fachamt zustaendigesFachamt() {
        return new Fachamt(FachamtId.neu(), "Tiefbauamt", Set.of(Kategorie.INFRASTRUKTUR));
    }
}
