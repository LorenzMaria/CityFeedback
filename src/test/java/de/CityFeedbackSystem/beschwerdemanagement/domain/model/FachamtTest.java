package de.CityFeedbackSystem.beschwerdemanagement.domain.model;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Fachamt;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.FachamtId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Unit-Test: Fachamt ist eine Entität, Gleichheit hängt nur an der ID
class FachamtTest {

    @Test
    @DisplayName("Ein Fachamt ist für die Kategorien zuständig, die ihm zugeordnet sind")
    void sollteZustaendigkeitPruefen() {
        Fachamt fachamt = new Fachamt(FachamtId.neu(), "Tiefbauamt", Set.of(Kategorie.INFRASTRUKTUR));

        assertThat(fachamt.istZustaendigFuer(Kategorie.INFRASTRUKTUR)).isTrue();
        assertThat(fachamt.istZustaendigFuer(Kategorie.GESUNDHEIT)).isFalse();
    }

    @Test
    @DisplayName("Ein Fachamt kann für mehrere Kategorien zuständig sein")
    void sollteMehrereZustaendigkeitenErlauben() {
        Fachamt fachamt = new Fachamt(
            FachamtId.neu(),
            "Bürgeramt",
            Set.of(Kategorie.INFRASTRUKTUR, Kategorie.GESUNDHEIT)
        );

        assertThat(fachamt.istZustaendigFuer(Kategorie.INFRASTRUKTUR)).isTrue();
        assertThat(fachamt.istZustaendigFuer(Kategorie.GESUNDHEIT)).isTrue();
    }

    @Test
    @DisplayName("Zwei Fachämter mit gleicher ID sind gleich, auch wenn sich die Attribute unterscheiden")
    void sollteGleichheitNurUeberIdBestimmen() {
        FachamtId id = FachamtId.neu();
        Fachamt vorher = new Fachamt(id, "Tiefbauamt", Set.of(Kategorie.INFRASTRUKTUR));
        Fachamt nachher = new Fachamt(id, "Amt für Straßen", Set.of(Kategorie.GESUNDHEIT));

        assertThat(vorher).isEqualTo(nachher);
        assertThat(vorher).hasSameHashCodeAs(nachher);
    }

    @Test
    @DisplayName("Zwei Fachämter mit gleichen Attributen, aber unterschiedlicher ID sind verschieden")
    void sollteFachaemterMitUnterschiedlicherIdUnterscheiden() {
        Fachamt erstes = new Fachamt(FachamtId.neu(), "Tiefbauamt", Set.of(Kategorie.INFRASTRUKTUR));
        Fachamt zweites = new Fachamt(FachamtId.neu(), "Tiefbauamt", Set.of(Kategorie.INFRASTRUKTUR));

        assertThat(erstes).isNotEqualTo(zweites);
    }

    @Test
    @DisplayName("Änderungen an der übergebenen Menge wirken sich nicht auf das Fachamt aus")
    void sollteZustaendigkeitenDefensivKopieren() {
        Set<Kategorie> kategorien = EnumSet.of(Kategorie.INFRASTRUKTUR);
        Fachamt fachamt = new Fachamt(FachamtId.neu(), "Tiefbauamt", kategorien);

        kategorien.add(Kategorie.GESUNDHEIT);

        assertThat(fachamt.istZustaendigFuer(Kategorie.GESUNDHEIT)).isFalse();
        assertThatThrownBy(() -> fachamt.getZustaendigFuer().add(Kategorie.GESUNDHEIT))
            .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("Ein Fachamt braucht eine ID")
    void sollteOhneIdNichtErzeugtWerden() {
        assertThatThrownBy(() -> new Fachamt(null, "Tiefbauamt", Set.of(Kategorie.INFRASTRUKTUR)))
            .isInstanceOf(NullPointerException.class);
    }
}
