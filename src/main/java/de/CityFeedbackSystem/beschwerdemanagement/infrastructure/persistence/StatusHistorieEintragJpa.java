package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.persistence;

import java.time.LocalDateTime;

import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

// Datenbank-Sicht auf einen Eintrag der Statushistorie, eine Zeile in beschwerde_status_historie
@Embeddable
public class StatusHistorieEintragJpa {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BeschwerdeStatus status;

    @Column(nullable = false)
    private LocalDateTime geaendertAm;

    // JPA braucht einen leeren Konstruktor
    protected StatusHistorieEintragJpa() {
    }

    public StatusHistorieEintragJpa(BeschwerdeStatus status, LocalDateTime geaendertAm) {
        this.status = status;
        this.geaendertAm = geaendertAm;
    }

    public BeschwerdeStatus getStatus() {
        return status;
    }

    public LocalDateTime getGeaendertAm() {
        return geaendertAm;
    }
}
