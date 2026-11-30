import { useState } from "react";

function BeschwerdeCard() {
    const [submitted, setSubmitted] = useState(false);

    function handleSubmit(event) {
        event.preventDefault();
        setSubmitted(true);
        event.currentTarget.reset();
    }

    return (
        <section className="complaint-card" aria-labelledby="complaint-form-title">
            <h2 id="complaint-form-title">Neue Beschwerde</h2>
            <p className="complaint-card-intro">
                Beschreibe dein Anliegen und ordne es einer Kategorie zu. Beide Felder sind erforderlich.
            </p>

            {submitted && (
                <p className="complaint-success" role="status">
                    Danke! Deine Beschwerde wurde erfasst.
                </p>
            )}

            <form onSubmit={handleSubmit} onChange={() => setSubmitted(false)}>
                <div className="complaint-form-field">
                    <label htmlFor="complaint-category">Kategorie *</label>
                    <select id="complaint-category" name="category" defaultValue="" required>
                        <option value="" disabled>Bitte auswählen</option>
                        <option value="INFRASTRUKTUR">Infrastruktur</option>
                        <option value="GESUNDHEIT">Gesundheit</option>
                        
                    </select>
                </div>

                <div className="complaint-form-field">
                    <label htmlFor="complaint-description">Beschreibung *</label>
                    <textarea
                        id="complaint-description"
                        name="description"
                        rows="5"
                        placeholder="Beschreibe dein Anliegen möglichst genau …"
                        maxLength={2000}
                        required
                    />
                </div>

                <button className="complaint-submit-button" type="submit">
                    Beschwerde abschicken
                </button>
            </form>
        </section>
    );
}

export default BeschwerdeCard;