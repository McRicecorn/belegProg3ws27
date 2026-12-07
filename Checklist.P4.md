# Prototyp 4: GUI

Es ist eine graphische Oberfläche (GUI) mit JavaFX für die Geschäftslogik zu erstellen.

Weitere Informationen stehen in den [Anforderungen](Anforderungen.md) unter der Überschrift „GUI“.

## Abgabeanforderungen
Die Abgabe hat als zip-Datei zu erfolgen, die ein lauffähiges IntelliJ-IDEA-Projekt enthält. Dafür kann der Projektordner direkt in das zip eingepackt werden. Die Abgabe muss die befüllte Checkliste im root des Projektes (neben der iml-Datei) enthalten, in der der erreichte Stand bezüglich des Bewertungsschemas vermerkt ist.

Änderungen an der Checkliste sind grundsätzlich nicht zulässig. Davon ausgenommen ist das Befüllen der Checkboxen und ergänzende Anmerkungen, die _kursiv gesetzt_ sind.

## Quellen
Siehe Abschnitt „Übernommener Code“ in den [Anforderungen](Anforderungen.md).

Die Grenze von 50 % für Code aus fremden Quellen ist für diesen – und nur diesen – Prototyp aufgehoben. Für den Beleg gilt sie weiterhin.

Die Kennzeichnungspflicht für übernommenen Code gilt nach wie vor, auch für KI-generierten Code.

Tests für die GUI werden weder in diesem Prototyp noch im Beleg bewertet. KI-generierte Tests sind trotzdem ausschließlich im dafür vorgesehenen Testordner `tstNothingToSeeHere` des jeweiligen Moduls abzulegen (siehe [Hinweise zur Checkliste](Checklist.Hinweise.md)).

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
- [ ] Oberfläche (GUI) und Geschäftslogik korrekt aufgeteilt (mindestens 2-Schichten-Architektur)
- [ ] GUI-Implementierung für CRUD für eine Sorte

### 1 Ausbau
- [ ] Auflistungen sind immer sichtbar und werden automatisch aktualisiert
- [ ] sortierbare Darstellung gemäß Anforderungen

### 2 FXML
abhängig von 1
- [ ] FXML verwendet
- [ ] data binding verwendet
- [ ] skalierbare Darstellung

### 3 Nebenläufigkeit
abhängig von 2
- [ ] GUI wird beim Einfügen nicht gesperrt

### 4 drag&drop
abhängig von 2
- [ ] Austausch der Fachnummern mittels drag&drop

