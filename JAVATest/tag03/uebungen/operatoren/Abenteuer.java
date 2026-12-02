package tag03.uebungen.operatoren;

public class Abenteuer {
    /*
 * ============================================================
 * AUFGABE: DUNGEONS & DEVELOPERS – DIE QUEST DER OPERATOREN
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
 * Du bist ein Abenteurer im Königreich Javania.
 *
 * Der böse Drache NullPointer hat den königlichen Schatz
 * gestohlen und versteckt sich in einem gefährlichen Dungeon.
 *
 * Dein Begleiter ist ein sprechender Goblin namens Debug.
 * Leider besteht seine einzige Fähigkeit darin, dir zu sagen,
 * dass etwas nicht funktioniert, aber niemals warum.
 *
 * Bevor du dich dem Drachen stellen kannst, musst du ein
 * Kontrollsystem für dein Abenteuer programmieren.
 *
 * ------------------------------------------------------------
 * 1. DEIN CHARAKTER
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * lebensPunkte    = 100
 * mana            = 50
 * gold            = 250
 * heilTraenke     = 3
 * level           = 5
 * gegner          = 4
 *
 * hatSchwert      = true
 * hatMagie        = false
 * hatSchluessel   = true
 * istVerflucht    = false
 *
 * ------------------------------------------------------------
 * 2. CHARAKTERCHECK – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Hast du mehr als 50 Lebenspunkte?
 * b) Hast du mindestens 100 Goldstücke?
 * c) Besitzt du genau 3 Heiltränke?
 * d) Ist dein Mana ungleich 0?
 * e) Ist dein Level kleiner als 10?
 * f) Sind höchstens 5 Gegner in der Nähe?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Du hast versucht, einen Ork mit einem besonders
 * beleidigenden Kommentar zu besiegen.
 *
 * Der Ork fand das nicht lustig.
 *
 * Verändere die ursprünglichen Werte:
 *
 * lebensPunkte = 15
 * mana         = 0
 * gold         = 20
 * heilTraenke  = 0
 * level        = 10
 * gegner       = 12
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ergebnisse ändern sich?
 * - Welche Ausgaben sind jetzt true oder false?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. ABENTEUERCHECK – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) kampfbereit:
 *    Du besitzt ein Schwert UND hast mehr als 20 Lebenspunkte.
 *
 * b) zaubernMoeglich:
 *    Du beherrschst Magie UND hast mindestens 30 Mana.
 *
 * c) fluchtNotwendig:
 *    Du hast weniger als 20 Lebenspunkte ODER
 *    es befinden sich mehr als 10 Gegner in der Nähe.
 *
 * d) dungeonBetreten:
 *    Du besitzt einen Schlüssel UND bist NICHT verflucht.
 *
 * e) heilenMoeglich:
 *    Du besitzt mindestens einen Heiltrank UND
 *    hast weniger als 100 Lebenspunkte.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Ein verdächtiger Händler hat dir einen magischen Ring
 * verkauft. Laut Beschreibung besitzt er keine Nebenwirkungen.
 *
 * Seitdem sprichst du rückwärts und verwandelst dich
 * jeden Dienstag in eine Kartoffel.
 *
 * Ändere folgende Werte:
 *
 * hatSchwert   = false
 * hatMagie     = true
 * istVerflucht = true
 * lebensPunkte = 80
 * mana         = 100
 * heilTraenke  = 5
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Beantworte anschließend folgende Fragen:
 *
 * - Warum kannst du trotz 80 Lebenspunkten nicht kämpfen?
 *
 * - Warum kannst du trotz eines Schlüssels den Dungeon
 *   nicht betreten?
 *
 * - Kann eine Flucht notwendig sein, obwohl du volle
 *   Lebenspunkte besitzt?
 *
 * - Kannst du trotz 100 Mana nicht zaubern?
 *
 * Verändere die Werte selbstständig, um deine Antworten
 * durch das Programm zu überprüfen.
 *
 * ------------------------------------------------------------
 * 4. LOOT, LEVEL UND CHAOS – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Du hast eine geheime Schatzkammer entdeckt!
 *
 * Darin befinden sich Gold, Heiltränke und ein Buch mit
 * dem Titel "Java für Magier – 42. Auflage".
 *
 * Setze gold wieder auf 250,
 * heilTraenke auf 3 und level auf 5.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(gold++);
 * System.out.println(++gold);
 * System.out.println(gold);
 *
 * System.out.println(heilTraenke--);
 * System.out.println(--heilTraenke);
 * System.out.println(heilTraenke);
 *
 * System.out.println(++level);
 * System.out.println(level++);
 * System.out.println(level);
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
 * BONUS: DER ENDKAMPF GEGEN DRACHE NULLPOINTER
 * ------------------------------------------------------------
 *
 * Nach zahlreichen Nebenquests, drei fragwürdigen
 * Entscheidungen und einem Streit mit einem sprechenden
 * Kühlschrank erreichst du endlich den Endgegner.
 *
 * Erstelle eine einzige boolean-Variable namens
 * dracheBesiegbar.
 *
 * Du kannst den Drachen besiegen, wenn:
 *
 * - Du mindestens 50 Lebenspunkte besitzt
 * - UND mindestens Level 10 erreicht hast
 * - UND du NICHT verflucht bist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Du besitzt ein Schwert UND mindestens 2 Heiltränke.
 *   - Du beherrschst Magie UND hast mindestens 50 Mana.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Du besiegst den Drachen als Schwertkämpfer.
 *
 * b) Du besiegst den Drachen als Magier ohne Schwert.
 *
 * c) Du verlierst trotz 999 Lebenspunkten.
 *
 * d) Du verlierst trotz Level 100.
 *
 * e) Du besitzt weder ein Schwert noch magische Fähigkeiten
 *    und versuchst trotzdem, den Drachen zu besiegen.
 *
 * f) Du erfüllst alle Kampfbedingungen, bist aber verflucht.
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
 * Wer alles schafft, erhält folgende Belohnungen:
 *
 * + 500 Erfahrungspunkte
 * + 250 Goldstücke
 * + 10 Intelligenz
 * + 20 Debugging-Fähigkeit
 *
 * Legendärer Titel:
 *
 *           "Grandmaster of Java Operators"
 *
 * Wer scheitert, muss zurück ins Tutorial-Dorf und
 * 100 Goblins mit einer kaputten Tastatur besiegen.
 *
 * ACHIEVEMENT UNLOCKED:
 *
 * "It compiles! Therefore, I am."
 *
 * Möge die JVM mit euch sein!
 * ============================================================
 */
}
