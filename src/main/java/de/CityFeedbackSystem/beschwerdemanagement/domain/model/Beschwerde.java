package de.CityFeedbackSystem.beschwerdemanagement.domain.model;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.ABGELEHNT;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.ANGENOMMEN;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.EINGEREICHT;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.ERLEDIGT;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.IN_BEARBEITUNG;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.WEITERGELEITET;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import de.CityFeedbackSystem.beschwerdemanagement.domain.exception.UngueltigerBeschwerdeStatusException;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.FachamtId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.StatusHistorie;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Uebergangsregeln;

public class Beschwerde {

    private static final Uebergangsregeln<BeschwerdeStatus> REGELN =
        Uebergangsregeln.fuer(BeschwerdeStatus.class)
            .erlaube(EINGEREICHT, ANGENOMMEN, ABGELEHNT)
            .erlaube(ANGENOMMEN, WEITERGELEITET)
            .erlaube(WEITERGELEITET, IN_BEARBEITUNG)
            .erlaube(IN_BEARBEITUNG, ERLEDIGT);

    private final String beschreibung;
    private final Kategorie kategorie;
    private BeschwerdeStatus status;
    private final List<StatusHistorie> statusHistorie;
    // Nur die ID, weil Fachamt eine eigene Entität ist und nicht Teil dieses Aggregats
    private FachamtId zustaendigesFachamt;

    private Beschwerde(String beschreibung, Kategorie kategorie) {
        this.beschreibung = beschreibung;
        this.kategorie = kategorie;
        this.statusHistorie = new ArrayList<>();
        this.status = EINGEREICHT;
        this.statusHistorie.add(new StatusHistorie(EINGEREICHT));
    }

    public static Beschwerde einreichen(String beschreibung, Kategorie kategorie) {
        return new Beschwerde(beschreibung, kategorie);
    }

    public void annehmen() {
        wechsleStatus(ANGENOMMEN);
    }

    public void ablehnen() {
        wechsleStatus(ABGELEHNT);
    }

    public void weiterleiten(Fachamt fachamt) {
        pruefeUebergang(WEITERGELEITET);
        if (!fachamt.istZustaendigFuer(kategorie)) {
            throw new IllegalArgumentException(
                "Fachamt " + fachamt.getName() + " ist nicht zustaendig fuer Kategorie " + kategorie);
        }
        wechsleStatus(WEITERGELEITET);
        zustaendigesFachamt = fachamt.getId();
    }

    public void bearbeitungBeginnen() {
        wechsleStatus(IN_BEARBEITUNG);
    }

    public void abschliessen() {
        wechsleStatus(ERLEDIGT);
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public Kategorie getKategorie() {
        return kategorie;
    }

    public BeschwerdeStatus getStatus() {
        return status;
    }

    // Leer, solange die Beschwerde noch nicht weitergeleitet wurde
    public Optional<FachamtId> getZustaendigesFachamt() {
        return Optional.ofNullable(zustaendigesFachamt);
    }

    public List<StatusHistorie> getStatusHistorie() {
        return Collections.unmodifiableList(statusHistorie);
    }

    private void wechsleStatus(BeschwerdeStatus neu) {
        pruefeUebergang(neu);
        status = neu;
        statusHistorie.add(new StatusHistorie(neu));
    }

    private void pruefeUebergang(BeschwerdeStatus neu) {
        if (!REGELN.istErlaubt(status, neu)) {
            throw new UngueltigerBeschwerdeStatusException(
                "Uebergang nach " + neu + " ist aus Status " + status + " nicht erlaubt");
        }
    }
}
