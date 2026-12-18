# PC-Konfigurator (Projekt 7, Builder)

Konsolenprogramm, mit dem man einen PC Schritt für Schritt aus Bauteilen zusammenstellt.
Das Programm prüft, ob die Teile zusammenpassen, berechnet den Preis und speichert fertige PCs.

## Starten in Eclipse

Benötigt wird Java 17 oder neuer.

1. Projekt holen: `File` > `Import...` > `Git` > `Projects from Git` > `Clone URI`
   (oder bei vorhandenem Ordner: `General` > `Existing Projects into Workspace`)
2. Im Package Explorer `src` > `(default package)` > `Main.java` mit rechts anklicken >
   `Run As` > `Java Application`
3. In die `Console` unten klicken, Zahl eintippen, Enter drücken

Die Datei `data/konfigurationen.csv` entsteht beim ersten Speichern (Anzeige in Eclipse nach `F5`).

## Bedienung

| Menüpunkt | Funktion |
|---|---|
| 1 | Katalog anzeigen |
| 2 | PC Schritt für Schritt zusammenstellen (Grafikkarte optional) |
| 3 / 4 | Vorlage Büro-PC (445 EUR) / Gaming-PC (845 EUR) laden |
| 5 | aktuellen PC speichern |
| 6 | gespeicherten PC laden |
| 0 | Beenden |

## Anforderungen

| Anforderung | Stand | Wo im Code |
|---|---|---|
| Katalog für CPU, Mainboard, RAM, Speicher, Netzteil, optionale GPU | erledigt | `Katalog`, `data/komponenten.csv` |
| Schrittweise Auswahl | erledigt | `KonfiguratorController.stelleZusammen()` |
| Prüfung von CPU-Sockel und RAM-Typ | erledigt | `PcBuilder.build()` |
| Preis berechnen | erledigt | `PcKonfiguration.getGesamtpreis()` |
| Speichern und laden | erledigt | `CsvSpeicher` |
| Zwei vordefinierte Konfigurationen | erledigt | `PcDirector` (Büro-PC, Gaming-PC) |
| Optional: Leistungsaufnahme und Netzteilreserve | offen | |
| Optional: JUnit-Tests | erledigt | Ordner `test` (13 Tests) |

## Architektur (MVC)

| Package | Aufgabe |
|---|---|
| `model` | Bauteile, Regeln und das Builder-Pattern, keine Ein-/Ausgabe |
| `view` | Menüs, Eingaben und Ausgaben auf der Konsole |
| `controller` | verbindet View und Model |
| `persistence` | `CsvSpeicher` liest und schreibt die CSV-Dateien |

`Main` erzeugt alle Objekte und verbindet sie.

## Builder-Pattern

**Problem:** Ein PC besteht aus sechs Teilen, die Grafikkarte ist optional, und die Teile müssen
zusammenpassen. Ein Konstruktor mit sieben Parametern ist unübersichtlich, und man könnte damit
einen PC bauen, der gar nicht funktioniert.

**Lösung:** Der Builder bekommt die Teile Schritt für Schritt (`setCpu`, `setMainboard`, ...).
Erst `build()` prüft alles und liefert den fertigen PC.

| Rolle | Klasse |
|---|---|
| Builder | `PcBuilder` |
| Director | `PcDirector` |
| Produkt | `PcKonfiguration` |

Es gibt nur eine Builder-Klasse und kein Interface darüber. Das hält das Projekt klein. Sollte
später ein zweiter Builder dazukommen, würde man daraus ein Interface `PcBuilder` machen.

**Erleichterte Erweiterung:** Eine weitere Vorlage ist nur eine neue Methode im `PcDirector`
und ein Menüpunkt. Eine neue Regel (zum Beispiel Mindestgröße des Speichers) kommt nur in
`PcBuilder.build()`, alle anderen Klassen bleiben gleich.

## Persistenz

CSV, weil der Katalog schon als CSV vorliegt und Java dafür keine Zusatzbibliothek braucht.

- `data/komponenten.csv`: der Katalog, wird nur gelesen
- `data/konfigurationen.csv`: entsteht beim ersten Speichern, eine Zeile pro PC:
  `Gaming-PC;CPU1;MB1;RAM1;GPU1;SSD1;PSU2` (ohne Grafikkarte bleibt die 5. Spalte leer)

Gespeichert werden nur die IDs. Beim Laden wird jeder PC wieder mit dem Builder gebaut und geprüft.

## Tests (JUnit 5)

Die Tests liegen im Ordner `test`, getrennt vom Programmcode in `src`.
Starten: Rechtsklick auf den Ordner `test` > **Run As > JUnit Test**.

| Testklasse | Was wird geprüft |
|---|---|
| `model.PcBuilderTest` | passender PC wird gebaut, Preis stimmt, PC ohne Grafikkarte erlaubt, falscher Sockel, falscher RAM-Typ, fehlende Teile, leerer Name und `;` im Namen werfen einen Fehler |
| `model.KatalogTest` | Suche nach Typ und nach ID, unbekannte ID wirft einen Fehler |
| `persistence.CsvSpeicherTest` | Katalog wird aus der CSV geladen, gespeicherter PC wird wieder richtig geladen |

`CsvSpeicherTest` benutzt die echte Datei `data/konfigurationen.csv`. Sie wird vor jedem Test
gesichert und danach wiederhergestellt, gespeicherte PCs gehen also nicht verloren.

## UML-Klassendiagramm

### Erste Version (Entwurf)

![UML-Entwurf](doc/uml_entwurf.png)

### Finale Version

![UML final](doc/uml_final.png)

**Änderungen vom Entwurf zum finalen Stand:**
- Das geplante Interface `IPcBuilder` ist weggefallen. Es gibt nur einen Builder, ein Interface
  hätte nur zusätzliche Arbeit ohne Nutzen gebracht.
- Für das Lesen und Schreiben der Dateien ist eine eigene Klasse `CsvSpeicher` im Package
  `persistence` dazugekommen. Im Entwurf sollte das der Katalog selbst machen. So bleibt das Model
  frei von Dateizugriffen.
- Der Controller erzeugt für jeden PC einen **neuen** `PcBuilder`. Ein gemeinsamer Builder hätte
  sich die Teile des vorherigen PCs gemerkt (z. B. eine Grafikkarte im Büro-PC).
- Der Konstruktor von `PcKonfiguration` ist nur im Package sichtbar, damit jeder PC durch die
  Prüfung in `build()` muss.

## Bekannte Einschränkungen

- Derselbe PC kann mehrfach gespeichert werden.
- Eine fehlerhafte Zeile in `konfigurationen.csv` verhindert das Laden aller PCs.
- Ob CPU und Mainboard passen, wird erst am Ende der Auswahl geprüft.
