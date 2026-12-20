package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

// Datenbank-Sicht auf eine Beschwerde, enthält keine Fachlogik
// Die fachliche Klasse Beschwerde bleibt dadurch frei von JPA
@Entity
@Table(name = "beschwerde")
public class BeschwerdeJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID eingereichtVon;

    @Column(nullable = false)
    private LocalDateTime eingereichtAm;

    @Column(nullable = false, length = Beschwerde.MAX_BESCHREIBUNG_LAENGE)
    private String beschreibung;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Kategorie kategorie;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BeschwerdeStatus status;

    // Leer, solange die Beschwerde noch nicht weitergeleitet wurde
    private UUID zustaendigesFachamt;

    // Eigene Tabelle, OrderColumn sorgt dafür, dass die Reihenfolge erhalten bleibt
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "beschwerde_status_historie", joinColumns = @JoinColumn(name = "beschwerde_id"))
    @OrderColumn(name = "position")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private List<BeschwerdeStatus> statusHistorie = new ArrayList<>();

    // JPA braucht einen leeren Konstruktor
    protected BeschwerdeJpaEntity() {
    }

    public BeschwerdeJpaEntity(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public UUID getEingereichtVon() {
        return eingereichtVon;
    }

    public void setEingereichtVon(UUID eingereichtVon) {
        this.eingereichtVon = eingereichtVon;
    }

    public LocalDateTime getEingereichtAm() {
        return eingereichtAm;
    }

    public void setEingereichtAm(LocalDateTime eingereichtAm) {
        this.eingereichtAm = eingereichtAm;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public Kategorie getKategorie() {
        return kategorie;
    }

    public void setKategorie(Kategorie kategorie) {
        this.kategorie = kategorie;
    }

    public BeschwerdeStatus getStatus() {
        return status;
    }

    public void setStatus(BeschwerdeStatus status) {
        this.status = status;
    }

    public UUID getZustaendigesFachamt() {
        return zustaendigesFachamt;
    }

    public void setZustaendigesFachamt(UUID zustaendigesFachamt) {
        this.zustaendigesFachamt = zustaendigesFachamt;
    }

    public List<BeschwerdeStatus> getStatusHistorie() {
        return statusHistorie;
    }

    public void setStatusHistorie(List<BeschwerdeStatus> statusHistorie) {
        this.statusHistorie = statusHistorie;
    }
}
