# Übung 5: Architekturoptimierung
# 1. Metriken
## Analyse ohne PlugIn
Die manuelle Analyse der Packages, Klassen, Methoden und Parameter zeigte keine auffällig komplexen oder stark verschachtelten Methoden. Die vollständigen Bestands- und Metriktabellen stehen im [Anhang](Tabellen/Tabellen.md).

## Auswertung durch PlugIn
Für die Untersuchung der Codequalität wurde das IntelliJ-PlugIn "MetricsReloaded" verwendet. Es wurde das Profil "Complexity" eingesetzt. Ergänzend wurde für die Analyse SonarQube angewendet.

### Wesentliche Ergebnisse

Die Methoden sind insgesamt wenig komplex: Die zyklomatische Komplexität liegt fast überall bei 1; drei Methoden erreichen den Wert 2. Die erhöhten Werte entstehen durch einfache Bedingungen und erfordern keine Optimierung.

Die Klasse „Beschwerde“ hat mit WMC 15 den höchsten Klassenwert. Ihre durchschnittliche Komplexität beträgt jedoch nur 1,15, die maximale 2. Auch in den Packages „model“ und „event“ ist die höhere Gesamtkomplexität vor allem auf die Anzahl der Methoden und Klassen zurückzuführen. Die vollständigen Kennzahlen und die getrennte Auswertung von main und test sind im [Anhang](Tabellen/Tabellen.md#packages-metrik) aufgeführt.

## Auswertung von SonarQube
Die Auswertung wurde insgesamt mit „Passed“ bewertet.

![Gesamtübersicht von SonarQube](img/SonarQube_1.PNG)
<img src="img/SonarQube_2.PNG" alt="Analyse von SonarQube Part 1" width="300">
<img src="img/SonarQube_3.PNG" alt="Analyse von SonarQube Part 2" width="300">
<img src="img/SonarQube_4.PNG" alt="Analyse von SonarQube Part 3" width="300">

Die Duplikationsrate liegt unter 3 % und die Wartbarkeits- und Zuverlässigkeitswerte sind niedrig. Verbesserungsbedarf besteht bei der Testabdeckung, die unter 30 % liegt.

## LLM-Einsatz für mögliche Optimierung
Die Klasse „Beschwerde“ bündelt mehrere Aufgaben wie Statusverwaltung, Übergangsprüfung und Historie. Trotz ihres höheren WMC-Werts bleiben die einzelnen Methoden einfach (maximale zyklomatische Komplexität 2). Eine Auslagerung der Zuständigkeitsprüfung aus `weiterleiten()` wäre möglich, ist angesichts der kompakten Implementierung aber nicht erforderlich. Die LLM-Einschätzung bestätigt damit die Metrikauswertung.
