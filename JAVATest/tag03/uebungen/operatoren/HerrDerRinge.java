package tag03.uebungen.operatoren;

public class HerrDerRinge {
    /*
 * ============================================================
 * AUFGABE: DER HERR DER RINGE – DIE GEFÄHRTEN DER JVM
 * ============================================================
 *
 * Bearbeitungszeit: ca. 10 Minuten
 *
 * Themen:
 * - Vergleichsoperatoren (==, !=, >, <, >=, <=)
 * - Logische Operatoren (&&, ||, !)
 * - Präfix und Postfix (++ und --)
 *
 * STORY:
 *
 * Ein Ring, sie zu knechten,
 * sie alle zu finden,
 * ins Dunkel zu treiben
 * und ewig an Java zu binden.
 *
 * Gandalf hat dich damit beauftragt, den Einen Ring
 * zum Schicksalsberg nach Mordor zu bringen.
 *
 * Leider hat Frodo seinen Orientierungssinn verloren,
 * Gimli zählt nur noch besiegte Orks und Legolas behauptet,
 * dass sein Code niemals Fehler enthält.
 *
 * Sauron hat inzwischen sämtliche Administratorrechte
 * in Mittelerde übernommen.
 *
 * Deine Aufgabe ist es, ein Kontrollsystem für die
 * Gemeinschaft des Rings zu programmieren.
 *
 * ------------------------------------------------------------
 * 1. DAS INVENTAR DER GEFÄHRTEN
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * lebensPunkte    = 100
 * gefaehrten      = 9
 * orkAnzahl       = 5
 * lembasBrote     = 10
 * pfeile          = 20
 * entfernung      = 150
 * willenskraft    = 80
 *
 * hatRing         = true
 * gandalfDabei    = true
 * hatSchwert      = true
 * wurdeEntdeckt   = false
 *
 * Die Entfernung zum Schicksalsberg wird in Kilometern
 * angegeben.
 *
 * ------------------------------------------------------------
 * 2. MITTELERDE-SCAN – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Hat Frodo mehr als 50 Lebenspunkte?
 * b) Sind mindestens 5 Gefährten dabei?
 * c) Besteht die Gemeinschaft aus genau 9 Gefährten?
 * d) Ist die Anzahl der Lembas-Brote ungleich 0?
 * e) Gibt es weniger Orks als Pfeile?
 * f) Beträgt die Entfernung höchstens 200 Kilometer?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Pippin hat in Moria einen Stein in einen Brunnen geworfen.
 *
 * Gandalf ist begeistert. Also ungefähr so begeistert
 * wie ein Entwickler bei einem Produktionsausfall.
 *
 * Verändere die ursprünglichen Werte:
 *
 * lebensPunkte = 30
 * gefaehrten   = 4
 * orkAnzahl    = 50
 * lembasBrote  = 0
 * pfeile       = 3
 * entfernung   = 250
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ergebnisse ändern sich?
 * - Welche Ausgaben sind jetzt true oder false?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. DIE REISE NACH MORDOR – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) kampfbereit:
 *    Frodo besitzt ein Schwert UND hat mehr als
 *    20 Lebenspunkte.
 *
 * b) fluchtNotwendig:
 *    Es gibt mehr als 20 Orks ODER Frodo hat weniger
 *    als 20 Lebenspunkte.
 *
 * c) unentdecktReisen:
 *    Frodo besitzt den Ring UND wurde NICHT entdeckt.
 *
 * d) zweitesFruehstueck:
 *    Es gibt mindestens 2 Lembas-Brote UND
 *    mindestens einen Gefährten.
 *
 * e) moriaBetreten:
 *    Gandalf ist dabei UND es sind mindestens
 *    5 Gefährten anwesend.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Gollum hat den Ring gestohlen, Gandalf ist verschwunden
 * und Sam hat einen geheimen Vorrat Lembas gefunden.
 *
 * Immerhin gibt es jetzt ein zweites Frühstück.
 * Prioritäten sind wichtig!
 *
 * Ändere folgende Werte:
 *
 * hatRing       = false
 * gandalfDabei  = false
 * wurdeEntdeckt = true
 * lebensPunkte  = 100
 * lembasBrote   = 99
 * gefaehrten    = 9
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Beantworte anschließend folgende Fragen:
 *
 * - Warum kann Frodo trotz voller Lebenspunkte
 *   zur Flucht gezwungen sein?
 *
 * - Warum kann die Gemeinschaft trotz 9 Gefährten
 *   laut deinem Kontrollsystem Moria nicht betreten?
 *
 * - Kann ein zweites Frühstück trotz 99 Lembas-Broten
 *   unmöglich sein?
 *
 * - Welche Werte musst du verändern, damit alle fünf
 *   boolean-Variablen gleichzeitig true ergeben?
 *
 * Überprüfe deine Antworten durch eigene Wertänderungen.
 *
 * ------------------------------------------------------------
 * 4. DIE SCHLACHT UM HELMS KLAMM – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Legolas und Gimli veranstalten einen Wettbewerb.
 *
 * Wer mehr Orks besiegt, gewinnt.
 *
 * Leider verwenden beide unterschiedliche Operatoren
 * für ihre Zähler und streiten sich deshalb ständig.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * legolasPunkte = 40
 * gimliPunkte   = 40
 *
 * Setze außerdem pfeile wieder auf 20.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(legolasPunkte++);
 * System.out.println(++legolasPunkte);
 * System.out.println(legolasPunkte);
 *
 * System.out.println(++gimliPunkte);
 * System.out.println(gimliPunkte++);
 * System.out.println(gimliPunkte);
 *
 * System.out.println(pfeile--);
 * System.out.println(--pfeile);
 * System.out.println(pfeile);
 *
 * WICHTIG:
 *
 * Schreibe zuerst deine vermuteten Ausgaben als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm!
 *
 * EXPERIMENT:
 *
 * Tausche alle Präfix-Operatoren gegen Postfix-Operatoren
 * und alle Postfix-Operatoren gegen Präfix-Operatoren aus.
 *
 * - Welche Ausgaben verändern sich?
 * - Verändern sich die jeweiligen Endwerte?
 * - Hat Legolas am Ende mehr Punkte als Gimli?
 * - Warum unterscheiden sich manche Zwischenausgaben?
 *
 * Teste das Ganze anschließend mit selbst gewählten
 * Startwerten.
 *
 * EXTRA-EXPERIMENT:
 *
 * Setze legolasPunkte auf 40 und untersuche:
 *
 * boolean rekord = ++legolasPunkte > 40;
 *
 * Setze legolasPunkte erneut auf 40 und untersuche:
 *
 * boolean rekord2 = legolasPunkte++ > 40;
 *
 * Gib jeweils das boolean-Ergebnis und den Punktestand aus.
 *
 * Warum unterscheiden sich die boolean-Ergebnisse,
 * obwohl der endgültige Punktestand identisch ist?
 *
 * Gimli verlangt eine unabhängige Untersuchung.
 *
 * ------------------------------------------------------------
 * BONUS: EIN RING, SIE ALLE ZU DEBUGGEN
 * ------------------------------------------------------------
 *
 * Nach einer langen Reise erreichst du den Schicksalsberg.
 *
 * Gollum murmelt etwas von seinem Schatz, Sam hält eine
 * motivierende Rede und Sauron versucht verzweifelt,
 * seine Firewall zu reparieren.
 *
 * Erstelle eine einzige boolean-Variable namens
 * ringVernichtbar.
 *
 * Der Ring kann in unserem Kontrollsystem vernichtet
 * werden, wenn:
 *
 * - Frodo mehr als 0 Lebenspunkte besitzt
 * - UND Frodo den Ring besitzt
 * - UND die Entfernung zum Schicksalsberg genau 0 ist
 * - UND Frodo NICHT entdeckt wurde
 * - UND seine Willenskraft mindestens 50 beträgt
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Gandalf ist dabei.
 *   - Mindestens ein Gefährte ist dabei UND
 *     mindestens ein Lembas-Brot ist vorhanden.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Der Ring kann vernichtet werden.
 *
 * b) Der Ring kann ohne Gandalf vernichtet werden.
 *
 * c) Frodo scheitert trotz 999 Lembas-Broten.
 *
 * d) Frodo erreicht den Schicksalsberg, hat aber
 *    den Ring vergessen.
 *
 * e) Frodo erfüllt alle Voraussetzungen, besitzt aber
 *    nur 49 Willenskraftpunkte.
 *
 * f) Frodo steht am Schicksalsberg, besitzt den Ring
 *    und hat 100 Lebenspunkte, wurde aber entdeckt.
 *
 * Überprüfe jede Situation durch einen Programmstart.
 *
 * ------------------------------------------------------------
 * REGELN:
 * ------------------------------------------------------------
 *
 * - Kein if-else
 * - Keine Schleifen
 * - Keine fest eingetragenen true/false-Ergebnisse
 * - Die Ergebnisse müssen durch Operatoren berechnet werden.
 * - Verändere die Werte und überprüfe deine Vermutungen.
 * - Erst nachdenken, dann ausführen!
 *
 * ------------------------------------------------------------
 * BELOHNUNGEN:
 * ------------------------------------------------------------
 *
 * + 5000 Erfahrungspunkte
 * + 100 Mithril
 * + 10 Lembas-Brote
 * + 50 Willenskraft
 * + 100 Debugging-Fähigkeit
 * + 1 zweites Frühstück
 *
 * Dein neuer legendärer Titel:
 *
 *              "Lord of the Java Operators"
 *
 * Wer scheitert, muss zu Fuß nach Mordor laufen,
 * sämtliche Orks einzeln zählen und anschließend
 * Saurons undokumentierten Legacy-Code refaktorieren.
 *
 * ACHIEVEMENT UNLOCKED:
 *
 * "One does not simply walk into a NullPointerException."
 *
 * Gandalf beim Compilerfehler:
 *
 *              "YOU SHALL NOT COMPILE!"
 *
 * Gollum beim erfolgreichen Programmstart:
 *
 *              "Mein Schaaatz... mein Quellcode!"
 *
 * Möge die JVM über Mittelerde wachen!
 * ============================================================
 */
}
