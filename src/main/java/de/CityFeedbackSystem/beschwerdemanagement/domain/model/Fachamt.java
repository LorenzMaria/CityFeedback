package de.CityFeedbackSystem.beschwerdemanagement.domain.model;

import java.util.Objects;
import java.util.Set;

import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.FachamtId;
import de.CityFeedbackSystem.beschwerdemanagement.domain.valueObjects.Kategorie;

// Entität: ein Fachamt wird über seine ID identifiziert, nicht über seine Attribute
public final class Fachamt {

    private final FachamtId id;
    private final String name;
    private final Set<Kategorie> zustaendigFuer;

    public Fachamt(FachamtId id, String name, Set<Kategorie> zustaendigFuer) {
        this.id = Objects.requireNonNull(id, "id darf nicht null sein");
        this.name = Objects.requireNonNull(name, "name darf nicht null sein");
        // Defensive Kopie, damit die Zuständigkeiten nicht von außen verändert werden können
        this.zustaendigFuer = Set.copyOf(zustaendigFuer);
    }

    public boolean istZustaendigFuer(Kategorie kategorie) {
        return zustaendigFuer.contains(kategorie);
    }

    public FachamtId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<Kategorie> getZustaendigFuer() {
        return zustaendigFuer;
    }

    // Gleichheit nur über die ID, zwei Fachämter mit gleichem Namen sind nicht automatisch dasselbe
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Fachamt other)) {
            return false;
        }
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Fachamt[id=" + id + ", name=" + name + ", zustaendigFuer=" + zustaendigFuer + "]";
    }
}
