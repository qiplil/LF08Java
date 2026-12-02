package tag03.uebungen.operatoren;

public class HarryPotter {
    /*
 * ============================================================
 * AUFGABE: HARRY POTTER UND DER STEIN DER OPERATOREN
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
 * Willkommen in Hogwarts, der Schule für Hexerei,
 * Zauberei und objektorientierte Programmierung!
 *
 * Professor Dumbledore hat beschlossen, dass Zauberer
 * heutzutage auch Java beherrschen müssen.
 *
 * Hermine hat bereits die gesamte Java-Dokumentation gelesen,
 * Ron versucht seinen Computer mit Wingardium Leviosa
 * zu reparieren und Harry hat seinen Quellcode verloren.
 *
 * Voldemort hat inzwischen sieben Horkruxe erstellt.
 * Einer davon ist vermutlich eine schlecht dokumentierte
 * Java-Klasse.
 *
 * Deine Aufgabe ist es, ein magisches Kontrollsystem
 * für Hogwarts zu programmieren.
 *
 * ------------------------------------------------------------
 * 1. DEIN MAGISCHES INVENTAR
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * lebensPunkte      = 100
 * magiePunkte       = 80
 * hausPunkte        = 150
 * zauberTraenke     = 5
 * schulJahr         = 4
 * horkruxe          = 7
 *
 * hatZauberstab     = true
 * kenntPatronus     = false
 * istVerflucht      = false
 * tarnUmhang        = true
 *
 * ------------------------------------------------------------
 * 2. MAGISCHE BESTANDSKONTROLLE – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Hast du mehr als 50 Lebenspunkte?
 * b) Hast du mindestens 50 Magiepunkte?
 * c) Besitzt dein Haus genau 150 Hauspunkte?
 * d) Ist die Anzahl deiner Zaubertränke ungleich 0?
 * e) Befindest du dich in einem Schuljahr unter 7?
 * f) Existieren höchstens 7 Horkruxe?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Du hast versucht, Snape mit einem Zauberspruch
 * zum Lächeln zu bringen.
 *
 * Das Experiment ist katastrophal gescheitert.
 *
 * Verändere die ursprünglichen Werte:
 *
 * lebensPunkte  = 15
 * magiePunkte   = 10
 * hausPunkte    = 0
 * zauberTraenke = 0
 * schulJahr     = 7
 * horkruxe      = 8
 *
 * Offenbar hat Voldemort ein Backup angelegt.
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ergebnisse ändern sich?
 * - Welche Ausgaben sind jetzt true oder false?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. ZAUBERUNTERRICHT – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) zaubernMoeglich:
 *    Du besitzt einen Zauberstab UND hast mindestens
 *    20 Magiepunkte.
 *
 * b) krankenFluegelNoetig:
 *    Du hast weniger als 20 Lebenspunkte ODER
 *    du bist verflucht.
 *
 * c) patronusMoeglich:
 *    Du beherrschst den Patronus-Zauber UND
 *    hast mindestens 50 Magiepunkte.
 *
 * d) heimlichSchleichen:
 *    Du besitzt einen Tarnumhang UND bist NICHT verflucht.
 *
 * e) hausPokalMoeglich:
 *    Dein Haus besitzt mindestens 200 Hauspunkte UND
 *    du befindest dich mindestens im dritten Schuljahr.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Neville hat versehentlich einen Zaubertrank gebraut,
 * der sämtliche Zauberstäbe in Bananen verwandelt.
 *
 * Gleichzeitig hat Dumbledore Gryffindor spontan
 * 500 Hauspunkte geschenkt. Einfach aus Tradition.
 *
 * Ändere folgende Werte:
 *
 * hatZauberstab = false
 * kenntPatronus = true
 * istVerflucht  = true
 * magiePunkte   = 100
 * lebensPunkte  = 100
 * hausPunkte    = 500
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Beantworte anschließend folgende Fragen:
 *
 * - Warum kannst du trotz 100 Magiepunkten nicht zaubern?
 *
 * - Warum musst du trotz voller Lebenspunkte
 *   in den Krankenflügel?
 *
 * - Warum kannst du trotz Tarnumhang nicht heimlich
 *   durch Hogwarts schleichen?
 *
 * - Kannst du den Patronus-Zauber beherrschen,
 *   ohne ihn einsetzen zu können?
 *
 * Verändere die Werte selbstständig, um deine Antworten
 * durch das Programm zu überprüfen.
 *
 * ------------------------------------------------------------
 * 4. GRYFFINDOR GEGEN SLYTHERIN – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Professor McGonagall und Professor Snape streiten sich
 * über die Vergabe von Hauspunkten.
 *
 * Beide behaupten, dass ihre Berechnungen korrekt sind.
 * Leider kennt keiner den Unterschied zwischen Präfix
 * und Postfix.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * gryffindorPunkte = 100
 * slytherinPunkte  = 100
 *
 * Setze außerdem zauberTraenke wieder auf 5.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(gryffindorPunkte++);
 * System.out.println(++gryffindorPunkte);
 * System.out.println(gryffindorPunkte);
 *
 * System.out.println(++slytherinPunkte);
 * System.out.println(slytherinPunkte++);
 * System.out.println(slytherinPunkte);
 *
 * System.out.println(zauberTraenke--);
 * System.out.println(--zauberTraenke);
 * System.out.println(zauberTraenke);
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
 * - Welches Haus besitzt am Ende mehr Punkte?
 * - Warum unterscheiden sich manche Zwischenausgaben?
 *
 * Teste das Ganze anschließend mit selbst gewählten
 * Startwerten.
 *
 * EXTRA-EXPERIMENT:
 *
 * Setze hausPunkte auf 199 und untersuche:
 *
 * boolean hausPokal1 = ++hausPunkte >= 200;
 *
 * Setze hausPunkte erneut auf 199 und untersuche:
 *
 * boolean hausPokal2 = hausPunkte++ >= 200;
 *
 * Gib jeweils das boolean-Ergebnis und die Hauspunkte aus.
 *
 * Warum unterscheiden sich die boolean-Ergebnisse,
 * obwohl die endgültigen Hauspunkte identisch sind?
 *
 * Snape vermutet Betrug und zieht Gryffindor 50 Punkte ab.
 *
 * ------------------------------------------------------------
 * BONUS: DER ENDKAMPF GEGEN VOLDEMORT
 * ------------------------------------------------------------
 *
 * Nach sieben Schuljahren, zahlreichen Regelverstößen
 * und ungefähr 400 Stunden Nachsitzen erreichst du
 * endlich den Endkampf gegen Voldemort.
 *
 * Erstelle eine einzige boolean-Variable namens
 * voldemortBesiegbar.
 *
 * Voldemort kann in unserem Kontrollsystem besiegt werden,
 * wenn:
 *
 * - Du mindestens 50 Lebenspunkte besitzt
 * - UND du einen Zauberstab besitzt
 * - UND keine Horkruxe mehr existieren
 * - UND du NICHT verflucht bist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Du besitzt mindestens 80 Magiepunkte.
 *   - Du beherrschst den Patronus-Zauber UND
 *     besitzt mindestens 3 Zaubertränke.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Voldemort kann besiegt werden.
 *
 * b) Voldemort kann trotz nur 20 Magiepunkten
 *    besiegt werden.
 *
 * c) Du verlierst trotz 999 Magiepunkten.
 *
 * d) Du erfüllst alle Voraussetzungen, aber es existiert
 *    noch genau ein Horkrux.
 *
 * e) Du besitzt sämtliche notwendigen Gegenstände,
 *    bist aber verflucht.
 *
 * f) Du hast deinen Zauberstab vergessen und versuchst,
 *    Voldemort mit einem USB-Stick zu besiegen.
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
 * + 500 Hauspunkte
 * + 100 Galleonen
 * + 50 Magiepunkte
 * + 100 Debugging-Fähigkeit
 * + 1 Packung Bertie Botts Bohnen
 *
 * Dein neuer legendärer Titel:
 *
 *              "Master of Java and Wizardry"
 *
 * Wer scheitert, muss bei Snape nachsitzen,
 * sämtliche Zaubertränke alphabetisch sortieren
 * und Voldemorts Legacy-Code dokumentieren.
 *
 * ACHIEVEMENT UNLOCKED:
 *
 *              "Expecto Booleanum!"
 *
 * Weitere nützliche Zaubersprüche:
 *
 * - Accio Variable!
 * - Expelliarmus Exception!
 * - Wingardium Incrementosa!
 * - Avada NullPointer!
 * - Reparo Syntax!
 *
 * Hermine:
 * "Es heißt Postfix, nicht Postfiiix!"
 *
 * Dumbledore:
 * "100 Punkte für Gryffindor, weil der Code kompiliert!"
 *
 * Snape:
 * "Minus 200 Punkte für fehlende Kommentare."
 *
 * Möge die JVM mit euch sein!
 * ============================================================
 */
}
