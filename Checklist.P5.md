# Prototyp 5: I/O

Zu realisieren ist das Laden und Speichern des Zustands der Geschäftslogik.
Zur Demonstration ist eine main-Methode zu erstellen, die eine Verwaltung mit Kuchen befüllt und den Zustand ausgibt. Anschließend wird der Zustand gespeichert, geladen und erneut ausgegeben.

Änderungen am Vertrag sind ab jetzt zulässig. Dabei müssen Funktionsumfang, Kapselung und die Erweiterbarkeit erhalten bleiben.

Weitere Informationen stehen im Anforderungsdokument unter der Überschrift I/O.

## Abgabeanforderungen
Die Abgabe hat als zip-Datei zu erfolgen, die ein lauffähiges IntelliJ-IDEA-Projekt enthält. Dafür kann der Projektordner direkt in das zip eingepackt werden. Sie muss die befüllte Checkliste im root des Projektes (neben der iml-Datei) enthalten, in der der erreichte Stand bezüglich des Bewertungsschemas vermerkt ist.

Änderungen an der Checkliste sind grundsätzlich nicht zulässig. Davon ausgenommen ist das Befüllen der Checkboxen und ergänzende Anmerkungen, die _kursiv gesetzt_ sind.

## Quellen
Siehe Abschnitt „Übernommener Code“ in den [Anforderungen](Anforderungen.md).

## Bewertung
0 Punkte, wenn die grundsätzlichen Anforderungen nicht erfüllt sind. 1 Punkt für die Erfüllung der Basisanforderung und darauf aufbauend je ein Punkt für die nummerierten Anforderungen.

### grundsätzliche Anforderungen
- [ ] übernommener Code gekennzeichnet
- [ ] Abgabe als zip-Archiv mit dem Projekt im root
- [ ] IntelliJ-Projekt (kein Gradle, Maven o.ä.)
- [ ] keine weiteren Bibliotheken außer JUnit5, Mockito und JavaFX (und deren Abhängigkeiten)
- [ ] keine Umlaute, Sonderzeichen, etc. in Datei- und Pfadnamen
- [ ] kompilierbar
- [ ] Trennung zwischen Test- und Produktiv-Code
- [ ] geforderte main-Methoden nur im default package des Moduls belegProg3, nicht in den Submodulen
- [ ] keine vorgetäuschte Funktionalität (inkl. leere und trivial tautologische Tests)
- [ ] ausführbar

### Basisanforderung

- [ ] Speichern und Laden der Geschäftslogik mit JOS oder JBP
- [ ] main-Methode zur Demonstration der Persistierung

### 1 Integration

- [ ] Persistierung und Geschäftslogik korrekt aufgeteilt
- [ ] Einbindung der Persistierung im CLI oder GUI

### 2 Mockito

abhängig von 1
- [ ] Stellvertreter-Tests für das Speichern und Laden

### 3 beide Technologien

abhängig von 1
- [ ] Speichern und Laden der Geschäftslogik mit JOS **und** JBP
