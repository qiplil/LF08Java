package tag03.uebungen.operatoren;

public class JapanischesKraftwerk {
    /*
 * ============================================================
 * AUFGABE: JAPANISCHES KERNKRAFTWERK – REACTOR.EXE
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
 * Willkommen im fiktiven japanischen Kernkraftwerk
 * "Java no Chikara" – Die Kraft von Java!
 *
 * Du bist der neue Softwareentwickler im Kontrollraum.
 *
 * Dein Vorgänger hat sämtliche Fehlermeldungen ignoriert,
 * weil sein Programm auf seinem Rechner funktioniert hat.
 *
 * Der leitende Ingenieur Tanaka-san ist verzweifelt.
 * Der Praktikant hat das Kontrollsystem auf Japanisch
 * umgestellt und der Kaffeeautomat wirft Exceptions.
 *
 * Außerdem wurde vor der Küste Godzilla gesichtet.
 * Laut Management ist das nicht Teil deiner Stellenbeschreibung.
 *
 * Deine Aufgabe ist es, ein vereinfachtes Kontrollsystem
 * für eine fiktive Kraftwerkssimulation zu programmieren.
 *
 * Alle Werte und Bedingungen sind frei erfunden und
 * entsprechen keinen realen technischen Betriebsgrenzen.
 *
 * ------------------------------------------------------------
 * 1. DEIN KONTROLLRAUM
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * energiePunkte       = 80
 * kuehlPunkte         = 90
 * mitarbeiter         = 12
 * warnmeldungen       = 0
 * wartungsTickets     = 5
 * kaffeeTassen        = 8
 *
 * systemOnline        = true
 * wartungAktiv        = false
 * notfallModus        = false
 * godzillaGesichtet   = false
 *
 * ------------------------------------------------------------
 * 2. SYSTEMDIAGNOSE – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Sind mehr als 50 Energiepunkte vorhanden?
 * b) Sind mindestens 80 Kühlpunkte vorhanden?
 * c) Sind genau 12 Mitarbeiter anwesend?
 * d) Ist die Anzahl der Warnmeldungen ungleich 0?
 * e) Gibt es weniger als 10 Wartungstickets?
 * f) Sind höchstens 10 Tassen Kaffee vorhanden?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Der Praktikant hat ein Windows-Update gestartet.
 * Während der Arbeitszeit. Ohne Rücksprache.
 *
 * Tanaka-san hat aufgehört zu lächeln.
 *
 * Verändere die ursprünglichen Werte:
 *
 * energiePunkte   = 20
 * kuehlPunkte     = 50
 * mitarbeiter     = 3
 * warnmeldungen   = 15
 * wartungsTickets = 42
 * kaffeeTassen    = 0
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ergebnisse ändern sich?
 * - Welche Ausgaben sind jetzt true oder false?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. KONTROLLRAUM – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) simulationBereit:
 *    Das System ist online UND die Wartung ist NICHT aktiv.
 *
 * b) technikerBenoetigt:
 *    Es gibt mehr als 5 Warnmeldungen ODER
 *    mehr als 10 Wartungstickets.
 *
 * c) personalVerfuegbar:
 *    Es sind mindestens 5 Mitarbeiter anwesend UND
 *    der Notfallmodus ist NICHT aktiv.
 *
 * d) kaffeePauseMoeglich:
 *    Es gibt mindestens eine Tasse Kaffee UND
 *    mindestens einen Mitarbeiter.
 *
 * e) godzillaAlarm:
 *    Godzilla wurde gesichtet ODER
 *    der Notfallmodus ist aktiv.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Godzilla wurde tatsächlich gesichtet!
 *
 * Allerdings interessiert er sich hauptsächlich für
 * den Getränkeautomaten vor dem Kraftwerk.
 *
 * Gleichzeitig hat Tanaka-san neuen Kaffee bestellt.
 *
 * Ändere folgende Werte:
 *
 * systemOnline      = true
 * wartungAktiv      = true
 * notfallModus      = true
 * godzillaGesichtet = true
 * mitarbeiter       = 20
 * kaffeeTassen      = 99
 * warnmeldungen     = 0
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Beantworte anschließend folgende Fragen:
 *
 * - Warum ist die Simulation trotz eines aktiven
 *   Systems nicht bereit?
 *
 * - Warum werden trotz 0 Warnmeldungen Techniker benötigt?
 *
 * - Kann der Godzilla-Alarm aktiv sein, obwohl Godzilla
 *   überhaupt nicht gesichtet wurde?
 *
 * - Kann eine Kaffeepause trotz 99 Tassen Kaffee
 *   unmöglich sein?
 *
 * Verändere die Werte selbstständig, um deine Antworten
 * durch das Programm zu überprüfen.
 *
 * ------------------------------------------------------------
 * 4. SCHICHTWECHSEL – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Die Nachtschicht beginnt.
 *
 * Mitarbeiter kommen und gehen, Wartungstickets werden
 * bearbeitet und der Kaffeevorrat schrumpft schneller
 * als die Motivation eines Entwicklers am Montagmorgen.
 *
 * Setze mitarbeiter wieder auf 12,
 * wartungsTickets auf 5 und kaffeeTassen auf 8.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(mitarbeiter++);
 * System.out.println(++mitarbeiter);
 * System.out.println(mitarbeiter);
 *
 * System.out.println(wartungsTickets--);
 * System.out.println(--wartungsTickets);
 * System.out.println(wartungsTickets);
 *
 * System.out.println(--kaffeeTassen);
 * System.out.println(kaffeeTassen--);
 * System.out.println(kaffeeTassen);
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
 * - Warum unterscheiden sich manche Zwischenausgaben?
 *
 * Teste das Ganze anschließend mit selbst gewählten
 * Startwerten.
 *
 * EXTRA-EXPERIMENT:
 *
 * Setze warnmeldungen auf 4 und untersuche:
 *
 * boolean warnung1 = ++warnmeldungen >= 5;
 *
 * Setze warnmeldungen erneut auf 4 und untersuche:
 *
 * boolean warnung2 = warnmeldungen++ >= 5;
 *
 * Gib jeweils das boolean-Ergebnis und die Anzahl
 * der Warnmeldungen aus.
 *
 * Warum unterscheiden sich die boolean-Ergebnisse,
 * obwohl die Anzahl der Warnmeldungen anschließend
 * identisch ist?
 *
 * Tanaka-san möchte eine schriftliche Erklärung.
 * Auf Japanisch. Handschriftlich. Dreifach.
 *
 * ------------------------------------------------------------
 * BONUS: MISSION – TANAKA-SAN ZUFRIEDENSTELLEN
 * ------------------------------------------------------------
 *
 * Nach zahlreichen Meetings, 42 Fehlermeldungen und
 * einem unangekündigten Besuch von Godzilla soll endlich
 * die tägliche Softwareprüfung abgeschlossen werden.
 *
 * Erstelle eine einzige boolean-Variable namens
 * softwarePruefungBestanden.
 *
 * Die Softwareprüfung ist bestanden, wenn:
 *
 * - Das System online ist
 * - UND keine Warnmeldungen vorhanden sind
 * - UND die Wartung NICHT aktiv ist
 * - UND der Notfallmodus NICHT aktiv ist
 * - UND Godzilla NICHT gesichtet wurde
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Mindestens 10 Mitarbeiter sind anwesend.
 *   - Mindestens 5 Mitarbeiter sind anwesend UND
 *     es gibt keine offenen Wartungstickets.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Die Softwareprüfung ist bestanden.
 *
 * b) Die Softwareprüfung ist mit nur 5 Mitarbeitern
 *    bestanden.
 *
 * c) Die Softwareprüfung scheitert trotz 100 Mitarbeitern.
 *
 * d) Die Softwareprüfung scheitert wegen einer einzigen
 *    Warnmeldung.
 *
 * e) Alle Voraussetzungen sind erfüllt, aber Godzilla
 *    steht plötzlich auf dem Parkplatz.
 *
 * f) Es gibt 999 Tassen Kaffee, aber das System ist offline.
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
 * - Godzilla bekommt keine Administratorrechte.
 *
 * ------------------------------------------------------------
 * BELOHNUNGEN:
 * ------------------------------------------------------------
 *
 * + 5000 Erfahrungspunkte
 * + 10000 Yen
 * + 50 Portionen Ramen
 * + 100 Debugging-Fähigkeit
 * + 1 respektvolles Nicken von Tanaka-san
 * + 1 funktionierender Kaffeeautomat
 *
 * Dein neuer legendärer Titel:
 *
 *              "Nuclear Java Samurai"
 *
 * Wer scheitert, muss sämtliche Fehlermeldungen ausdrucken,
 * den Kaffeeautomaten debuggen und Godzilla erklären,
 * warum Java nicht dasselbe wie JavaScript ist.
 *
 * ACHIEVEMENT UNLOCKED:
 *
 *              "Boolean no Jutsu!"
 *
 * Tanaka-san beim erfolgreichen Kompilieren:
 *
 *              "Sugoi! Keine Exceptions!"
 *
 * Godzilla beim Anblick von JavaScript:
 *
 *              "SKREEEEONK!"
 *
 * Möge die JVM mit euch sein!
 * ============================================================
 */
}
