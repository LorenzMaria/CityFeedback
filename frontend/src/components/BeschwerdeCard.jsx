
import { useState } from "react";

function BeschwerdeCard() {
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");
    const [description, setDescription] = useState("");
    const [category, setCategory] = useState("");
    const [loading, setLoading] = useState(false);

    const descriptionLength = description.trim().length;
    const tooShort = descriptionLength < 10 && descriptionLength > 0;
    const tooLong = description.length > 2000;

    async function handleSubmit(event) {
        event.preventDefault();

        setError("");
        setSuccess("");

        if (!category) {
            setError("Bitte wähle eine Kategorie aus.");
            return;
        }

        if (descriptionLength < 10) {
            setError(
                "Bitte beschreibe dein Anliegen mit mindestens 10 Zeichen."
            );
            return;
        }

        if (tooLong) {
            setError(
                "Zeichenlimit überschritten: Deine Beschreibung darf höchstens 2000 Zeichen enthalten."
            );
            return;
        }

        setLoading(true);

        try {
            const response = await fetch("/api/beschwerden", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify({
                    benutzerId: "550e8400-e29b-41d4-a716-446655440000",
                    beschreibung: description.trim(),
                    kategorie: category,
                }),
            });

            if (!response.ok) {
                throw new Error(
                    "Die Beschwerde konnte nicht gespeichert werden. Bitte versuche es erneut."
                );
            }

            const result = await response.json();

            setSuccess(
                `Deine Beschwerde wurde erfolgreich eingereicht! ID: ${result.id}`
            );

            setDescription("");
            setCategory("");
        } catch (err) {
            if (err instanceof TypeError) {
                setError(
                    "Unser Service ist gerade nicht erreichbar. Bitte versuche es später erneut."
                );
            } else {
                setError(
                    err.message ||
                    "Es ist ein Fehler aufgetreten. Bitte versuche es erneut."
                );
            }
        } finally {
            setLoading(false);
        }
    }

    return (
        <section
            className="complaint-card"
            aria-labelledby="complaint-form-title"
        >
            <h2 id="complaint-form-title">Neue Beschwerde</h2>

            <p className="complaint-card-intro">
                Beschreibe dein Anliegen und ordne es einer Kategorie zu.
                Beide Felder sind erforderlich.
            </p>

            {error && (
                <p className="complaint-error" role="alert">
                    {error}
                </p>
            )}

            {success && (
                <p className="complaint-success" role="status">
                    {success}
                </p>
            )}

            <form onSubmit={handleSubmit} noValidate>
                <div className="complaint-form-field">
                    <label htmlFor="complaint-category">
                        Kategorie *
                    </label>

                    <select
                        id="complaint-category"
                        name="category"
                        value={category}
                        onChange={(event) => {
                            setCategory(event.target.value);
                            setError("");
                        }}
                        required
                    >
                        <option value="" disabled>
                            Bitte auswählen
                        </option>
                        <option value="INFRASTRUKTUR">
                            Infrastruktur
                        </option>
                        <option value="GESUNDHEIT">
                            Gesundheit
                        </option>
                    </select>
                </div>

                <div className="complaint-form-field">
                    <label htmlFor="complaint-description">
                        Beschreibung *
                    </label>

                    <textarea
                        id="complaint-description"
                        name="description"
                        rows="5"
                        placeholder="Beschreibe dein Anliegen möglichst genau …"
                        required
                        value={description}
                        aria-invalid={tooLong || tooShort}
                        aria-describedby="description-counter description-error"
                        className={tooLong ? "input-error" : ""}
                        onChange={(event) => {
                            setDescription(event.target.value);
                            setError("");
                            setSuccess("");
                        }}
                    />

                    <small
                        id="description-counter"
                        className={tooLong ? "character-counter-error" : ""}
                    >
                        {description.length} / 2000 Zeichen
                        {tooLong && " – Zeichenlimit überschritten!"}
                    </small>

                    {tooLong && (
                        <p
                            id="description-error"
                            className="complaint-error"
                            role="alert"
                        >
                            Deine Beschreibung darf höchstens 2000 Zeichen enthalten.
                        </p>
                    )}
                </div>

                <button
                    className="complaint-submit-button"
                    type="submit"
                    disabled={loading}
                >
                    {loading
                        ? "Wird eingereicht ..."
                        : "Beschwerde abschicken"}
                </button>
            </form>
        </section>
    );
}

export default BeschwerdeCard;
