## 1. Backend-Weiterentwicklung

## 2. Frontend-Weiterentwicklung

## 3. Aspect Oriented Programming(AOP)


## AOP = Aspektorientierte Programmierung

-	Querschnitssfunktionen aus dem normalen Code auslagern und zentral kapseln
-	statt in jeder Methode Logging, Security-Checks oder Transaktionen einzubauen werdenn Aspekte definiert die automatisch dazwischen funken wenn bestimmte  Methoden aufgerufen werden


## Kernkonzepte

### Cross-Cutting-Concerns

-	Teile einer Software die viele Bereiche gleichzeitig betreffen, aber nicht direkt zur Fachlogik einzelner Klassen oder Funktionen gehören. (zb. Logging, Exception Handling, Security/Authentifizierung, Datenbankanwendungen für ganze Use Cases, Caching, Monitoring/Metriken)


### Join Points

-	ein konkreter Punkt (während der Programmausführung im  Code) an dem das Aufrufereignis stattfindet bzw ein Punkt im Programmablauf dem zb( Methodenaufruf, Konstruktoraufruf oder Zugriff auf ein Feld) aufgerufen werden kann

### Pointcuts

-	Definition der Orte an denen tatsächlich hineingewoben wird (Anwendung kann bestimmt oder eingeschränkt werden)
-	definiert eine Regel bzw. einen Ausdruck, mit dem festgelegt wird, welche Join Points von einer zusätzliche Funktionalität betroffen sein sollen


### Advice-Typen (Bevor,After,Around)

-	der auszuführende Code, der an einem Join Point ausgeführt wird und in die Core-Level Methode eingewoben wird
-	before = wird vor der Methode ausgeführt
-	after = wird nach der Methode ausgeführt
-	around = ersetzt die Methode und sie gegebenfalls selbst auf

### Weaving Prozess

-	der technische Prozess des Hineinwebens der fachfremden Concerns (Aspekte?) in den Zielcode. Vorgenommen vom Weaver ( Programm welches die.class Datei neu verdrahtet / ändern kann)

## Projektanalyse

### Cross-Cutting Concerns

Das Transaktionsmanagement ist im BeschwerdeService mit @Transactional umgesetzt. Ein transaktionsgebundener Event-Listener reagiert erst nach erfolgreichem Commit. Das Logging erfolgt derzeit lokal im Mailadapter. Eine zentrale Umsetzung von Security, Metriken und REST-Fehlerbehandlung ist bislang nicht vorhanden.

### Wiederholende Funktionalitäten

Bei der Codeanalyse wurden folgende Wiederholungen festgestellt:

- Statuswechsel: Werden bereits zentral über wechsleStatus() abgewickelt.

- Statusprüfung: Bei der Weiterleitung teilweise doppelt durchgeführt.

- Nullprüfungen: Wiederholen sich an unterschiedlichen Typgrenzen.

- Systemzeit: Wird an zwei Stellen direkt abgefragt.

Diese Wiederholungen rechtfertigen keine Auslagerung der Fachlogik in AOP. Fachliche Abläufe und Validierungen sollten weiterhin in den zuständigen Komponenten verbleiben.

### Potentielle AOP-Anwendungsfälle

Das Transaktionsmanagement ist bereits deklarativ umgesetzt. Für die Zukunft bieten sich folgende Möglichkeiten:

- Logging und Laufzeitmetriken: Eine zentrale Protokollierung und Messung von Ausführungszeiten könnte über mehrere Application Services hinweg durch AOP erfolgen.

- Autorisierung: Sollte vorzugsweise mit Spring Security umgesetzt werden.

- REST-Fehlerbehandlung: Lässt sich zentral über @RestControllerAdvice realisieren.

## AOP- Integration

Der AOP-Aspect misst die Laufzeit von BeschwerdeService.beschwerdeEinreichen() und protokolliert Erfolg oder Fehler, ohne die fachliche Logik zu verändern.

## 4. ???

## 5. LLM-Einsatz für AOP