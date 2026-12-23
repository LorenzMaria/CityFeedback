
import { useState } from "react";

function VorschlagCard() {
    const [title, setTitle] = useState("");
    const [category, setCategory] = useState("");
    const [location, setLocation] = useState("");
    const [description, setDescription] = useState("");
    const [error, setError] = useState("");
    const [notice, setNotice] = useState("");

    function handleSubmit(event) {
        event.preventDefault();

        setError("");
        setNotice("");

        if (title.trim().length < 3) {
            setError("Bitte gib einen Titel mit mindestens 3 Zeichen ein.");
            return;
        }

        if (description.trim().length < 10) {
            setError("Bitte beschreibe deine Idee mit mindestens 10 Zeichen.");
            return;
        }

        setNotice(
            "Deine Eingaben sind vollständig. Die Übermittlung an das Backend ist derzeit noch nicht verfügbar. Dein Vorschlag wurde noch nicht gespeichert."
        );
    }

    return (
        <section
            className="complaint-card suggestion-card"
            aria-labelledby="suggestion-form-title"
        >
            <h2 id="suggestion-form-title">Neuen Vorschlag einreichen</h2>

            <p className="complaint-card-intro">
                Deine Ideen helfen dabei, unsere Stadt gemeinsam weiterzuentwickeln.
            </p>

            {error && (
                <p className="complaint-error" role="alert">
                    {error}
                </p>
            )}

            {notice && (
                <p className="complaint-success" role="status">
                    {notice}
                </p>
            )}

            <form onSubmit={handleSubmit}>
                <div className="complaint-form-field">
                    <label htmlFor="suggestion-title">Titel *</label>
                    <input
                        id="suggestion-title"
                        name="title"
                        type="text"
                        placeholder="Fasse deine Idee kurz zusammen"
                        maxLength={120}
                        minLength={3}
                        required
                        value={title}
                        onChange={(event) => {
                            setTitle(event.target.value);
                            setError("");
                            setNotice("");
                        }}
                    />
                    <small>{title.length} / 120 Zeichen</small>
                </div>

                <div className="complaint-form-field">
                    <label htmlFor="suggestion-category">Themenbereich *</label>
                    <select
                        id="suggestion-category"
                        name="category"
                        value={category}
                        required
                        onChange={(event) => {
                            setCategory(event.target.value);
                            setError("");
                            setNotice("");
                        }}
                    >
                        <option value="" disabled>Bitte auswählen</option>
                        <option value="mobilitaet">Mobilität und Verkehr</option>
                        <option value="umwelt">Umwelt und Grünflächen</option>
                        <option value="freizeit">Freizeit und Kultur</option>
                        <option value="digitales">Digitales und Verwaltung</option>
                        <option value="sonstiges">Sonstiges</option>
                    </select>
                </div>

                <div className="complaint-form-field">
                    <label htmlFor="suggestion-location">Betroffener Ort</label>
                    <input
                        id="suggestion-location"
                        name="location"
                        type="text"
                        placeholder="Stadtteil, Straße oder Platz (optional)"
                        maxLength={160}
                        value={location}
                        onChange={(event) => {
                            setLocation(event.target.value);
                            setNotice("");
                        }}
                    />
                    <small>{location.length} / 160 Zeichen</small>
                </div>

                <div className="complaint-form-field">
                    <label htmlFor="suggestion-description">Beschreibung *</label>
                    <textarea
                        id="suggestion-description"
                        name="description"
                        rows="5"
                        placeholder="Wie könnte deine Idee umgesetzt werden?"
                        maxLength={2000}
                        minLength={10}
                        required
                        value={description}
                        onChange={(event) => {
                            setDescription(event.target.value);
                            setError("");
                            setNotice("");
                        }}
                    />
                    <small>{description.length} / 2000 Zeichen</small>
                </div>

                <button className="complaint-submit-button" type="submit">
                    Vorschlag überprüfen
                </button>
            </form>
        </section>
    );
}

export default VorschlagCard;
