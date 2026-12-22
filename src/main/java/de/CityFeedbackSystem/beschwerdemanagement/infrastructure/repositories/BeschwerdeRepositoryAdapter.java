package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import de.CityFeedbackSystem.beschwerdemanagement.domain.model.Beschwerde;
import de.CityFeedbackSystem.beschwerdemanagement.domain.repositories.BeschwerdeRepository;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BenutzerId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.BeschwerdeId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.FachamtId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.StatusHistorie;
import de.CityFeedbackSystem.beschwerdemanagement.infrastructure.persistence.BeschwerdeJpaEntity;
import de.CityFeedbackSystem.beschwerdemanagement.infrastructure.persistence.BeschwerdeJpaRepository;
import de.CityFeedbackSystem.beschwerdemanagement.infrastructure.persistence.StatusHistorieEintragJpa;

// Adapter: setzt den Port BeschwerdeRepository mit Spring Data JPA um
// und übersetzt zwischen der fachlichen Beschwerde und der Datenbank-Sicht
@Repository
public class BeschwerdeRepositoryAdapter implements BeschwerdeRepository {

    private final BeschwerdeJpaRepository jpaRepository;

    public BeschwerdeRepositoryAdapter(BeschwerdeJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void speichern(Beschwerde beschwerde) {
        jpaRepository.save(zuEntity(beschwerde));
    }

    @Override
    public Optional<Beschwerde> findeNachId(BeschwerdeId id) {
        Optional<BeschwerdeJpaEntity> gefunden = jpaRepository.findById(id.wert());
        if (gefunden.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(zuDomain(gefunden.get()));
    }

    private BeschwerdeJpaEntity zuEntity(Beschwerde beschwerde) {
        BeschwerdeJpaEntity entity = new BeschwerdeJpaEntity(beschwerde.getId().wert());
        entity.setEingereichtVon(beschwerde.getEingereichtVon().wert());
        entity.setEingereichtAm(beschwerde.getEingereichtAm());
        entity.setBeschreibung(beschwerde.getBeschreibung());
        entity.setKategorie(beschwerde.getKategorie());
        entity.setStatus(beschwerde.getStatus());

        Optional<FachamtId> fachamt = beschwerde.getZustaendigesFachamt();
        if (fachamt.isPresent()) {
            entity.setZustaendigesFachamt(fachamt.get().wert());
        }

        List<StatusHistorieEintragJpa> historie = new ArrayList<>();
        for (StatusHistorie eintrag : beschwerde.getStatusHistorie()) {
            historie.add(new StatusHistorieEintragJpa(eintrag.status(), eintrag.geaendertAm()));
        }
        entity.setStatusHistorie(historie);
        return entity;
    }

    private Beschwerde zuDomain(BeschwerdeJpaEntity entity) {
        FachamtId fachamt = null;
        if (entity.getZustaendigesFachamt() != null) {
            fachamt = new FachamtId(entity.getZustaendigesFachamt());
        }

        List<StatusHistorie> historie = new ArrayList<>();
        for (StatusHistorieEintragJpa eintrag : entity.getStatusHistorie()) {
            historie.add(new StatusHistorie(eintrag.getStatus(), eintrag.getGeaendertAm()));
        }

        return Beschwerde.wiederherstellen(
            new BeschwerdeId(entity.getId()),
            new BenutzerId(entity.getEingereichtVon()),
            entity.getEingereichtAm(),
            entity.getBeschreibung(),
            entity.getKategorie(),
            entity.getStatus(),
            historie,
            fachamt);
    }
}
