# Aufgabe 5.1 - Tabellen

## Analyse ohne PlugIn
### main

| Package / Klasse | Typ | Konstruktoren | Methoden | Parameter |
|---|---|---|---|---|
| **`de.cityfeedback`** | **Package** | - | - | -|
| **`de.cityfeedback.beschwerdemanagement.domain`** | **Package** | - | - | -|
| **`de.cityfeedback.beschwerdemanagement.domain.exception`** | **Package** | - | - | -|
| ↳ UngueltigerBeschwerdeStatusException | Klasse | 1 | - | -|
| ↳ | | `UngueltigerBeschwerdeStatusException()`| | `message`  |
| **`de.cityfeedback.beschwerdemanagement.domain.model`** | **Package** | - | - | -|
| ↳ Beschwerde| Klasse | 1 | 12 | 7 |
| ↳ | | `Beschwerde()`| | `beschreibung`,`kategorie` |
| ↳ | | | `einreichen()` | `beschreibung`,`kategorie` |
| ↳ | | | `annehmen()` |  |
| ↳ | | | `ablehnen()` |  |
| ↳ | | | `weiterleiten()` | `fachamt` |
| ↳ | | | `bearbeitungBeginnen()` |  |
| ↳ | | | `abschliessen()` |  |
| ↳ | | | `getBeschreibung()` |  |
| ↳ | | | `getKategorie()` |  |
| ↳ | | | `getStatus()` |  |
| ↳ | | | `getStatusHistorie()` |  |
| ↳ | | | `wechsleStatus()` | `neu`  |
| ↳ | | | `pruefeUebergang()` | `neu`  |
| ↳ Fachamt| Record | 1 | - | -|
| ↳ | | `Fachamt()`| | `name`,`kategorie` |
| **`de.cityfeedback.beschwerdemanagement.domain.valueObjects`** | **Package** | - | - | -|
| ↳ BeschwerdeStatus| Enum | - | -| - |
| ↳ Kategorie| Enum | - | -| - |
| ↳ StatusHistorie| Record| 1 | -| 1 |
| ↳ | | `StatusHistorie()`| | `Status` |
| ↳ Kategorie| Klasse| 1 | 3| 6 |
| ↳ | | `Kategorie()`| | `typ` |
| ↳ | | | `fuer()`| `typ` |
| ↳ | | | `erlaube()`| `von`,`nach` |
| ↳ | | | `istErlaubt()`| `von`,`nach` |

### test

| Package / Klasse | Typ | Konstruktoren | Methoden | Parameter |
|---|---|---|---|---|
| **`de.cityfeedback`** | **Package** | - | - | -|
| **`de.cityfeedback.beschwerdemanagement.domain`** | **Package** | - | - | -|
| **`de.cityfeedback.beschwerdemanagement.domain.event`** | **Package** | - | - | -|
| ↳ BearbeitungBegonnenTest | Klasse | - | 1 | -|
| ↳ | | | `bearbeitungBeginnen()` |  |
| ↳ BearbeitungAbgelehntTest | Klasse | - | 1 | -|
| ↳ | | | `abgelehnteBeschwerdeNichtWeiterleiten()` |  |
| ↳ BeschwerdeAbschliessenTest | Klasse | - | 2 | -|
| ↳ | | | `beschwerdeAbschliessen()` |  |
| ↳ | | | `beschwerdeOhneBearbeitungsbeginnNichtAbschliessen()` |  |
| ↳ BeschwerdeAnnehmenTest | Klasse | - | 1 | -|
| ↳ | | | `beschwerdeAnnehmen()` |  |
| ↳ BeschwerdeEinreichenTest | Klasse | - | 1 | -|
| ↳ | | | `beschwerdeErstellen()` |  |
| ↳ BeschwerdeprozessTest | Klasse | - | 1 | -|
| ↳ | | | `vollstaendigenBeschwerdeprozessDurchlaufen()` |  |
| ↳ BeschwerdeTestFixtures | Klasse | 1 | 2 | -|
| ↳ | | `BeschwerdeTestFixtures()` | | -|
| ↳ | | | `neueBeschwerde()` |  |
| ↳ | | | `zustaendigesFachamt()` |  |
| ↳ BeschwerdeWeiterleitenTest | Klasse | - | 4 | -|
| ↳ | | | `sollteBeschwerdeAnFachamtWeiterleiten()` |  |
| ↳ | | | `sollteNichtAngenommeneBeschwerdeNichtWeiterleiten()` |  |
| ↳ | | | `sollteBeschwerdeNurAnZustaendigesFachamtWeiterleiten()` |  |
| ↳ | | | `bearbeitungVorWeiterleitungVerhindern()` |  |
| **`de.cityfeedback.beschwerdemanagement.domain.valueObjects`** | **Package** | - | - | -|
| ↳ StatusAenderungTest| Klasse | - | 2 | -|
| ↳ | | | `sollteWiederholteStatusaenderungVerhindern()` |  |
| ↳ | | | `sollteStatushistorieAktualisieren()` |  |


## Analyse mit PlugIn
### Methoden-Metrik

CogC (Cognitive Complexity): Verständlichkeit der Methode.

ev(G) (Essential Complexity): Komplexität der Kontrollstruktur einer Methode.

iv(G) (Design Complexity): Komplexität der Programmstruktur und ihrer Abhängigkeiten.

v(G) (Cyclomatic Complexity): Anzahl unabhängiger Ausführungspfade einer Methode.

