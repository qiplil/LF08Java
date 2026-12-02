package tag03.uebungen.operatoren;

public class Tierheim {
    /*
 * ============================================================
 * AUFGABE: TIERHEIM 404 – FUTTER NOT FOUND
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
 * Du bist der neue IT-Verantwortliche im Tierheim "NullPointer".
 *
 * Der Hund Java hat das Netzwerkkabel gefressen, die Katze
 * Python sitzt auf dem Server und der Hamster Linux weigert
 * sich, sein Laufrad ohne Administratorrechte zu benutzen.
 *
 * Deine Aufgabe ist es, ein kleines Kontrollsystem für das
 * Tierheim zu programmieren, bevor das Chaos ausbricht.
 *
 * ------------------------------------------------------------
 * 1. AUSGANGSSITUATION
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * anzahlHunde      = 12
 * anzahlKatzen     = 8
 * freiePlaetze     = 5
 * futterVorrat     = 15000
 * tagesBedarf      = 4800
 * mitarbeiter      = 3
 *
 * tierarztVorOrt   = true
 * tierheimGeoeffnet = true
 * quarantäneAktiv  = false
 *
 * Alle Futterangaben sind in Gramm.
 *
 * ------------------------------------------------------------
 * 2. BESTANDSKONTROLLE – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Gibt es mehr Hunde als Katzen?
 * b) Reicht der Futtervorrat mindestens für einen Tag?
 * c) Sind genau 5 Plätze frei?
 * d) Ist die Anzahl der Mitarbeiter ungleich 0?
 * e) Leben weniger als 25 Tiere im Tierheim?
 * f) Sind höchstens 10 Katzen im Tierheim?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Über Nacht wurden weitere Tiere aufgenommen.
 * Außerdem hat Hund Java den Futterschrank geplündert.
 *
 * Verändere die ursprünglichen Werte:
 *
 * anzahlHunde  = 15
 * anzahlKatzen = 15
 * freiePlaetze = 0
 * futterVorrat = 2000
 * mitarbeiter  = 1
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ergebnisse ändern sich?
 * - Welche Ausgaben sind jetzt true oder false?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. TIERHEIM-MANAGEMENT – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) aufnahmeMoeglich:
 *    Es gibt mindestens einen freien Platz UND
 *    das Tierheim ist geöffnet.
 *
 * b) notfall:
 *    Der Futtervorrat reicht nicht für einen Tag ODER
 *    es sind weniger als 2 Mitarbeiter anwesend.
 *
 * c) vermittlungMoeglich:
 *    Das Tierheim ist geöffnet UND
 *    die Quarantäne ist NICHT aktiv.
 *
 * d) medizinischeVersorgung:
 *    Ein Tierarzt ist vor Ort UND
 *    mindestens ein Mitarbeiter ist anwesend.
 *
 * e) katzenUebernahme:
 *    Es gibt mehr Katzen als Hunde UND
 *    mehr als 10 Katzen befinden sich im Tierheim.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Katze Python hat den Tierarzt ausgesperrt.
 * Hamster Linux hat währenddessen die Quarantäne aktiviert.
 *
 * Ändere folgende Werte:
 *
 * tierarztVorOrt    = false
 * tierheimGeoeffnet = false
 * quarantäneAktiv   = true
 * freiePlaetze      = 10
 * futterVorrat      = 50000
 * mitarbeiter       = 5
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Beantworte anschließend folgende Fragen:
 *
 * - Warum können trotz 10 freier Plätze keine neuen Tiere
 *   aufgenommen werden?
 *
 * - Kann ein Notfall bestehen, obwohl genug Futter da ist?
 *   Verändere die Werte so, dass dieser Fall eintritt.
 *
 * - Wie kannst du erreichen, dass eine Vermittlung wieder
 *   möglich ist?
 *
 * ------------------------------------------------------------
 * 4. TIERISCHES CHAOS – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Ein neuer Tag beginnt im Tierheim.
 *
 * Hunde werden aufgenommen, Katzen werden vermittelt
 * und niemand weiß, warum der Hamster plötzlich WLAN hat.
 *
 * Setze anzahlHunde wieder auf 12,
 * anzahlKatzen auf 8 und freiePlaetze auf 5.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(anzahlHunde++);
 * System.out.println(++anzahlHunde);
 * System.out.println(anzahlHunde);
 *
 * System.out.println(anzahlKatzen--);
 * System.out.println(--anzahlKatzen);
 * System.out.println(anzahlKatzen);
 *
 * System.out.println(--freiePlaetze);
 * System.out.println(freiePlaetze++);
 * System.out.println(freiePlaetze);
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
 * BONUS: DER PERFEKTE TIERHEIM-TAG
 * ------------------------------------------------------------
 *
 * Erstelle eine einzige boolean-Variable namens
 * perfekterTag.
 *
 * Ein perfekter Tag liegt vor, wenn:
 *
 * - Genug Futter für mindestens einen Tag vorhanden ist
 * - UND mindestens 2 Mitarbeiter anwesend sind
 * - UND das Tierheim geöffnet ist
 * - UND die Quarantäne NICHT aktiv ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Ein Tierarzt ist vor Ort.
 *   - Es sind mindestens 5 Mitarbeiter anwesend.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Werte so, dass folgende Situationen
 * entstehen:
 *
 * a) Ein perfekter Tag.
 * b) Kein perfekter Tag wegen Futtermangel.
 * c) Ein perfekter Tag ohne anwesenden Tierarzt.
 * d) Kein perfekter Tag trotz 100 Mitarbeitern.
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
 *            "Certified Senior Animal Developer"
 *
 * Wer scheitert, muss den Serverkäfig sauber machen
 * und Hamster Linux erklären, warum er keine Root-Rechte
 * bekommt.
 *
 * Viel Erfolg! Möge die JVM mit euch sein.
 * ============================================================
 */
}
