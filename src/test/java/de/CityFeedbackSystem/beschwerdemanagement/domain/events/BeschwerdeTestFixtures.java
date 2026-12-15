package de.CityFeedbackSystem.beschwerdemanagement.domain.events;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Fachamt;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.FachamtId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import java.util.Set;

public final class BeschwerdeTestFixtures {

    private BeschwerdeTestFixtures() {
    }

    public static Beschwerde neueBeschwerde() {
        return Beschwerde.einreichen("Straßenbeleuchtung funktioniert nicht", Kategorie.INFRASTRUKTUR);
    }

    public static Fachamt zustaendigesFachamt() {
        return new Fachamt(FachamtId.neu(), "Tiefbauamt", Set.of(Kategorie.INFRASTRUKTUR));
    }
}
