package de.CityFeedbackSystem.beschwerdemanagement.domain.model;

import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.ABGELEHNT;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.ANGENOMMEN;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.EINGEREICHT;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.ERLEDIGT;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.IN_BEARBEITUNG;
import static de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus.WEITERGELEITET;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

import de.CityFeedbackSystem.beschwerdemanagement.domain.events.BeschwerdeAngenommen;
import de.CityFeedbackSystem.beschwerdemanagement.domain.events.BeschwerdeEingereicht;
import de.CityFeedbackSystem.beschwerdemanagement.domain.events.DomainEvent;
import de.CityFeedbackSystem.beschwerdemanagement.domain.exception.UngueltigerBeschwerdeStatusException;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BenutzerId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;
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

    // Regel aus Übung 4: mindestens ein Zeichen, das kein Leerzeichen ist (?=.*\S),
    // und insgesamt mindestens 10 Zeichen .{10,}
    // DOTALL, damit der Punkt auch Zeilenumbrüche erfasst und mehrzeilige Beschreibungen erlaubt sind
    private static final Pattern BESCHREIBUNG_REGEL = Pattern.compile("^(?=.*\\S).{10,}$", Pattern.DOTALL);

    // Maximale Länge einer Beschreibung, die Datenbankspalte hat dieselbe Länge
    public static final int MAX_BESCHREIBUNG_LAENGE = 2000;

    private final BeschwerdeId id;
    private final BenutzerId eingereichtVon;
    private final LocalDateTime eingereichtAm;
    private final String beschreibung;
    private final Kategorie kategorie;
    private BeschwerdeStatus status;
    private final List<StatusHistorie> statusHistorie;
    // Nur die ID, weil Fachamt eine eigene Entität ist und nicht Teil dieses Aggregats
    private FachamtId zustaendigesFachamt;
    // Events, die seit dem letzten Speichern entstanden sind, der Service veröffentlicht sie
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private Beschwerde(BenutzerId eingereichtVon, String beschreibung, Kategorie kategorie) {
        this.id = BeschwerdeId.neu();
        this.eingereichtVon = eingereichtVon;
        this.eingereichtAm = LocalDateTime.now();
        this.beschreibung = beschreibung;
        this.kategorie = kategorie;
        this.statusHistorie = new ArrayList<>();
        this.status = EINGEREICHT;
        this.statusHistorie.add(new StatusHistorie(EINGEREICHT, eingereichtAm));
    }

    // Konstruktor für eine schon gespeicherte Beschwerde, alle Werte kommen aus der Datenbank
    private Beschwerde(BeschwerdeId id, BenutzerId eingereichtVon, LocalDateTime eingereichtAm,
                       String beschreibung, Kategorie kategorie, BeschwerdeStatus status,
                       List<StatusHistorie> statusHistorie, FachamtId zustaendigesFachamt) {
        this.id = id;
        this.eingereichtVon = eingereichtVon;
        this.eingereichtAm = eingereichtAm;
        this.beschreibung = beschreibung;
        this.kategorie = kategorie;
        this.status = status;
        // Übernimmt die Historie als eigene Kopie
        this.statusHistorie = new ArrayList<>(statusHistorie);
        this.zustaendigesFachamt = zustaendigesFachamt;
    }

    public static Beschwerde einreichen(BenutzerId eingereichtVon, String beschreibung, Kategorie kategorie) {
        Objects.requireNonNull(eingereichtVon, "Eine Beschwerde braucht eine einreichende Person");
        Objects.requireNonNull(beschreibung, "Eine Beschwerde braucht eine Beschreibung");
        Objects.requireNonNull(kategorie, "Eine Beschwerde braucht eine Kategorie");
        if (!BESCHREIBUNG_REGEL.matcher(beschreibung).matches()) {
            throw new IllegalArgumentException(
                "Die Beschreibung muss mindestens 10 Zeichen lang sein und darf nicht nur aus Leerzeichen bestehen");
        }
        if (beschreibung.length() > MAX_BESCHREIBUNG_LAENGE) {
            throw new IllegalArgumentException(
                "Die Beschreibung darf höchstens " + MAX_BESCHREIBUNG_LAENGE + " Zeichen lang sein");
        }
        Beschwerde beschwerde = new Beschwerde(eingereichtVon, beschreibung, kategorie);
        beschwerde.domainEvents.add(new BeschwerdeEingereicht(
            beschwerde.id, beschwerde.eingereichtVon, beschwerde.kategorie, beschwerde.eingereichtAm));
        return beschwerde;
    }

    // Baut eine gespeicherte Beschwerde aus den Werten der Datenbank wieder auf,
    // übernimmt die Werte ungeprüft und erzeugt kein Event
    public static Beschwerde wiederherstellen(BeschwerdeId id, BenutzerId eingereichtVon,
                                              LocalDateTime eingereichtAm, String beschreibung,
                                              Kategorie kategorie, BeschwerdeStatus status,
                                              List<StatusHistorie> statusHistorie,
                                              FachamtId zustaendigesFachamt) {
        return new Beschwerde(id, eingereichtVon, eingereichtAm, beschreibung, kategorie, status,
            statusHistorie, zustaendigesFachamt);
    }

    public void annehmen() {
        wechsleStatus(ANGENOMMEN);
        // Zeitpunkt aus dem neuen Historieneintrag, damit Event und Historie übereinstimmen
        LocalDateTime angenommenAm = statusHistorie.get(statusHistorie.size() - 1).geaendertAm();
        domainEvents.add(new BeschwerdeAngenommen(id, angenommenAm));
    }

    public void ablehnen() {
        wechsleStatus(ABGELEHNT);
    }

    public void weiterleiten(Fachamt fachamt) {
        Objects.requireNonNull(fachamt, "Zum Weiterleiten wird ein Fachamt gebraucht");
        // Prüft zuerst den Status und danach die Zuständigkeit des Fachamts
        // wechsleStatus prüft den Übergang anschließend ein zweites Mal
        pruefeUebergang(WEITERGELEITET);
        if (!fachamt.istZustaendigFuer(kategorie)) {
            throw new IllegalArgumentException(
                "Fachamt " + fachamt.getName() + " ist nicht zuständig für Kategorie " + kategorie);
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

    public BeschwerdeId getId() {
        return id;
    }

    public BenutzerId getEingereichtVon() {
        return eingereichtVon;
    }

    public LocalDateTime getEingereichtAm() {
        return eingereichtAm;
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

    public List<DomainEvent> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }

    // Wird nach dem Veröffentlichen aufgerufen, damit kein Event doppelt verschickt wird
    public void clearDomainEvents() {
        domainEvents.clear();
    }

    private void wechsleStatus(BeschwerdeStatus neu) {
        pruefeUebergang(neu);
        status = neu;
        statusHistorie.add(new StatusHistorie(neu, LocalDateTime.now()));
    }

    private void pruefeUebergang(BeschwerdeStatus neu) {
        if (!REGELN.istErlaubt(status, neu)) {
            throw new UngueltigerBeschwerdeStatusException(
                "Übergang nach " + neu + " ist aus Status " + status + " nicht erlaubt");
        }
    }
}
