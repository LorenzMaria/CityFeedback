## 1. Backend-Weiterentwicklung

### Vorbemerkung

Wir haben im Verlauf des Projekts gemerkt, dass ein eigener Message Broker für den aktuellen Stand zu viel Komplexität mitbringt.
Entgegen der in Übung 4 erwähnten Ablehnung einer einfachen Eventverarbeitung mit Spring Boot nutzen wir deshalb nun Spring-Events.
So können wir uns in dieser Stufe des Projekts auf die Kernthemen Domain-Logik, Repository-Anbindung, Event-Handling und Tests konzentrieren.

### Umsetzung

Bisher ist das Domain Event `BeschwerdeEingereicht` umgesetzt.
Beim Einreichen prüft das Aggregat `Beschwerde` die Eingaben und erzeugt das Event.
Der `BeschwerdeService` speichert die Beschwerde über den Port `BeschwerdeRepository` und veröffentlicht danach das Event.
Der Kontext Benachrichtigung reagiert darauf und verschickt eine Eingangsbestätigung, sobald die Beschwerde gespeichert ist.
Unit-Tests prüfen die Domain-Logik, Integrationstests den Weg über REST, Datenbank und Event.

## 2. Frontend-Weiterentwicklung

## 3. Aspect Oriented Programming(AOP)


### AOP = Aspektorientierte Programmierung

-	Querschnitssfunktionen aus dem normalen Code auslagern und zentral kapseln
-	statt in jeder Methode Logging, Security-Checks oder Transaktionen einzubauen werdenn Aspekte definiert die automatisch dazwischen funken wenn bestimmte  Methoden aufgerufen werden


### Kernkonzepte

## Cross-Cutting-Concerns

-	Teile einer Software die viele Bereiche gleichzeitig betreffen, aber nicht direkt zur Fachlogik einzelner Klassen oder Funktionen gehören. (zb. Logging, Exception Handling, Security/Authentifizierung, Datenbankanwendungen für ganze Use Cases, Caching, Monitoring/Metriken)


## Join Points

-	ein konkreter Punkt (während der Programmausführung im  Code) an dem das Aufrufereignis stattfindet bzw ein Punkt im Programmablauf dem zb( Methodenaufruf, Konstruktoraufruf oder Zugriff auf ein Feld) aufgerufen werden kann

## Pointcuts

-	Definition der Orte an denen tatsächlich hineingewoben wird (Anwendung kann bestimmt oder eingeschränkt werden)
-	definiert eine Regel bzw. einen Ausdruck, mit dem festgelegt wird, welche Join Points von einer zusätzliche Funktionalität betroffen sein sollen


## Advice-Typen (Bevor,After,Around)

-	der auszuführende Code, der an einem Join Point ausgeführt wird und in die Core-Level Methode eingewoben wird
-	before = wird vor der Methode ausgeführt
-	after = wird nach der Methode ausgeführt
-	around = ersetzt die Methode und sie gegebenfalls selbst auf

## Weaving Prozess

-	der technische Prozess des Hineinwebens der fachfremden Concerns (Aspekte?) in den Zielcode. Vorgenommen vom Weaver ( Programm welches die.class Datei neu verdrahtet / ändern kann)

### Projektanalyse

-   Cross-Cutting Concerns


-   Wiederholende Funktionalitäten


-   Potentielle AOP-Anwendungsfälle


## 4. ???

## 5. LLM-Einsatz für AOP