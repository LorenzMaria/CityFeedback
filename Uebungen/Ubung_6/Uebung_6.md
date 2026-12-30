## 1. Backend-Weiterentwicklung

### Vorbemerkung

Wir haben im Verlauf des Projekts gemerkt, dass ein eigener Message Broker für den aktuellen Stand zu viel Komplexität mitbringt.
Entgegen der in Übung 4 erwähnten Ablehnung einer einfachen Eventverarbeitung mit Spring Boot nutzen wir deshalb nun Spring-Events.
So können wir uns in dieser Stufe des Projekts auf die Kernthemen Domain-Logik, Repository-Anbindung, Event-Handling und Tests konzentrieren.

### Umsetzung

Umgesetzt sind die Domain Events `BeschwerdeEingereicht` und `BeschwerdeAngenommen`.
Im Event Storming aus Übung 3 folgen beide im Prozess "Beschwerde melden und bearbeiten" direkt aufeinander.

#### BeschwerdeEingereicht

Beim Einreichen prüft das Aggregat `Beschwerde` die Eingaben und erzeugt das Event.
Der `BeschwerdeService` speichert die Beschwerde über den Port `BeschwerdeRepository` und veröffentlicht danach das Event.
Der Kontext Benachrichtigung reagiert darauf und verschickt eine Eingangsbestätigung, sobald die Beschwerde gespeichert ist.
Unit-Tests prüfen die Domain-Logik, Integrationstests den Weg über REST, Datenbank und Event.

#### BeschwerdeAngenommen

Die Stadtverwaltung nimmt eine eingereichte Beschwerde an.
Der `BeschwerdeService` erhält dafür einen `BeschwerdeAnnehmenCommand` mit der ID der Beschwerde und lädt sie über den Port `BeschwerdeRepository`.
Das Aggregat `Beschwerde` prüft, ob der Statusübergang von `EINGEREICHT` nach `ANGENOMMEN` erlaubt ist, wechselt den Status und erzeugt das Event.
Anschließend speichert der Service die Beschwerde und veröffentlicht das Event.
Ist der Übergang nicht erlaubt, etwa bei einer bereits angenommenen Beschwerde, wirft das Aggregat eine Exception und es entsteht kein Event.
Unit-Tests prüfen, dass genau ein Event mit den richtigen Daten entsteht und bei einem ungültigen Übergang keins.
Ein Listener, der auf das Event reagiert, und ein REST-Endpunkt fürs Annehmen sind noch nicht umgesetzt.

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

## AOP-Integration

Die AOP-Unterstützung wird über folgende Gradle-Abhängigkeit aktiviert:

```gradle
implementation 'org.springframework.boot:spring-boot-starter-aspectj'
```

Die Klasse `BeschwerdeEinreichenPerformanceAspect` liegt unter

```text
src/main/java/de/CityFeedbackSystem/beschwerdemanagement/infrastructure/aspect/
```

Sie ist mit `@Aspect` und `@Component` als Spring-Bean und AOP-Aspekt deklariert. Der Punkt, an dem zusätzliche Funktionalität eingesetzt wird, ist der Methodenaufruf:

```java
@Around("execution(* de.CityFeedbackSystem.beschwerdemanagement.application.services." +
        "BeschwerdeService.beschwerdeEinreichen(..))")
```

Dieser Pointcut ist absichtlich eng gefasst. Er erfasst ausschließlich `beschwerdeEinreichen(...)` und nicht alle Services, Controller oder Domänenmethoden.

### Around Advice

Der Around Advice misst die Laufzeit mit `System.nanoTime()` und ruft die Zielmethode über `ProceedingJoinPoint.proceed()` auf:

- Bei Erfolg wird die Methodensignatur mit der Laufzeit protokolliert.
- Bei einer Exception wird zusätzlich die Exception-Klasse protokolliert.
- Das ursprüngliche Ergebnis wird unverändert zurückgegeben.
- Eine entstandene Exception wird unverändert weitergeworfen.

Das AOP-Beispiel wird in <code>BeschwerdeEinreichenPerformanceAspect.java</code> umgesetzt:

```java
try {
    Object ergebnis = joinPoint.proceed();
    LOG.info("{} erfolgreich in {} ms", ...);
    return ergebnis;
} catch (Throwable fehler) {
    LOG.warn("{} fehlgeschlagen nach {} ms: {}", ...);
    throw fehler;
}
```

