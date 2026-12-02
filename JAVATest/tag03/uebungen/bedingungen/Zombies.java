package tag03.uebungen.bedingungen;

public class Zombies {
    /*
 * ============================================================
 * AUFGABE: ZOMBIE-APOKALYPSE – THE WALKING DEADLOCK
 * ============================================================
 *
 * Bearbeitungszeit: ca. 20–30 Minuten
 *
 * Themen:
 * - if
 * - if-else
 * - if-else-if
 * - Mehrere unabhängige if-Anweisungen
 * - Vergleichsoperatoren
 * - Logische Operatoren (&&, ||, !)
 * - Strings vergleichen mit equals()
 * - Wiederholung von ++ und --
 *
 * ============================================================
 * STORY
 * ============================================================
 *
 * Es ist das Jahr 2042.
 *
 * Ein Entwickler hat an einem Freitag um 16:59 Uhr
 * ein ungetestetes Update veröffentlicht.
 *
 * Seitdem verwandeln sich Menschen in Zombies.
 *
 * Die Ursache:
 *
 * Ein Fehler in der Software "HumanOS".
 *
 * Die letzten Überlebenden haben sich in einem
 * ehemaligen Rechenzentrum verschanzt.
 *
 * Zum Glück funktionieren noch Java, die Kaffeemaschine
 * und gelegentlich das WLAN.
 *
 * Du bist der letzte verfügbare Java-Entwickler.
 *
 * Deine Aufgabe ist es, ein Kontrollsystem für den
 * Überlebensbunker zu programmieren.
 *
 * Kein Druck. Es hängt lediglich die Menschheit davon ab.
 *
 * ------------------------------------------------------------
 * 1. CHARAKTER ERSTELLEN
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens ZombieApokalypse
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * spielerName       = "Captain NullPointer"
 * lebensPunkte      = 100
 * hunger            = 40
 * energie           = 80
 * zombieAnzahl      = 5
 * konserven         = 3
 * kaffee            = 5
 * ueberlebende      = 4
 * batterie          = 75
 *
 * istInfiziert      = false
 * hatSchluessel     = true
 * tuerVerriegelt    = true
 * generatorAktiv    = true
 * wlanVerfuegbar    = false
 *
 * Gib den Spielernamen und die Lebenspunkte aus.
 *
 * ------------------------------------------------------------
 * 2. ZOMBIE-RADAR – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn mindestens ein Zombie in der Nähe ist:
 *
 *    "WARNUNG: Untote Benutzer erkannt!"
 *
 * b) Wenn der Hunger größer als 70 ist:
 *
 *    "Dein Magen klingt inzwischen selbst wie ein Zombie."
 *
 * c) Wenn kein WLAN verfügbar ist:
 *
 *    "Die Zivilisation ist endgültig zusammengebrochen."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Das Überlebensprogramm läuft weiter."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * zombieAnzahl   = 0
 * hunger         = 90
 * wlanVerfuegbar = true
 *
 * Überlege vor dem Programmstart:
 *
 * - Welche Meldungen erscheinen?
 * - Welche Meldungen werden übersprungen?
 * - Welche Meldung erscheint unabhängig von den Werten?
 *
 * Teste anschließend eigene Kombinationen.
 *
 * ------------------------------------------------------------
 * 3. DAS LETZTE ABENDMAHL – IF-ELSE
 * ------------------------------------------------------------
 *
 * Die Überlebenden haben Hunger.
 *
 * Leider besteht das Menü seit drei Wochen ausschließlich
 * aus Ravioli aus der Dose.
 *
 * Wenn mindestens eine Konserve vorhanden ist:
 *
 * - Verringere die Anzahl der Konserven um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldung aus:
 *
 *   "Ravioli gegessen. Menschlichkeit wiederhergestellt!"
 *
 * Andernfalls:
 *
 *   "ERROR 404: Nahrung nicht gefunden!"
 *   "Der Praktikant wird langsam nervös."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für konserven:
 *
 * 5, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte konserven-- innerhalb des if-Blocks stehen?
 *
 * - Was passiert, wenn genau eine Konserve vorhanden ist?
 *
 * - Wird der else-Block ausgeführt, nachdem die letzte
 *   Konserve verbraucht wurde?
 *
 * - Warum werden nicht automatisch alle Konserven gegessen?
 *
 * ------------------------------------------------------------
 * 4. DER GESUNDHEITSSCAN – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Das medizinische Computersystem soll den Zustand
 * eines Überlebenden bewerten.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Folgende Regeln gelten für unsere Spielsimulation:
 *
 * Lebenspunkte kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger Wert. Hast du Cheats aktiviert?"
 *
 * Lebenspunkte genau 0:
 *
 *    "GAME OVER – Bitte neuen Charakter erstellen."
 *
 * Lebenspunkte kleiner als 25:
 *
 *    "Kritischer Zustand! Bildschirm wird dramatisch rot."
 *
 * Lebenspunkte kleiner als 50:
 *
 *    "Du siehst aus wie ein Entwickler nach 12 Stunden Debugging."
 *
 * Lebenspunkte kleiner als 80:
 *
 *    "Leicht angeschlagen, aber noch funktionsfähig."
 *
 * Andernfalls:
 *
 *    "Topfit! Zumindest körperlich."
 *
 * EXPERIMENT:
 *
 * Teste folgende Werte:
 *
 * -10, 0, 1, 24, 25, 49, 50, 79, 80, 100, 101
 *
 * Sage vor jedem Programmstart die erwartete Ausgabe voraus.
 *
 * ZUSATZFRAGE:
 *
 * Was passiert, wenn du die Prüfung auf weniger als
 * 80 Lebenspunkte vor die Prüfung auf weniger als
 * 25 Lebenspunkte setzt?
 *
 * Teste es mit 10 Lebenspunkten.
 *
 * Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * ------------------------------------------------------------
 * 5. DIE BUNKERTÜR – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Vor der Bunkertür steht ein Überlebender.
 *
 * Angeblich ist er Java-Entwickler.
 *
 * Allerdings hat er Java und JavaScript verwechselt.
 * Die Sicherheitsabteilung ist misstrauisch.
 *
 * Die Tür darf in unserer Spielsimulation geöffnet werden,
 * wenn folgende Bedingungen erfüllt sind:
 *
 * - Der Überlebende besitzt einen Schlüssel.
 * - UND er ist NICHT infiziert.
 * - UND es befinden sich keine Zombies in der Nähe.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "Zugriff erlaubt. Willkommen im Bunker!"
 *
 * Setze tuerVerriegelt anschließend auf false.
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Bitte wenden Sie sich an Ihren Zombie-Administrator."
 *
 * Setze tuerVerriegelt anschließend auf true.
 *
 * Gib danach den Zustand von tuerVerriegelt aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Schlüssel vorhanden, nicht infiziert, keine Zombies.
 *
 * b) Schlüssel vorhanden, infiziert, keine Zombies.
 *
 * c) Kein Schlüssel, nicht infiziert, keine Zombies.
 *
 * d) Schlüssel vorhanden, nicht infiziert, 50 Zombies.
 *
 * e) Kein Schlüssel, infiziert, 100 Zombies.
 *
 * Welche Bedingungen müssen gleichzeitig erfüllt sein?
 *
 * ------------------------------------------------------------
 * 6. DER ZOMBIE-ALARM – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Der Bunker besitzt ein Alarmsystem.
 *
 * Der Alarm soll ausgelöst werden, wenn:
 *
 * - Mehr als 10 Zombies in der Nähe sind
 * - ODER der Generator nicht aktiv ist
 * - ODER die Batterie weniger als 20 Prozent besitzt.
 *
 * Wenn mindestens eine dieser Bedingungen zutrifft:
 *
 *    "ALARM! ALARM! ALARM!"
 *    "Bitte bewahren Sie professionelle Panik."
 *
 * Andernfalls:
 *
 *    "Alles ruhig. Das ist irgendwie verdächtig."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * zombieAnzahl | generatorAktiv | batterie
 * ------------------------------------------------------------
 *      0       |      true      |    100
 *     11       |      true      |    100
 *      0       |      false     |    100
 *      0       |      true      |     10
 *     50       |      false     |      0
 *     10       |      true      |     20
 *
 * Sage jeweils voraus, ob der Alarm ausgelöst wird.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum wäre das neue Alarmsystem im Spiel schlechter?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. DER INFEKTIONSTEST – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Ein Überlebender behauptet, er sei kein Zombie.
 *
 * Seine bisherigen Aussagen:
 *
 * "Gehirne!"
 * "Gehirne!"
 * "Ich brauche dringend ein Software-Update!"
 *
 * Wenn der Überlebende NICHT infiziert ist:
 *
 *    "Mensch erkannt. Willkommen im Team!"
 *
 * Andernfalls:
 *
 *    "Zombie erkannt. HumanOS reagiert nicht mehr."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend istInfiziert aus.
 *
 * EXPERIMENT:
 *
 * Teste istInfiziert mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ------------------------------------------------------------
 * 8. ZOMBIE-TYPEN – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Nicht jeder Zombie ist gleich.
 *
 * Manche sind schnell, manche langsam und manche
 * arbeiten noch immer im IT-Support.
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * zombieTyp = "Programmierer"
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Standard":
 *
 *    "Ein gewöhnlicher Zombie. Gehirn nicht gefunden."
 *
 * Bei "Sprinter":
 *
 *    "Dieser Zombie hat offensichtlich kein Windows-Update."
 *
 * Bei "Programmierer":
 *
 *    "Der Zombie murmelt: Auf meinem Rechner funktioniert es!"
 *
 * Bei "Manager":
 *
 *    "Der Zombie möchte ein Meeting über die Apokalypse."
 *
 * Bei "Praktikant":
 *
 *    "Der Zombie hat versehentlich den Server gelöscht."
 *
 * Bei "Endboss":
 *
 *    "Der Zombie hat 20 Jahre alten Legacy-Code mitgebracht."
 *
 * Bei allen anderen Eingaben:
 *
 *    "Unbekannter Zombie-Typ. Bitte Treiber installieren."
 *
 * EXPERIMENT:
 *
 * Teste alle Zombie-Typen sowie folgende Werte:
 *
 * "programmierer"
 * "PROGRAMMIERER"
 * "Einhorn"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Was passiert, wenn du equalsIgnoreCase() verwendest?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. MONTAGMORGEN IM BUNKER – MEHRERE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Es ist Montagmorgen.
 *
 * Selbst während einer Zombie-Apokalypse bleibt
 * Montag der schlimmste Tag der Woche.
 *
 * Setze folgende Werte:
 *
 * kaffee         = 0
 * zombieAnzahl   = 50
 * batterie       = 5
 * wlanVerfuegbar = false
 *
 * Programmiere vier unabhängige if-Anweisungen.
 *
 * Wenn kein Kaffee vorhanden ist:
 *
 *    "Entwickler befindet sich im Zombie-Modus."
 *
 * Wenn mehr als 20 Zombies in der Nähe sind:
 *
 *    "Unangekündigter Besuch vor dem Bunker."
 *
 * Wenn die Batterie weniger als 10 Prozent besitzt:
 *
 *    "Bitte speichern, bevor alles dunkel wird."
 *
 * Wenn kein WLAN verfügbar ist:
 *
 *    "Google nicht erreichbar. Entwickler hilflos."
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum erscheinen bei der ersten Variante vier Meldungen?
 *
 * - Warum erscheint bei der zweiten Variante nur eine?
 *
 * - Welche Variante eignet sich besser für dieses
 *   Überwachungssystem?
 *
 * ------------------------------------------------------------
 * 10. DER KAFFEEAUTOMAT – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Wissenschaftler haben festgestellt:
 *
 * Zombies benötigen Gehirne.
 * Entwickler benötigen Kaffee.
 *
 * Der Unterschied ist erschreckend gering.
 *
 * Setze kaffee wieder auf 5.
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(kaffee--);
 * System.out.println(--kaffee);
 * System.out.println(kaffee);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * EXPERIMENT:
 *
 * Setze kaffee auf 1 und untersuche:
 *
 * if (kaffee-- > 0) {
 *     System.out.println("Kaffee verfügbar!");
 * } else {
 *     System.out.println("Entwickler.exe reagiert nicht.");
 * }
 *
 * Gib anschließend kaffee aus.
 *
 * Setze kaffee erneut auf 1 und ersetze kaffee--
 * durch --kaffee.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist der endgültige Wert von kaffee unterschiedlich?
 *
 * Teste anschließend beide Varianten mit dem Startwert 0.
 *
 * - Wird kaffee negativ?
 * - Warum wird der Wert auch dann verändert,
 *   wenn die Bedingung false ergibt?
 *
 * BONUS:
 *
 * Programmiere eine bessere Variante, bei der Kaffee
 * nur dann abgezogen wird, wenn welcher vorhanden ist.
 *
 * ------------------------------------------------------------
 * 11. BONUS – FLUCHT AUS DEM RECHENZENTRUM
 * ------------------------------------------------------------
 *
 * Die Zombies haben inzwischen das Rechenzentrum umstellt.
 *
 * Ein Fluchtfahrzeug steht bereit.
 *
 * Leider wurde dessen Software ebenfalls vom
 * Praktikanten entwickelt.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * tankFuellung       = 60
 * freieSitzplaetze   = 5
 * motorFunktioniert  = true
 * strasseFrei        = false
 * alternativRoute    = true
 *
 * Eine Flucht ist in unserem Spiel möglich, wenn:
 *
 * - Der Motor funktioniert
 * - UND mindestens 30 Prozent Tankfüllung vorhanden sind
 * - UND genügend Sitzplätze für alle Überlebenden existieren
 * - UND der Spieler nicht infiziert ist
 * - UND entweder die Straße frei ist
 *   ODER eine alternative Route existiert.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren
 * und passende Klammern.
 *
 * Wenn die Flucht möglich ist:
 *
 *    "MISSION COMPLETE!"
 *    "Die Menschheit wurde durch Java gerettet."
 *
 * Andernfalls:
 *
 *    "MISSION FAILED!"
 *    "Bitte erstellen Sie ein Support-Ticket."
 *    "Geschätzte Bearbeitungszeit: 300 Jahre."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Alle Überlebenden können fliehen.
 *
 * b) Die Flucht scheitert wegen eines fehlenden Sitzplatzes.
 *
 * c) Die Flucht gelingt trotz blockierter Straße.
 *
 * d) Die Flucht scheitert trotz vollem Tank.
 *
 * e) Die Flucht scheitert wegen einer Infektion.
 *
 * f) Die Flucht scheitert, weil beide Routen blockiert sind.
 *
 * g) Die Flucht gelingt mit genau 30 Prozent Tankfüllung.
 *
 * Überprüfe jede Situation durch einen Programmstart.
 *
 * ------------------------------------------------------------
 * 12. GEHEIMER ENDBOSS – DER JAVA-ENTWICKLER
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Überlebende!
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * bugs              = 42
 * offeneTickets     = 99
 * istFreitag        = true
 * uhrzeit           = 16
 * testsBestanden    = false
 *
 * Ein Software-Update darf in unserem Spiel veröffentlicht
 * werden, wenn:
 *
 * - Keine Bugs vorhanden sind
 * - UND alle Tests bestanden wurden
 * - UND es NICHT Freitag ab 16 Uhr ist.
 *
 * Wenn das Update veröffentlicht werden darf:
 *
 *    "Deployment erfolgreich!"
 *    "Die Menschheit bleibt vorerst menschlich."
 *
 * Andernfalls:
 *
 *    "Deployment verweigert!"
 *    "Wir hatten bereits EINE Zombie-Apokalypse!"
 *
 * Teste insbesondere folgende Situationen:
 *
 * - Freitag, 15 Uhr, keine Bugs, Tests bestanden.
 * - Freitag, 16 Uhr, keine Bugs, Tests bestanden.
 * - Montag, 16 Uhr, keine Bugs, Tests bestanden.
 * - Montag, 10 Uhr, ein Bug, Tests bestanden.
 * - Montag, 10 Uhr, keine Bugs, Tests nicht bestanden.
 *
 * Überlege, wie du das logische NICHT auf eine
 * zusammengesetzte Bedingung anwenden kannst.
 *
 * ============================================================
 * REGELN
 * ============================================================
 *
 * - Verwende keine Schleifen.
 * - Verwende noch keinen Scanner.
 * - Verwende kein switch-case.
 * - Verwende keine fest eingetragenen Entscheidungsergebnisse.
 * - Verändere die Startwerte selbstständig.
 * - Sage die Ausgaben vor dem Programmstart voraus.
 * - Teste insbesondere die Grenzwerte.
 * - Fehlermeldungen dürfen gerne noch lustiger sein.
 * - Zombies dürfen keine Administratorrechte erhalten.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Überlebensfähigkeit
 * + 20 Konserven Ravioli
 * + 10 Tassen Kaffee
 * + 1 funktionierender WLAN-Router
 * + 0 neue Support-Tickets
 *
 * Dein neuer legendärer Titel:
 *
 *              "The Last Java Developer"
 *
 * ACHIEVEMENTS:
 *
 * "The Walking Deadlock"
 * Alle Bedingungen erfolgreich programmiert.
 *
 * "Resident Java"
 * Die Bunkertür funktioniert.
 *
 * "World War Boolean"
 * Logische Operatoren gemeistert.
 *
 * "28 Bugs Later"
 * Alle eigenen Programmierfehler gefunden.
 *
 * "Left 4 Dead Code"
 * Keine unerreichbaren Fälle mehr.
 *
 * "I Am Legend... on Stack Overflow"
 * Sämtliche Bonusaufgaben abgeschlossen.
 *
 * Wer scheitert, muss den Zombies objektorientierte
 * Programmierung erklären.
 *
 * Ohne Internet.
 * Ohne Kaffee.
 * Mit dem Windows-Editor.
 *
 * ============================================================
 * MÖGE DIE JVM MIT EUCH SEIN!
 * ============================================================
 */
}