| method  |	CogC | ev(G) |	iv(G) |	v(G) |
|---|---|---|---|---|
| de.cityfeedback.beschwerdemanagement.domain.event.BearbeitungBegonnenTest.bearbeitungBeginnen() | 0.0 | 1.0 | 1.0 | 1.0 |
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeAbgelehntTest.abgelehnteBeschwerdeNichtWeiterleiten() | 0.0 | 1.0| 1.0|	1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeAbschliessenTest.beschwerdeAbschliessen()	| 0.0| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeAbschliessenTest.beschwerdeOhneBearbeitungsbeginnNichtAbschliessen()	| 0.0	| 1.0	 | 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeAnnehmenTest.beschwerdeAnnehmen()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeEinreichenTest.beschwerdeErstellen()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeprozessTest.vollstaendigenBeschwerdeprozessDurchlaufen()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeTestFixtures.BeschwerdeTestFixtures()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeTestFixtures.neueBeschwerde()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeTestFixtures.zustaendigesFachamt()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeWeiterleitenTest.bearbeitungVorWeiterleitungVerhindern()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeWeiterleitenTest.sollteBeschwerdeAnFachamtWeiterleiten()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeWeiterleitenTest.sollteBeschwerdeNurAnZustaendigesFachamtWeiterleiten()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeWeiterleitenTest.sollteNichtAngenommeneBeschwerdeNichtWeiterleiten()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.exception.UngueltigerBeschwerdeStatusException.UngueltigerBeschwerdeStatusException(String)	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.ablehnen()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.abschliessen()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.annehmen()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.bearbeitungBeginnen()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.Beschwerde(String, Kategorie)	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.einreichen(String, Kategorie)	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.getBeschreibung()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.getKategorie()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.getStatus()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.getStatusHistorie()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.pruefeUebergang(BeschwerdeStatus)	| 1.0	| 2.0	| 1.0	| 2.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.wechsleStatus(BeschwerdeStatus)	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde.weiterleiten(Fachamt)	| 1.0	| 2.0	| 2.0	| 2.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.StatusAenderungTest.sollteStatushistorieAktualisieren()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.StatusAenderungTest.sollteWiederholteStatusaenderungVerhindern()	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.Uebergangsregeln.erlaube(S, S...)	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.Uebergangsregeln.fuer(Class)	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.Uebergangsregeln.istErlaubt(S, S)	| 1.0	| 1.0	| 2.0	| 2.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.Uebergangsregeln.Uebergangsregeln(Class)	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.CityFeedbackApplication.main(String[])	| 0.0	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.CityFeedbackApplicationTest.contextLoadsWithH2Database()	| 0.0	| 1.0	| 1.0	| 1.0|
| Total	| 3.0	| 38.0	| 38.0	| 39.0|
| Average	| 0.08	| 1.06	| 1.06	| 1.08|

### Klassen-Metrik
OCavg (Average Operation Complexity): Durchschnittliche Komplexität der Methoden einer Klasse.

OCmax (Maximum Operation Complexity): Maximale Methodenkomplexität innerhalb der Klasse.

WMC (Weighted Methods per Class): Summe der Komplexitätswerte aller Methoden einer Klasse.


| class  |	OCavg | OCmax |	WMC |
|---|---|---|---|
| de.cityfeedback.beschwerdemanagement.domain.model.Beschwerde	| 1.15 | 2.0| 15.0 | 
| de.cityfeedback.CityFeedbackApplication	| 1.0 | 1.0	| 1.0 |
| de.cityfeedback.CityFeedbackApplicationTest	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BearbeitungBegonnenTest	| 1.0 | 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeAbgelehntTest	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeAbschliessenTest	| 1.0	| 1.0	| 2.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeAnnehmenTest	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeEinreichenTest	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeTestFixtures	| 1.0	| 1.0	| 3.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeWeiterleitenTest	| 1.0	| 1.0	| 4.0|
| de.cityfeedback.beschwerdemanagement.domain.event.BeschwerdeprozessTest	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.exception.UngueltigerBeschwerdeStatusException	| 1.0	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.StatusAenderungTest	| 1.0	| 1.0	| 2.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.Uebergangsregeln	| 1.0	| 1.0	| 4.0|
| de.cityfeedback.beschwerdemanagement.domain.model.Fachamt			| | | 0.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.BeschwerdeStatus			| | | 0.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.Kategorie			| | | 0.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects.StatusHistorie			| | | 0.0|
| Total			| | | 38.0|
| Average	| 1.06	| 1.07	| 2.11|

### Packages-Metrik

v(G)avg: Durchschnittliche zyklomatische Komplexität der Methoden im Package.

v(G)tot: Summe der zyklomatischen Komplexität aller Methoden im Package.

| package  |	v(G)avg | v(G)tot |
|---|---|---|
| de.cityfeedback	| 1.0	| 2.0|
| de.cityfeedback.beschwerdemanagement.domain.event	| 1.0	| 14.0|
| de.cityfeedback.beschwerdemanagement.domain.exception	| 1.0	| 1.0|
| de.cityfeedback.beschwerdemanagement.domain.model	| 1.15	| 15.0|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects	| 1.17	| 7.0|
| Total		|| 39.0|
| Average	| 1.08	| 7.8|

### Vergleich main und test

| module | v(G)avg | v(G)tot |
|---|---|---|
| CityFeedback.main | 1.16 | 22.0 |
| CityFeedback.test | 1.0 | 17.0 |
| Total | | 39.0 |
| Average | 1.08 | 19.5 |

| project | v(G)avg | v(G)tot |
|---|---|---|
| project | 1.08 | 39.0 |

### Package-Metrik für test

| package | v(G)avg | v(G)tot |
|---|---|---|
| de.cityfeedback.beschwerdemanagement.domain.valueObjects | 1.0 | 2.0 |