Dadurch werden keine fachlichen Regeln geändert. Insbesondere bleiben die Beschreibungsvalidierung, Statusübergänge, Zuständigkeitsprüfung und Persistenz in ihren bestehenden Domänen- und Infrastrukturklassen. Der Aspect protokolliert weder die Beschwerdebeschreibung noch die Benutzer-ID, sondern nur technische Methoden- und Laufzeitinformationen.


### Tests

Die Klasse `BeschwerdeEinreichenPerformanceAspectTest` prüft den Around Advice unabhängig vom Spring-Kontext:

- Bei einem erfolgreichen `ProceedingJoinPoint.proceed()` wird dasselbe Ergebnisobjekt zurückgegeben.
- Bei einer Exception wird dieselbe Exceptioninstanz weitergeworfen.
- Die Zielmethode wird genau über `proceed()` aufgerufen.

Die bestehenden Integrationstests für Einreichung, Datenbank und Eingangsbestätigung bleiben unverändert. Sie prüfen weiterhin die fachlichen und technischen Folgen des Einreichungs-Use-Cases. Der Aspekt darf deren Verhalten nicht verändern.

### Abgrenzung

Der Implementierungsvorschlag erfüllt einen konkreten AOP-Fall, ist aber absichtlich technisch begrenzt:

- Kein Logging sensibler Beschwerdetexte oder Benutzerkennungen.
- Keine Verschiebung der Domänenvalidierung in den Aspect.
- Keine Status- oder Zuständigkeitsentscheidungen im Aspect.
- Keine Ersetzung von Transaktionsmanagement oder Spring Security.
- Keine produktive Verbindung zu einem externen Mail- oder Monitoring-System.

Damit ist der Performance-Aspect ein wiederverwendbares technisches Querschnittselement, während Statusübergänge und Fachinvarianten im Domänenmodell verbleiben.

## 4. LLM-Einsatz für AOP
### Identifikation von Cross-cutting Concerns
Es wurden verschiedene Cross-Cutting Concerns mithilfe der LLM nachträglich identifiziert und analysiert. Dazu gehören `Transaktionsmanagement`, `Performance-Messung` und `Logging`. Bei der Identifizierung wurde geprüft, welche technischen Funktionen unabhängig von der eigentlichen Geschäftslogik sind und potenziell mehrere Komponenten der Anwendung betreffen. 

In der Klasse `BeschwerdeService` wird das `Transaktionsmanagement` bereits durch die Annotation `@Transactional` umgesetzt. Dadurch werden zusammengehörige Datenbankoperationen innerhalb einer Transaktion ausgeführt. Eine zusätzliche Aspect-Implementierung ist daher nicht erforderlich.

Die `Performance-Messung` wurde ebenfalls als geeigneter AOP-Anwendungsfall identifiziert. Die Methode `beschwerdeEinreichen()` führt dabei mehrere Schritte aus, wie das Erzeugen und Speichern einer Beschwerde und anschließende Veröffentlichung der zugehörigen Domain Events. Die `Performance-Messung` gehört nicht zur fachlichen Verantwortung des Services, sondern ist eine technische Zusatzfunktion und kann unabhängig von der Geschäftslogik durchgeführt werden. Dafür wurde bereits ein eigener Aspect `BeschwerdeEinreichenPerformanceAspect` implementiert und verwendet `@Aspect`, `@Around`, `ProceedingJoinPoint` und `System.nanoTime()`. Es ist bereits sinnvoll umgesetzt, allerdings kann der Aspect bei Bedarf auf weitere Application Services ausgeweitet werden.

Außerdem wurde bei der Identifizierung festgestellt, dass `Logging` bereits im Mail-Adapter eingesetzt wird. Der Performance-Aspect hält ebenso Erfolg und Fehler des Einreichungsvorgangs fest. Ein zusätzlicher Logging-Aspect könnte weitere Application Services überwachen und technische Informationen zentral erfassen. Dadurch kann verhindert werden, dass dieselben technischen Log-Aufrufe in zahlreichen Klassen wiederholt werden. Es sollte allerdings darauf geachtet werden, dass keine doppelten Log-Einträge entstehen.

