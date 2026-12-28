# Übung 5: Architekturoptimierung

# Aufgabe 1: Metriken
## Analyse ohne PlugIn
Zunächst haben wir ohne die Verwendung zusätzlicher PlugIns eigenständig eine Analyse des Projekts durchgeführt und die Anzahl der Packages, Klassen, Methoden/Konstruktoren und Parameter untersucht. [Siehe main](Tabellen/Tabellen.md#main). [Siehe  test](Tabellen/Tabellen.md#test).

Bei der Untersuchung der Methodenanzahl und Parameteranzahl konnten keine auffälligen Methoden festgestellt werden. Die Methoden besitzen überwiegend wenige Parameter und sind übersichtlich aufgebaut. Bei der Betrachtung der Code-Struktur konnten keine besonders komplexen oder stark verschachtelten Methoden identifiziert werden.

## Auswertung durch PlugIn
Für die Untersuchung der Codequalität wurde das IntelliJ-PlugIn "MetricsReloaded" verwendet. Es wurde das Profil "Complexity" eingesetzt. Ergänzend wurde für die Analyse SonarQube angewendet.

### [Methoden-Metrik ](Tabellen/Tabellen.md#methoden-metrik)

Die Tabelle zeigt die Komplexität der einzelnen Methoden. Insgesamt weist CityFeedback eine sehr geringe zyklomatische Komplexität (v(G)) auf. Die Werte liegen bei den Methoden zum Großteil bei „1“. Drei Methoden weisen den Wert „2“ auf.
Die CogC ist nicht höher als „1“, was auf eine sehr gute Verständlichkeit der Methoden hinweist. Bis auf zwei Methoden zeigt der ev(G) den Wert „1“. Die Methoden besitzen eine gut strukturierte Kontrollstruktur. Die Designkomplexität ist ebenfalls gering und zeigt eine gute Programmstruktur.

Es fallen drei Methoden besonders auf:

In Klasse "Beschwerde": `pruefeUebergang()` mit einem ev(G) und v(G) von „2“.

In Klasse "Beschwerde": `weiterleiten()` weist bis auf CogC den Wert „2“ auf.

In Klasse "Uebergangsregeln": `istErlaubt()` mit einem iv(G) und v(G) von „2“.

Diese Methoden sind nicht problematisch. Nach genauer Betrachtung der Methoden, wird erkennbar, dass die zwei Methoden in der Klasse „Beschwerde“ eine if-Abfrage beinhalten. Die erhöhte Komplexität bei der Methode „istErlaubt()“ entsteht durch die Verwendung des UND-Operators. Dadurch ergeben sich zwei mögliche Ausführungspfade. Eine Optimierung der drei Methoden ist nicht notwendig, da die Implementierung bereits kompakt und gut verständlich ist.

Die durchschnittlichen Werte sind insgesamt sehr niedrig und deuten auf übersichtliche Methoden mit wenigen Verzweigungen und einer geringen strukturellen Komplexität hin.
Die zwei Record-Klassen „Fachamt“ und „StatusHistorie“ wurden bei der Metriktabelle nicht erfasst, wodurch die jeweiligen automatisch generierten Konstruktoren nicht berücksichtigt werden. 

### [Klassen-Metrik](Tabellen/Tabellen.md#klassen-metrik)

Die Tabelle zeigt die Komplexität der einzelnen Klassen.

Alle Klassen weisen eine geringe durchschnittliche Methodenkomplexität. Bis auf die Klasse „Beschwerde“ liegt die maximale Methodenkomplexität bei dem Wert „1“. Die WMC-Werte der einzelnen Klassen sind ebenfalls sehr gering. Auffällig ist die Klasse „Beschwerde“, die mit dem WMC-Wert von „15“ deutlich über den anderen Klassen liegt.
Diese Klasse enthält die meisten Methoden und kann genauer untersucht werden.
Allerdings liegt die durchschnittliche Methodenkomplexität bei bei etwa 1,15. Die maximale Komplexität beträgt ebenfalls nur „2“. Diese Werte zeigen, dass die Klasse „Beschwerde“ zwar mehrere Methoden enthält, diese jedoch überwiegend einfach aufgebaut sind.

Weitere auffällige Klassen, die nur laut dem WMC-Wert genauer betrachtet werden können:

BeschwerdeWeiterleitenTest: WMC:4

Uebergangsregeln: WMC:4

BeschwerdeTestFixtures: WMC:3

StatusAenderungTest: WMC:2

BeschwerdeAbschliessenTest: WMC:2

Die enum-Klassen „BeschwerdeStatus“ und „Kategorie“ sowie die beiden record-Klassen „Fachamt“ und „StatusHistorie“ wurden in dieser Tabelle nicht berücksichtigt und zeigen den Wert „0“.

### [Packages-Metrik](Tabellen/Tabellen.md#packages-metrik)

Diese Tabelle zeigt die durchschnittliche und gesamte zyklomatische Komplexität der einzelnen Packages. 

Das Package „valueObjects“ existiert sowohl in „main“ als auch in „test“ und wurde zusammengefasst. Ebenso das Package „de.cityfeedback“ wurde hier zusammengefasst.
Das Package „beschwerdemanagement.domain“ wird hier nicht berücksichtigt, da sie selber keine Java-Klasse beinhaltet, sondern lediglich die verschiedenen Unterpackages.
Die durchschnittliche zyklomatische Komplexität ist in jedem Packages sehr gering und zeigt, dass die Methoden sehr einfach gebaut sind. Die v(G)tot-Werte zeigen jedoch auffällige Packages, die genauer betrachtet werden können:

de.cityfeedback.beschwerdemangement.domain.model

de.cityfeedback.beschwerdemangement.domain.event

de.cityfeedback.beschwerdemangement.domain.valueObject

Diese Packages weisen eine höhere zyklomatische Komplexität, welches auf mehrere unabhängige Ausführungspfade hinweisen kann. Besonders auffällig sind die Packages „model“ mit dem Wert „15“ und event“ mit dem Wert „14“. Bei dem Package „model“ ist vor allem wieder auf die Klasse „Beschwerde“ zurückzuführen, die die meisten Methoden besitzt. Das Package „event“ hat mehrere Klassen mit insgesamt viele Methoden und weist daher einen höheren Wert auf. Das Package „valueObject“ hat den höchsten v(G)avg-Wert. Da das Package „valueObjects“ zusammengefasst wurde, sollte für die Packages eine getrennte Analyse der Anwendungslogik und Testimplementierung durchgeführt werden. 

Auswertung von Package „valueObject“ in „test“:

| package  |    v(G)avg | v(G)tot |
|---|---|---|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects  | 1.0   | 2.0 |

Der Testcode weist eine geringere Gesamtkomplexität auf. Die Testmethoden sind einfach aufgebaut und enthalten wenige Verzweigungen.
Für die Anwendungslogik ergibt sich dadurch der Wert „5“ für die v(G)tot.
Insgesamt zeigt die Analyse eine gleichmäßige Verteilung der Komplexität. 

### Vergleich main und test

Hier kann der Anwendungscode (main) mit dem Testcode (test) verglichen werden. 

| module | v(G)avg | v(G)tot |
|---|---|---|
| CityFeedback.main | 1.16  | 22.0|
| CityFeedback.test | 1.0   | 17.0|
|Total      ||39.0|
|Average    | 1.08  | 19.5|

Der Anwendungscode besitzt eine etwas höhere durchschnittliche Komplexität als der Testcode und deutet auf etwas mehr Verzweigungen und verschiedene Ausführungspfade hin. Der Testcode ist etwas übersichtlicher aufgebaut als der Anwendungscode. Zudem zeigt das Ergebnis, dass der Anwendungscode den größeren Anteil an der Gesamtkomplexität des Projekts ausmacht. 

| project   | v(G)avg | v(G)tot |
|---|---|---|
| project   | 1.08  | 39.0|

Der Durchschnittswert „1,08“ zeigt, dass die meisten Methoden nur einen Ausführungspfad besitzen und nur wenige zusätzliche Verzweigungen vorhanden sind. Die Kontrollstrukturen sind überwiegend einfach gebaut und es gibt keine Anzeichen auf besonders komplexe Methoden.

Die bisherigen Ergebnisse zeigen wiederholend, dass die Klasse „Beschwerde" aufgrund ihrer vergleichsweise hohen Gesamtkomplexität genauer untersucht werden kann. 

## Auswertung von SonarQube
Die Auswertung zeigt, das das Projekt bestimmte Qualitätsanforderungen erfüllt und wurde ingesamt mit „Passed“ bewertet. 

![Gesamtübersicht von SonarQube](img/SonarQube_1.PNG)
<img src="img/SonarQube_2.PNG" alt="Analyse von SonarQube Part 1" width="300">
<img src="img/SonarQube_3.PNG" alt="Analyse von SonarQube Part 2" width="300">
<img src="img/SonarQube_4.PNG" alt="Analyse von SonarQube Part 3" width="300">

Interpretation:

Es gibt wenige Sicherheitsprobleme und die Security-Hotspots sollten zu mindestens 80% überprüft sein. Die Reliability zeigt, dass es möglichst keine Bugs gibt, die zu Fehlverhalten oder Abstürzen führen können. Die Maintainablity ist ebenfalls sehr gering. Der Wert bei Duplications liegt bei unter 3 % und spricht für ein wenig redundanten Code. Es handelt sich mit 143 Lines of Code außerdem um ein kleines Projekt unter 1000 Lines of Code. Die Testabdeckung des Codes beträgt weniger als 30 % und bedeutet, dass ein großer Teil des Codes nicht durch die automatisierten Test abgedeckt ist. Damit stellt die Testabdeckung eine Schwachstelle da, wo Verbesserungsbedarf besteht.

## LLM-Einsatz für mögliche Optimierung
Als Erstes fällt auf, dass die Klasse "Beschwerde" mehrere Aufgaben gleichzeitig übernimmt:
- Verwaltung der Beschwerdedaten. 
- Verwaltung des aktuellen Beschwerdestatus.
- Überprüfung der Zuständigkeit eines Fachamts.
- Statusänderungen.
- Prüfung der Statusübergänge.
- Speicherung der Statushistorie.

Die vorherige Methoden-Metrics zeigte zwei auffällige Methoden:
`weiterleiten()`: Enthält zwei Kontrollschritte.
`pruefeUebergang()`: Enthält eine einfache if-Abfrage.

In `weiterleiten()` wird geprüft, ob das übergebene Fachamt für die Kategorie der Beschwerde zuständig ist.

```bash
if (fachamt.kategorie() != kategorie) {
throw new IllegalArgumentException(
"Fachamt " + fachamt.name() + " ist nicht zustaendig fuer Kategorie " + kategorie);
}
```
Die Implementierung ist bereits kompakt.
Die Zuständigkeitsprüfung könnte optional in eine eigene private Methode ausgelagert werden.:

```bash
private void pruefeZustaendigkeit(Fachamt fachamt) {
    if (fachamt.kategorie() != kategorie) {
        throw new IllegalArgumentException(
            "Fachamt " + fachamt.name()
                + " ist nicht zustaendig fuer Kategorie " + kategorie);
    }
}
```
Dadurch wird die Methode `weiterleiten()` übersichtlicher:

```bash
public void weiterleiten(Fachamt fachamt) {
    pruefeUebergang(WEITERGELEITET);
    pruefeZustaendigkeit(fachamt);
    wechsleStatus(WEITERGELEITET);
}
```

Die Methode `pruefeUebergang()` verwendet die Klasse "Uebergangsregeln", um festzustellen, ob ein Statuswechsel erlaubt ist. 

```bash
private void pruefeUebergang(BeschwerdeStatus neu) {
    if (!REGELN.istErlaubt(status, neu)) {
        throw new UngueltigerBeschwerdeStatusException(
            "Uebergang nach " + neu + " ist aus Status " + status + " nicht erlaubt");
    }
}
```
Die Methode ist ebenfalls bereits gut strukturiert, daher ist eine Optimierung hier eher unnötig. 

Die Klasse "Beschwerde" weist zwar einen höheren WMC-Wert auf, allerdings besitzen die einzelnen Methoden nur eine geringe Komplexität. Die maximale zyklomatische Komplexität von "2" bestätigt, dass die Methoden nur wenige Verzweigungen enthalten. Insgesamt bestätigt die LLM-Analyse die bisherigen Ergebnisse der Metrikauswertung. 


# Aufgabe 2: Test Coverage erweitern und Code Coverage verbessern

Zur Überprüfung der Testabdeckung wurde das Tool **JaCoCo** in das Gradle-Projekt eingebunden. Damit konnten die bereits vorhandenen Tests ausgewertet und Bereiche mit fehlender Testabdeckung identifiziert werden.

Bei der Auswertung fiel auf, dass die Klasse `Uebergangsregeln` im Paket `beschwerdemanagement.domain.valueObjects` nur eine Branch Coverage von **75 %** aufwies. Deshalb wurde gezielt eine neue Testklasse namens `UebergangsregelnTest` erstellt.

Für die Methode `istErlaubt()` wurden drei zusätzliche Tests geschrieben:

1. Ein erlaubter Zustandsübergang liefert `true`.
2. Ein nicht erlaubter Zustandsübergang liefert `false`.
3. Ein unbekannter Ausgangszustand liefert `false`.

Die Testfälle wurden mithilfe von ChatGPT als LLM-Unterstützung entwickelt, um insbesondere unterschiedliche Entscheidungswege und mögliche Edge Cases der Methode abzudecken.

Anschließend wurden die Tests erneut ausgeführt und der JaCoCo-Bericht aktualisiert. Alle Tests waren erfolgreich (`BUILD SUCCESSFUL`).

**Ergebnis:** Die Branch Coverage im Paket `beschwerdemanagement.domain.valueObjects` konnte von **75 % auf 100 %** verbessert werden. Damit werden nun alle Entscheidungswege der Methode `istErlaubt()` durch Tests abgedeckt.

Durch diese gezielte Erweiterung konnte die Testabdeckung einer zentralen Logikkomponente verbessert und die Qualität der Anwendung zusätzlich abgesichert werden.

## Nachweise

- JaCoCo-Bericht vor der Erweiterung: 75 % Branch Coverage
- JaCoCo-Bericht nach der Erweiterung: 100 % Branch Coverage
- Erfolgreicher Testlauf mit Gradle (`BUILD SUCCESSFUL`)

# Aufgabe 3: Technical Debt und Regelverletzungen mit LLM analysieren

In diesem Teil ermitteln wir die technische Schuld im Code, ordnen sie nach Schweregrad ein und leiten mit einem LLM Maßnahmen zur Reduzierung ab.
Phase 1 sammelt dazu die Ergebnisse der Tools und die Empfehlungen des LLM, Phase 2 bewertet diese kritisch, damit nur sinnvolle Maßnahmen übernommen werden.

**Ziel:** Technische Schuld und Regelverletzungen erfassen, nach Schweregrad einordnen und mit LLM-Unterstützung reduzieren

**Tools:** SonarQube (siehe Teil 1), SonarQube for IDE, IntelliJ Vulnerable Dependencies, Claude Code mit Opus 5.5 (Abfrage Maven Central und LLM-Bewertung)

## Phase 1: Analyse mit Tools und LLM

### 1.1 Ausgangslage aus Teil 1

Die SonarQube-Analyse aus Teil 1 dient als Basis und wird hier nicht wiederholt.
Ergebnis: 0 Issues in Security, Reliability und Maintainability, 0 % Duplizierung, Technical Debt nahe 0, Coverage unter 30 %.
Mit den Standardregeln ("Sonar way") findet SonarQube also keine technische Schuld, daher verschärfen wir die Regeln.

### 1.2 Erweiterte Regeln in SonarQube for IDE

Zusätzlich aktiviert: S109 (Magic Numbers), S2384 (Mutable Members), S1176 (Javadoc für öffentliche API).
S1176 prüft standardmäßig nur Packages unter `**.api.**`, daher wurde `forClasses` auf `beschwerdemanagement.**` gesetzt.

![Zusätzlich aktivierte Regeln](img/u5-3-rules.png)
![Parameter von S1176](img/u5-3-rule-param.png)

### 1.3 Ergebnisse der Tools

![SonarQube for IDE Report](img/u5-3-sonarcube-analysis.png)

| Regel | Verletzung | Schweregrad | Anzahl | Ort |
|---|---|---|---|---|
| S1176 | "Document this public … by adding an explicit description" (keine Javadoc an öffentlicher API) | Mittel | 16 | `main`, 7 Dateien |
| S5778 | "Refactor the code of the lambda to have only one invocation possibly throwing a runtime exception" | Mittel | 1 | `test` |
| S1612 | "Replace this lambda with method reference" | Niedrig | 3 | `test` |
| **Gesamt** | | | **20** | **10 Dateien** |

Veraltete Abhängigkeiten: Sicherheitslücken meldet IntelliJ unter "Vulnerable Dependencies", die aktuellen Versionen hat Claude Code aus Maven Central abgefragt.

![IntelliJ Vulnerable Dependencies](img/u5-3-gradle-result.png)

| Abhängigkeit | Version | Aktuell | Befund |
|---|---|---|---|
| `assertj-core` | 3.27.3 | 3.27.7 | Sicherheitslücke CVE-2026-24400 (XXE), CVSS 7.3 (hoch) |
| Checkstyle | 10.21.0 | 14.4.0 | 4 Major-Versionen zurück |
| JUnit Jupiter | 5.12.2 | 6.1.3 | 1 Major-Version zurück |

### 1.4 Prompt an das LLM

![Prompt](img/u5-3-prompt-2.png)

### 1.5 Antwort des LLM

Vollständige Antwort: [llm-out/u5-3-antwort-2.md](llm-out/u5-3-antwort-2.md)

| Fund | Schweregrad laut LLM | Übernehmen? |
|---|---|---|
| AssertJ-CVE | niedrig (nur Test-Scope, `isXmlEqualTo` ungenutzt) | ja |
| JUnit 6, Checkstyle 14 | niedrig | ja, als eigene Schritte |
| S1176 Javadoc (16x) | niedrig | teilweise, nur `Beschwerde` und `Uebergangsregeln` |
| S5778, S1612 (4x, Tests) | niedrig | ja |

**Top 3:** AssertJ patchen, Test-Issues beheben, Updates und gezielte Javadoc.

**Anmerkung:** Das LLM ergänzt eine Angabe ohne Grundlage: "Scanner/CI bleiben rot", die CI enthält aber keinen Scanner.

## Phase 2: Auswertung, Bewertung und Einordnung

| Problem | Tool | Kategorie | Schweregrad (Tool) | Schweregrad (LLM) | Bewertung |
|---|---|---|---|---|---|
| AssertJ 3.27.3 (CVE-2026-24400) | IntelliJ (Vulnerable Dependencies) | Abhängigkeit / Sicherheit | hoch (CVSS 7.3) | niedrig | übernehmen, Update auf 3.27.7 |
| JUnit 5.12.2, Checkstyle 10.21.0 | Claude Code (Abfrage Maven Central) | Abhängigkeit | – (kein Schweregrad) | niedrig | übernehmen, je ein eigener Schritt |
| S1176 fehlende Javadoc (16x) | SonarQube for IDE | Code Smell | mittel | niedrig | teilweise, nur `Beschwerde` und `Uebergangsregeln` dokumentieren |
| S5778 Lambda mit mehreren Aufrufen | SonarQube for IDE | Code Smell (Test) | mittel | niedrig | übernehmen |
| S1612 Lambda statt Methodenreferenz (3x) | SonarQube for IDE | Code Smell (Test) | niedrig | niedrig | übernehmen |

**Einordnung:** Kritische Schuld gibt es nicht, Duplizierung wurde nicht gefunden.
16 von 20 Funden sind fehlende Javadoc und damit eher formale Schuld, der einzige Sicherheitsfund ist im Projekt nicht ausnutzbar.
Das LLM hat die Tool-Schweregrade sinnvoll in den Projektkontext eingeordnet, aber auch Angaben ohne Grundlage ergänzt (siehe 1.5).

Die übernommenen Maßnahmen werden in der nächsten Iteration umgesetzt und danach erneut mit SonarQube for IDE geprüft.

## Reflexion

Insgesamt hat sich das LLM (Claude Opus 5.5 über Claude Code) bewährt, als Sparringspartner und zum Entwerfen und Vorformulieren von Texten.
Auch beim Erweitern der SonarQube-Regeln und beim Einordnen der technischen Schuld war es eine große Hilfe.
An einigen Stellen hat es jedoch Aufgaben übernommen, die nicht verlangt waren, oder ungenaue Antworten geliefert.

### Was hat das LLM gut gemacht?

Als Sparringspartner hat es geholfen, das Vorgehen zu durchdenken und Ideen schnell gegenzuprüfen.
Beim Entwerfen und Vorformulieren der Texte hat es viel Zeit gespart.
Beim Erweitern der SonarQube-Regeln und beim Finden und Einordnen der technischen Schuld war es ebenfalls hilfreich.

### Wo waren Grenzen und Fehler?

Im ersten Prompt stand statt des Codes nur ein Platzhalter.
Das LLM hat daraufhin selbstständig das Repo gelesen und 17 eigene Funde geliefert, die mit den Tool-Ergebnissen nichts zu tun hatten ([llm-out/u5-3-antwort-1.md](llm-out/u5-3-antwort-1.md)).
Diese Antwort wurde verworfen und der Prompt auf die Bewertung der Tool-Funde eingegrenzt.
Auch in der zweiten Antwort ergänzt es Behauptungen ohne Grundlage ("Scanner/CI bleiben rot"), obwohl die CI keinen Scanner enthält.
Versionsangaben sind unscharf: Es empfiehlt `junit-bom:6.0.x`, aktuell ist aber 6.1.3.
Jede Aussage zur Ausnutzbarkeit oder zum Projektkontext muss daher selbst am Code geprüft werden.

### Mehrwert für den Prozess

Die Tools liefern vollständige, reproduzierbare Funde, bewerten sie aber nach festen Regeln, unabhängig davon, wie der Code im Projekt genutzt wird.
Das LLM ergänzt genau diesen Teil: Einordnung, Priorisierung nach Nutzen und Aufwand und konkrete Umsetzungsvorschläge.
Die Qualität der Antwort hängt dabei direkt davon ab, wie eng der Prompt gefasst ist und welche Tool-Funde er enthält.
Die Kombination spart Zeit bei der Bewertung, die Gesamteinordnung und Bewertung muss jedoch manuell erfolgen.

# Aufgabe 4: Frontend-Entwicklung und Erweiterung der Anwendung

Im Rahmen der Frontend-Entwicklung wurde eine einfache Weboberfläche mit React erstellt, um die zentralen Funktionen des Systems benutzerfreundlich zugänglich zu machen. Die Anwendung umfasst eine Login-Seite zur Benutzeranmeldung sowie eine weitere Seite, auf der angemeldete Benutzer die Möglichkeit haben, Beschwerden einzureichen oder eigene Vorschläge zu erfassen. Ziel der Umsetzung ist es, eine intuitive und übersichtliche Benutzeroberfläche bereitzustellen, die eine einfache Interaktion mit den wesentlichen Backend-Funktionalitäten ermöglicht.

# Aufgabe 5: Reflexion zum Einsatz von Metriken und LLM

Durch den Einsatz von MetricsReloaded und SonarQube konnten wir die Komplexität und mögliche Schwachstellen im Code analysiseren. Dabei wird deutlich, dass die Metriken nicht separat betrachtet werden dürfen. Zum Beispiel wies die Klasse Beschwerde zwar einen hohen WMC-Wert auf, allerdings hatten die einzelnen Methoden nur eine geringe zyklomatische Komplexität. Die Metriken müssen daher immer im Zusammenhang mit der Implementierung bewertet werden. Insgesamt zeigten sie, dass unser Anwendungscode eine geringe Komplexität aufweist und keine besonders problematischen Methoden enthält. Zuden waren sie hilfreich, um konkrete Verbesserungsmöglichkeiten zu identifizieren. Mithilfe von JaCoCo konnten wir feststellen, dass die Testabdeckung an einigen Stellen noch Verbesserungspotenzial hatte. Es wird deutlich, dass eine geringe zyklomatische Komplexität allein nicht ausreicht, um die gesamte Codequalität zu beurteilen. Durch zusätzliche Test für die Klasse Uebergangsregeln konnten wir die Branch Coverage von 75 % auf 100 % erhöhen. Die LLM half uns bei der Erarbeitung von zusätzlichen Testfällen. Ebenso bei der Analyse der Technical Debts diente die LLM als Unterstützung, um gefundene Regelverletzungen einzuordnen, mögliche Verbesserungsmaßnahmen abzuleiten und bei der Erweiterung der SonarQube-Regeln. Allerdings mussten die Ergebnisse zur Ausnutzbarkeit oder zum Projektkontext eigenständig im Code geprüft und bewertet werden, da die LLM teilweise unbelegte oder ungenaue Aussagen lieferte. Bei der Frontend-Entwicklung mit React lag der Schwerpunkt auf der Umsetzung einer benutzerfreundlichen Benutzeroberfläche, um eine intuitive Bedienbarkeit für die Benutzer zu ermöglichen. Durch die Backend-Funktionalitäten konnten wir eine Login-Seite sowie Möglichkeiten zum Einreichen von Beschwerden und Vorschlägen benutzerfreundlich zugänglich machen. Insgesamt hat die Kombination aus Metriken und SonarQube für die Bewertung der Codequalität und LLM für die ergänzende Analyse sowie konkrete Verbesserungsvorschläge unseren Entwicklungsprozess unterstützt. 
