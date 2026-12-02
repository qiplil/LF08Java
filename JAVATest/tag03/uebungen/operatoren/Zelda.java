package tag03.uebungen.operatoren;

public class Zelda {
    /*
 * ============================================================
 * AUFGABE: THE LEGEND OF ZELDA – BREATH OF THE JAVA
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
 * Hyrule ist mal wieder in Gefahr!
 *
 * Zelda wartet auf ihre Rettung, Ganondorf plant die
 * Weltherrschaft und Link verbringt seine Zeit damit,
 * sämtliche Töpfe im Königreich zu zerstören.
 *
 * Leider hat das Master-Schwert einen Softwarefehler.
 * Beim Start erscheint eine NullPointerException.
 *
 * Deine Aufgabe ist es, ein Kontrollsystem für Links
 * Abenteuer zu programmieren, damit er endlich Zelda
 * retten kann, anstatt 200 Stunden Nebenquests zu machen.
 *
 * ------------------------------------------------------------
 * 1. LINKS INVENTAR
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * herzen            = 8
 * maximaleHerzen    = 13
 * rubine            = 250
 * pfeile            = 10
 * ausdauer          = 80
 * gegner            = 4
 *
 * hatMasterSchwert  = false
 * hatSchild         = true
 * hatSchluessel     = true
 * istVergiftet      = false
 *
 * ------------------------------------------------------------
 * 2. INVENTARCHECK – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Hat Link mehr als 5 Herzen?
 * b) Hat Link mindestens 100 Rubine?
 * c) Hat Link genau 10 Pfeile?
 * d) Ist seine Ausdauer ungleich 0?
 * e) Hat Link weniger als seine maximalen Herzen?
 * f) Sind höchstens 5 Gegner in der Nähe?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Link wollte einen Leunen mit einem Holzlöffel besiegen.
 * Das hat überraschenderweise nicht funktioniert.
 *
 * Verändere die ursprünglichen Werte:
 *
 * herzen   = 2
 * rubine   = 50
 * pfeile   = 0
 * ausdauer = 0
 * gegner   = 8
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ergebnisse ändern sich?
 * - Welche Ausgaben sind jetzt true oder false?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. ABENTEUERMODUS – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) kampfbereit:
 *    Link hat ein Master-Schwert UND einen Schild.
 *
 * b) fluchtNotwendig:
 *    Link hat weniger als 3 Herzen ODER
 *    es befinden sich mehr als 5 Gegner in der Nähe.
 *
 * c) dungeonBetreten:
 *    Link hat einen Schlüssel UND ist NICHT vergiftet.
 *
 * d) einkaufenMoeglich:
 *    Link hat mindestens 100 Rubine UND
 *    mehr als 0 Herzen.
 *
 * e) fernkampfMoeglich:
 *    Link hat mindestens einen Pfeil UND
 *    mehr als 20 Ausdauerpunkte.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Link hat endlich das Master-Schwert gefunden.
 * Leider hat er anschließend einen verdächtigen Pilz
 * gegessen. Das war keine gute Idee.
 *
 * Ändere folgende Werte:
 *
 * hatMasterSchwert = true
 * hatSchild        = false
 * istVergiftet     = true
 * herzen           = 10
 * rubine           = 999
 * pfeile           = 30
 * ausdauer         = 100
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Beantworte anschließend folgende Fragen:
 *
 * - Warum ist Link trotz Master-Schwert nicht kampfbereit?
 *
 * - Warum kann Link trotz eines Schlüssels den Dungeon
 *   nicht betreten?
 *
 * - Kann eine Flucht notwendig sein, obwohl Link alle
 *   Herzen besitzt? Verändere die Werte entsprechend.
 *
 * - Welche Werte musst du verändern, damit alle fünf
 *   Bedingungen gleichzeitig true ergeben?
 *
 * ------------------------------------------------------------
 * 4. LINK GEHT AUF LOOT-TOUR – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Link hat ein Dorf entdeckt.
 *
 * Statt Zelda zu retten, zerstört er sämtliche Töpfe,
 * sammelt Rubine und verschießt Pfeile auf einen Baum.
 *
 * Setze rubine wieder auf 250,
 * pfeile auf 10 und herzen auf 8.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(rubine++);
 * System.out.println(++rubine);
 * System.out.println(rubine);
 *
 * System.out.println(pfeile--);
 * System.out.println(--pfeile);
 * System.out.println(pfeile);
 *
 * System.out.println(--herzen);
 * System.out.println(herzen++);
 * System.out.println(herzen);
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
 * - Warum ist das so?
 *
 * Teste das Ganze anschließend mit selbst gewählten
 * Startwerten.
 *
 * ------------------------------------------------------------
 * BONUS: DER ENDKAMPF GEGEN GANONDORF
 * ------------------------------------------------------------
 *
 * Nach 200 Stunden Angeln, Kochen und Töpfezerstören
 * erinnert sich Link endlich an seine Hauptquest.
 *
 * Erstelle eine einzige boolean-Variable namens
 * ganondorfBesiegbar.
 *
 * Link kann Ganondorf besiegen, wenn:
 *
 * - Er mindestens 10 Herzen besitzt
 * - UND er das Master-Schwert besitzt
 * - UND er NICHT vergiftet ist
 * - UND er mindestens 50 Ausdauerpunkte besitzt
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Er besitzt einen Schild.
 *   - Er besitzt mindestens 20 Pfeile.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Werte so, dass folgende Situationen
 * entstehen:
 *
 * a) Link kann Ganondorf besiegen.
 *
 * b) Link verliert wegen zu weniger Herzen.
 *
 * c) Link kann Ganondorf ohne Schild besiegen.
 *
 * d) Link verliert trotz 999 Pfeilen.
 *
 * e) Link besitzt alle notwendigen Gegenstände,
 *    verliert aber wegen eines verdächtigen Pilzes.
 *
 * ------------------------------------------------------------
 * REGELN:
 * ------------------------------------------------------------
 *
 * - Kein if-else
 * - Keine Schleifen
 * - Keine fest eingetragenen true/false-Ergebnisse
 * - Die Ergebnisse müssen durch Operatoren berechnet werden.
 * - Erst nachdenken, dann ausführen!
 *
 * Wer alles schafft, erhält den inoffiziellen Titel:
 *
 *              "Hero of Java – Master of Operators"
 *
 * Wer scheitert, muss alle 900 Krog-Samen sammeln
 * und anschließend Ganondorfs Legacy-Code debuggen.
 *
 * Möge das Triforce der Programmierung mit euch sein:
 *
 *                    /\
 *                   /__\
 *                  /\  /\
 *                 /__\/__\
 *
 *             Logik – Wissen – Koffein
 *
 * ============================================================
 */
}