### Erweiterung von Aspekten und Optimierung der Implementierung
Zur Erweiterung der bestehenden AOP-Implementierung wurde mithilfe der LLM ein zusätzlicher `BeschwerdeServiceLoggingAspect` erstellt. Damit werden die Methodenaufrufe innerhalb des Application-Service-Pakets zentral protokolliert. Die Umsetzung erfolgt mit `@Aspect`, `@Component` und `@Around`. Außerdem wird mithilfe von `ProceedingJoinPoint` die ursprüngliche Methode ausgeführt und anschließend das Ergebnis unverändert zurückgegeben. Ebenfalls auftretende Exceptions werden festgehalten und weitergegeben, wodurch das ursprüngliche Fehlerverhalten erhalten bleibt. Die Methode `beschwerdeEinreichen()` wird aus dem Pointcut ausgeschlossen und es werden keine Methodenparameter oder Rückgabewerte protokolliert. Dadurch können doppelte Log-Einträge verhindert werden und vermieden werden, dass zum Beispiel Beschwerdetexte oder Benutzerinformationen in den Logs erscheinen. Mit dieser Erweiterung wird das `Logging` von der eigentlichen Geschäftslogik getrennt und muss nicht in jeder einzelnen Service-Methode wiederholt werden.

#### Tests
Die Klasse `BeschwerdeServiceLoggingAspectTest` überprüft den Logging-Aspekt im Spring-Kontext. Dazu wurde ein separater Test-Service mit einer öffentlichen Methode angelegt, die den Pointcut des Aspects erfüllt. Mithilfe der `OutputCaptureExtension` werden die Konsolenausgaben während des Methodenaufrufs aufgezeichnet und auf die erwarteten Logmeldungen überprüft:

- Start- und Erfolgsmeldungen werden korrekt ausgegeben.
- Das Rückgabeergebnis der Methode bleibt unverändert.

Der Test bestätigt die erfolgreiche Einbindung des Aspects. Die bestehenden Integrationstests bleiben unverändert und prüfen weiterhin den Einreichungsprozess.

#### Mögliche Erweiterung
Die `zentrale Fehlerbehandlung` und `Berechtigungsprüfungen` wurden als mögliche Erweiterung betrachtet. Bei der Analyse wurden verschiedene Stellen identifiziert, an denen Ausnahmen ausgelöst werden. Die Klasse `Beschwerde` wird bei ungültigen Statusübergängen eine `UngueltigerBeschwerdeStatusException` und ebenso bei ungültigen Eingaben werden Exceptions ausgelöst. Eine technische Behandlung und Protokollierung von Fehlern kann eine Querschnittsfunktion darstellen, wenn sie mehrere Komponenten betrifft. Dafür eignet sich in Spring `@RestControllerAdvice`. In der Klasse `BeschwerdeService` nimmt die Methode `beschwerdeEinreichen()` eine `BenutzerId` entgegen. Eine übergreifende Berechtigungsprüfung ist noch nicht implementiert bzw. in den bisher untersuchten Klassen nicht erkennbar. Eine solche Prüfung kann mehrere Anwendungsmethoden betreffen und stellt daher eine mögliche Erweiterung dar. Eine zentrale Umsetzung könnte mit `Spring Security` und `@PreAuthorize` erfolgen.

### Reflexion über die Nützlichkeit des LLM-Einsatzes
Insgesamt war der Einsatz des LLM hilfreich, um die bereitgestellten Java-Klassen auf technische Querschnittsfunktionen zu untersuchen und geeignete Einsatzmöglichkeiten für AOP zu erkennen. Besonders hilfreich war die Unterstützung bei der Erstellung des zusätzlichen Logging-Aspects. Eine Herausforderung bestand jedoch darin, dass vorgeschlagene Implementierungen nicht immer auf die vorhandene Projektstruktur abgestimmt waren. Die Verwendung von einer LLM kann bei der Analyse, Strukturierung und Erweiterung von Software sehr hilfreich sein, allerdings können bei vorgeschlagenen Optimierungen Fehler auftreten oder es werden Annahmen über die Projektstruktur getroffen, die nicht stimmig sind. Daher sollten die Ergebnis immer selbstständig überprüft und getestet werden. 
