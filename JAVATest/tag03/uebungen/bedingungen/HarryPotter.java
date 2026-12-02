package tag03.uebungen.bedingungen;

public class HarryPotter {
    /*
 * ============================================================
 * AUFGABE: HARRY POTTER – DER GEFANGENE VON JAVASKABAN
 * ============================================================
 *
 * Bearbeitungszeit: ca. 30–45 Minuten
 * Mit allen Experimenten und Bonusaufgaben: ca. 60–90 Minuten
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
 * Willkommen in Hogwarts, der Schule für Hexerei,
 * Zauberei und objektorientierte Programmierung!
 *
 * Dumbledore hat beschlossen, Hogwarts zu digitalisieren.
 *
 * Leider hat er die Softwareentwicklung an Voldemort
 * ausgelagert.
 *
 * Seitdem gibt es einige kleinere Probleme:
 *
 * - Die sprechenden Hüte werfen Exceptions.
 * - Die Treppen haben einen Routing-Fehler.
 * - Hagrid hat einen Drachen im Serverraum untergebracht.
 * - Ron hat seinen Zauberstab als WLAN-Antenne verwendet.
 * - Snape vergibt negative Hauspunkte.
 * - Hermine hat bereits die gesamte Java-Dokumentation gelesen.
 * - Harry hat sein Passwort vergessen.
 *
 * Voldemort hat inzwischen sieben Backups seiner Seele
 * angelegt, aber keines seiner Datenbank.
 *
 * Du bist der neue Professor für Verteidigung gegen
 * die dunklen Künste der Softwareentwicklung.
 *
 * Deine Aufgabe ist es, Hogwarts vor dem endgültigen
 * Systemabsturz zu retten.
 *
 * Alle Regeln sind frei erfundene Spielregeln.
 *
 * ------------------------------------------------------------
 * 1. ERSTELLE DEINEN ZAUBERSCHÜLER
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens HogwartsAbenteuer
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * schuelerName        = "Harry Potter"
 * haus                = "Gryffindor"
 * alter               = 15
 * lebensPunkte        = 100
 * magiePunkte         = 80
 * hausPunkte          = 50
 * erfahrungsPunkte    = 950
 * heilTraenke         = 3
 * schokoFroesche      = 5
 * galleonen           = 250
 * dementorenAnzahl    = 2
 * horkruxe            = 7
 * besenGeschwindigkeit = 120.5
 *
 * hatZauberstab       = true
 * hatTarnUmhang       = false
 * istVerflucht        = false
 * istVerletzt         = false
 * hermineDabei        = true
 * ronDabei            = true
 * voldemortInSicht    = false
 * snapeInSicht        = true
 * hatHausaufgaben     = false
 * wlanVerfuegbar      = false
 *
 * Gib den Namen, das Alter, das Haus, die Lebenspunkte
 * und die Magiepunkte des Zauberschülers aus.
 *
 * ------------------------------------------------------------
 * 2. DER MAGISCHE GEFAHREN-SCANNER – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Dumbledore möchte ein automatisches Warnsystem
 * für sämtliche Schüler entwickeln.
 *
 * Das bisherige Warnsystem bestand aus einem Gemälde,
 * das bei Problemen sehr laut geschrien hat.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn weniger als 30 Magiepunkte vorhanden sind:
 *
 *    "WARNUNG: Magischer Akku fast leer!"
 *    "Bitte schließen Sie Ihren Zauberstab an USB-C an."
 *
 * b) Wenn mehr als 3 Dementoren in der Nähe sind:
 *
 *    "DEMENTOREN ERKANNT!"
 *    "Windows hat bereits den Dark Mode aktiviert."
 *
 * c) Wenn Snape in Sicht ist:
 *
 *    "WARNUNG: Snape nähert sich!"
 *    "Gryffindor sollte seine Hauspunkte sichern."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Magische Systemdiagnose abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * magiePunkte      = 10
 * dementorenAnzahl = 5
 * snapeInSicht     = true
 *
 * Überlege vor dem Programmstart:
 *
 * - Welche Meldungen erscheinen?
 * - Können alle drei if-Blöcke ausgeführt werden?
 * - Welche Meldung erscheint unabhängig von den Werten?
 *
 * Verändere die Werte anschließend selbstständig so,
 * dass keine der drei Bedingungen erfüllt ist.
 *
 * Teste außerdem die Grenzwerte:
 *
 * magiePunkte      = 29, 30, 31
 * dementorenAnzahl = 2, 3, 4
 *
 * ------------------------------------------------------------
 * 3. DER LETZTE SCHOKOFROSCH – IF-ELSE
 * ------------------------------------------------------------
 *
 * Ron hat Hunger.
 *
 * Das ist keine ungewöhnliche Situation.
 *
 * Ron hat eigentlich immer Hunger.
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens ein Schokofrosch vorhanden ist:
 *
 * - Verringere schokoFroesche um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldungen aus:
 *
 *    "Schokofrosch erfolgreich gegessen!"
 *    "Ron.exe funktioniert wieder."
 *
 * Andernfalls:
 *
 *    "ERROR 404: Schokofrosch not found!"
 *    "Ron erwägt, die Schule zu verlassen."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für schokoFroesche:
 *
 * 5, 3, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte schokoFroesche-- innerhalb
 *   des if-Blocks stehen?
 *
 * - Was passiert bei genau einem Schokofrosch?
 *
 * - Wird der else-Block ausgeführt, nachdem der letzte
 *   Schokofrosch gegessen wurde?
 *
 * - Warum werden nicht automatisch alle Schokofrösche
 *   gegessen?
 *
 * - Was passiert, wenn du schokoFroesche-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. DER MAGISCHE ENERGIE-SCANNER – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Professor McGonagall möchte den magischen Zustand
 * ihrer Schüler automatisch bewerten.
 *
 * Hermine hat bereits eine Lösung mit 47 Klassen
 * und 12 Design Patterns vorgeschlagen.
 *
 * Wir versuchen es zunächst mit if und else.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Magiepunkte kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger magischer Messwert!"
 *    "Hat Voldemort wieder Cheat-Codes verwendet?"
 *
 * Magiepunkte genau 0:
 *
 *    "Keine Magie mehr vorhanden!"
 *    "Du befindest dich jetzt im Muggel-Modus."
 *
 * Magiepunkte kleiner als 25:
 *
 *    "Kritischer Zustand!"
 *    "Dein Zauberstab funktioniert nur noch als Essstäbchen."
 *
 * Magiepunkte kleiner als 50:
 *
 *    "Magische Energie niedrig."
 *    "Selbst Lumos benötigt inzwischen drei Versuche."
 *
 * Magiepunkte kleiner als 80:
 *
 *    "Magische Energie ausreichend."
 *    "Bitte keine spontanen Duelle mit Voldemort beginnen."
 *
 * Magiepunkte kleiner als 100:
 *
 *    "Zauberschüler ist einsatzbereit!"
 *    "Hermine bewertet deine Leistung mit akzeptabel."
 *
 * Andernfalls:
 *
 *    "LEGENDÄRER MAGIE-MODUS!"
 *    "Dumbledore möchte deinen Quellcode sehen."
 *
 * EXPERIMENT:
 *
 * Teste folgende Werte für magiePunkte:
 *
 * -10, 0, 1, 24, 25, 49, 50, 79, 80, 99, 100, 101
 *
 * Sage vor jedem Programmstart die erwartete Ausgabe voraus.
 *
 * ZUSATZFRAGE:
 *
 * Was passiert, wenn du die Prüfung auf weniger als
 * 80 Magiepunkte vor die Prüfung auf weniger als
 * 25 Magiepunkte setzt?
 *
 * Teste es mit magiePunkte = 10.
 *
 * - Welche Meldung erscheint jetzt?
 * - Warum wird der kritischere Zustand nicht erkannt?
 * - Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * Snape zieht für falsch sortierte Bedingungen
 * vorsorglich 50 Punkte von Gryffindor ab.
 *
 * ------------------------------------------------------------
 * 5. EXPECTO PATRONUM – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Harry begegnet mehreren Dementoren.
 *
 * Die Dementoren ernähren sich von Glück,
 * Hoffnung und funktionierenden Softwareprojekten.
 *
 * Harry möchte einen Patronus beschwören.
 *
 * Der Zauber funktioniert in unserer Spielsimulation,
 * wenn folgende Voraussetzungen erfüllt sind:
 *
 * - Harry besitzt einen Zauberstab.
 * - UND Harry besitzt mindestens 30 Magiepunkte.
 * - UND Harry besitzt mehr als 0 Lebenspunkte.
 * - UND Harry ist NICHT verflucht.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Ziehe 30 Magiepunkte ab.
 *
 * - Gib folgende Meldungen aus:
 *
 *    "EXPECTO PATRONUM!"
 *    "Patronus.exe wurde erfolgreich gestartet."
 *    "Die Dementoren haben die Verbindung getrennt."
 *
 * Andernfalls:
 *
 *    "Zauber fehlgeschlagen!"
 *    "ERROR 403: Insufficient Magic."
 *    "Harry wedelt enttäuscht mit seinem Zauberstab."
 *
 * Gib anschließend die verbleibenden Magiepunkte aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 *
 * b) Harry besitzt keinen Zauberstab.
 *
 * c) Harry besitzt genau 29 Magiepunkte.
 *
 * d) Harry besitzt genau 30 Magiepunkte.
 *
 * e) Harry besitzt 0 Lebenspunkte.
 *
 * f) Harry ist verflucht.
 *
 * g) Keine Voraussetzung ist erfüllt.
 *
 * Setze vor jedem Experiment die benötigten Werte neu.
 *
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 * - Wann werden die Magiepunkte abgezogen?
 * - Können bei gültigen Startwerten negative
 *   Magiepunkte entstehen?
 *
 * ------------------------------------------------------------
 * 6. HOGWARTS-ALARM – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Dumbledore benötigt ein automatisches Warnsystem.
 *
 * Das bisherige System hat nur Alarm ausgelöst,
 * wenn jemand den Zitronenbonbon-Vorrat geleert hat.
 *
 * Ein Alarm soll ausgelöst werden, wenn:
 *
 * - Voldemort in Sicht ist
 * - ODER mehr als 5 Dementoren in der Nähe sind
 * - ODER Harry verflucht ist
 * - ODER Harry weniger als 20 Lebenspunkte besitzt.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "HOGWARTS-ALARM!"
 *    "Bitte bewahren Sie professionelle magische Panik."
 *    "Dumbledore wurde per Eulen-Push benachrichtigt."
 *
 * Andernfalls:
 *
 *    "Keine unmittelbare Gefahr erkannt."
 *    "Das ist für ein Schuljahr in Hogwarts verdächtig."
 *
 * EXPERIMENT:
 *
 * voldemortInSicht | dementorenAnzahl | istVerflucht | lebensPunkte
 * ----------------------------------------------------------------
 *       false      |        0         |    false     |     100
 *       true       |        0         |    false     |     100
 *       false      |        6         |    false     |     100
 *       false      |        0         |    true      |     100
 *       false      |        0         |    false     |      19
 *       true       |       50         |    true      |       5
 *       false      |        5         |    false     |      20
 *
 * Sage jeweils voraus, ob ein Alarm ausgelöst wird.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum löst Voldemort allein plötzlich keinen Alarm aus?
 * - Warum wäre dieses Warnsystem im Spiel ungeeignet?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. SNAPE AUF DEM FLUR – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Harry möchte nachts durch Hogwarts schleichen.
 *
 * Leider besitzt Snape eine integrierte Schülererkennung
 * mit ungefähr 9000 Prozent Genauigkeit.
 *
 * Wenn Snape NICHT in Sicht ist:
 *
 *    "Der Flur ist frei!"
 *    "Harry aktiviert den Stealth-Modus."
 *
 * Andernfalls:
 *
 *    "SNAPE ERKANNT!"
 *    "50 Punkte Abzug für Gryffindor."
 *
 * Ziehe im else-Block zusätzlich 50 Hauspunkte ab.
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend snapeInSicht und hausPunkte aus.
 *
 * EXPERIMENT:
 *
 * Teste snapeInSicht mit true und false.
 *
 * Setze hausPunkte vor jedem Test auf 100 zurück.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Harry soll auch dann durch den Flur schleichen können,
 * wenn Snape in Sicht ist, Harry aber einen Tarnumhang besitzt.
 *
 * Erweitere deine Bedingung entsprechend.
 *
 * Teste alle vier Kombinationen:
 *
 * snapeInSicht = false; hatTarnUmhang = false;
 * snapeInSicht = true;  hatTarnUmhang = false;
 * snapeInSicht = false; hatTarnUmhang = true;
 * snapeInSicht = true;  hatTarnUmhang = true;
 *
 * Welchen zusätzlichen logischen Operator benötigst du?
 *
 * ------------------------------------------------------------
 * 8. DER SPRECHENDE HUT – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Der sprechende Hut benötigt dringend ein Software-Update.
 *
 * Gestern hat er einen Schüler nach Slytherin geschickt,
 * weil dieser Microsoft Edge verwendet hat.
 *
 * Heute hat er Hagrid als Zimmerpflanze registriert.
 *
 * Verwende die Variable haus und eine
 * if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Gryffindor":
 *
 *    "Willkommen in Gryffindor!"
 *    "Mutig, loyal und regelmäßig in Schwierigkeiten."
 *    "Liest Fehlermeldungen grundsätzlich erst hinterher."
 *
 * Bei "Slytherin":
 *
 *    "Willkommen in Slytherin!"
 *    "Ehrgeizig, clever und verdächtig oft Administrator."
 *    "Besitzt vermutlich bereits sämtliche Passwörter."
 *
 * Bei "Ravenclaw":
 *
 *    "Willkommen in Ravenclaw!"
 *    "Hat die Java-Dokumentation freiwillig gelesen."
 *    "Optimiert den Quellcode, bevor er überhaupt existiert."
 *
 * Bei "Hufflepuff":
 *
 *    "Willkommen in Hufflepuff!"
 *    "Freundlich, geduldig und schreibt tatsächlich Tests."
 *    "Das Rückgrat jedes Softwareprojekts."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Hogwarts-Haus not found!"
 *    "Der sprechende Hut benötigt einen Neustart."
 *
 * EXPERIMENT:
 *
 * Teste alle vier Häuser sowie folgende Werte:
 *
 * "gryffindor"
 * "GRYFFINDOR"
 * "Gryffindor "
 * "Mordor"
 * "Team Rocket"
 * "Windows"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Gryffindor " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ZUSATZAUFGABE:
 *
 * Erstelle eine weitere Variable:
 *
 * charakter = "Hermine"
 *
 * Entwickle ein kleines Charakter-Lexikon.
 *
 * Bei "Harry":
 *
 *    "Überlebt Dinge, die laut Dokumentation unmöglich sind."
 *
 * Bei "Hermine":
 *
 *    "Hat Stack Overflow bereits vollständig auswendig gelernt."
 *
 * Bei "Ron":
 *
 *    "Benötigt regelmäßige Updates in Form von Schokofröschen."
 *
 * Bei "Dumbledore":
 *
 *    "Senior Wizard und leitender Softwarearchitekt."
 *
 * Bei "Snape":
 *
 *    "Code Reviewer mit besonders strengen Bewertungskriterien."
 *
 * Bei "Hagrid":
 *
 *    "Betrachtet Drachen als geeignete Bürohaustiere."
 *
 * Bei "Dobby":
 *
 *    "Freier Elf und überzeugter Open-Source-Entwickler."
 *
 * Bei "Voldemort":
 *
 *    "Dark Lord und ehemaliger Datenbankadministrator."
 *    "Besitzt sieben Backups, aber keine Nase."
 *
 * Bei "Draco":
 *
 *    "Wird seinen Vater über diesen Syntaxfehler informieren."
 *
 * Bei unbekannten Charakteren:
 *
 *    "Charakter nicht in der Hogwarts-Datenbank gefunden."
 *
 * Teste anschließend eigene Namen.
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER MONTAG IN HOGWARTS
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Es ist Montagmorgen, 08:01 Uhr.
 *
 * Harry hat seine Hausaufgaben vergessen.
 * Ron hat sämtliche Schokofrösche gegessen.
 * Hermine ist nicht da.
 * Voldemort steht vor der Tür.
 * Snape hat schlechte Laune.
 * Das WLAN funktioniert nicht.
 *
 * Dumbledore bezeichnet die Situation als:
 *
 * "Eine ausgezeichnete pädagogische Herausforderung."
 *
 * Setze folgende Werte:
 *
 * magiePunkte      = 5
 * lebensPunkte     = 10
 * schokoFroesche   = 0
 * hatHausaufgaben  = false
 * hermineDabei     = false
 * voldemortInSicht = true
 * snapeInSicht     = true
 * wlanVerfuegbar   = false
 *
 * Programmiere acht unabhängige if-Anweisungen.
 *
 * Wenn weniger als 10 Magiepunkte vorhanden sind:
 *
 *    "Magischer Energiesparmodus aktiviert."
 *
 * Wenn weniger als 20 Lebenspunkte vorhanden sind:
 *
 *    "Bitte sofort zu Madame Pomfrey."
 *
 * Wenn keine Schokofrösche vorhanden sind:
 *
 *    "Ron befindet sich im emotionalen Ausnahmezustand."
 *
 * Wenn keine Hausaufgaben vorhanden sind:
 *
 *    "Hausaufgaben.exe wurde nicht gefunden."
 *
 * Wenn Hermine nicht dabei ist:
 *
 *    "Der technische Support ist momentan nicht erreichbar."
 *
 * Wenn Voldemort in Sicht ist:
 *
 *    "Unangekündigter Endboss erkannt."
 *
 * Wenn Snape in Sicht ist:
 *
 *    "Gryffindor sollte ein Backup seiner Hauspunkte erstellen."
 *
 * Wenn kein WLAN verfügbar ist:
 *
 *    "Stack Overflow nicht erreichbar!"
 *    "Selbst Magie kann dieses Problem nicht lösen."
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum werden bei der ersten Variante alle acht
 *   zutreffenden Probleme angezeigt?
 *
 * - Warum wird bei der zweiten Variante nur der erste
 *   passende Block ausgeführt?
 *
 * - Welche Variante eignet sich besser, wenn alle
 *   Probleme gleichzeitig angezeigt werden sollen?
 *
 * - Was passiert, wenn du die Reihenfolge veränderst?
 *
 * - Was passiert, wenn keine Bedingung erfüllt ist?
 *
 * Teste anschließend eigene Kombinationen.
 *
 * ------------------------------------------------------------
 * 10. DER HAUSPOKAL – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Gryffindor und Slytherin kämpfen um den Hauspokal.
 *
 * Hermine erhält einen Punkt für eine richtige Antwort.
 * Draco erhält einen Punkt, weil sein Vater angerufen hat.
 *
 * Leider verwenden beide unterschiedliche Zählmethoden.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * gryffindorPunkte = 99
 * slytherinPunkte  = 99
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(gryffindorPunkte++);
 * System.out.println(++slytherinPunkte);
 *
 * System.out.println(gryffindorPunkte);
 * System.out.println(slytherinPunkte);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * - Warum unterscheiden sich die ersten Ausgaben?
 * - Warum sind die endgültigen Punktestände identisch?
 * - Hat Draco beim Zählen geschummelt?
 *
 * EXPERIMENT:
 *
 * Setze erfahrungsPunkte auf 999 und untersuche:
 *
 * if (erfahrungsPunkte++ >= 1000) {
 *     System.out.println("LEVEL UP! Neuer Zauber freigeschaltet!");
 * } else {
 *     System.out.println("Noch nicht genügend Erfahrung.");
 * }
 *
 * Gib anschließend erfahrungsPunkte aus.
 *
 * Setze erfahrungsPunkte erneut auf 999 und ersetze
 * erfahrungsPunkte++ durch ++erfahrungsPunkte.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist die endgültige Anzahl der Erfahrungspunkte gleich?
 *
 * Teste anschließend beide Varianten mit:
 *
 * erfahrungsPunkte = 998
 * erfahrungsPunkte = 999
 * erfahrungsPunkte = 1000
 *
 * ZUSATZEXPERIMENT:
 *
 * Setze heilTraenke auf 0 und untersuche:
 *
 * if (heilTraenke-- > 0) {
 *     System.out.println("Heiltrank verwendet!");
 * } else {
 *     System.out.println("Keine Heiltränke vorhanden!");
 * }
 *
 * Gib anschließend heilTraenke aus.
 *
 * - Warum besitzt Harry plötzlich -1 Heiltränke?
 * - Warum wird der Wert verändert, obwohl die
 *   Bedingung false ergibt?
 *
 * Programmiere eine bessere Variante, bei der ein
 * Heiltrank nur dann abgezogen wird, wenn einer vorhanden ist.
 *
 * Selbst Professor Snape kann keine negativen
 * Heiltränke brauen.
 *
 * ------------------------------------------------------------
 * 11. BONUS – EINKAUFEN IN DER WINKELGASSE
 * ------------------------------------------------------------
 *
 * Willkommen in der Winkelgasse!
 *
 * Fred und George haben einen Online-Shop eröffnet.
 *
 * Leider explodiert gelegentlich der Warenkorb.
 *
 * Das Sortiment:
 *
 * Schokofrosch:              5 Galleonen
 * Heiltrank:                20 Galleonen
 * Zauberstab:               50 Galleonen
 * Tarnumhang:              500 Galleonen
 * Feuerblitz:             1000 Galleonen
 * Dobby-Socke:               1 Galleone
 * Java-Zertifikat:         999 Galleonen
 * Funktionierendes WLAN:  9000 Galleonen
 *
 * Funktionierendes WLAN ist in Hogwarts ein
 * legendärer magischer Gegenstand.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt             = "Schokofrosch"
 * preis               = 0
 * hatFeuerblitz       = false
 * dobbySocken         = 0
 * hatJavaZertifikat   = false
 *
 * Verwende eine if-else-if-else-Verzweigung, um anhand
 * des Produktnamens den passenden Preis zu ermitteln.
 *
 * Bei einem unbekannten Produkt:
 *
 * - Setze preis auf 0.
 * - Gib folgende Meldungen aus:
 *
 *    "Dieses Produkt existiert nicht!"
 *    "Voldemorts Nase ist leider ausverkauft."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Galleonen vorhanden sind:
 *
 * - Ziehe den Preis von galleonen ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn ein Schokofrosch gekauft wurde,
 *   erhöhe schokoFroesche um 1.
 *
 * - Wenn ein Heiltrank gekauft wurde,
 *   erhöhe heilTraenke um 1.
 *
 * - Wenn ein Zauberstab gekauft wurde,
 *   setze hatZauberstab auf true.
 *
 * - Wenn ein Tarnumhang gekauft wurde,
 *   setze hatTarnUmhang auf true.
 *
 * - Wenn ein Feuerblitz gekauft wurde,
 *   setze hatFeuerblitz auf true.
 *
 * - Wenn eine Dobby-Socke gekauft wurde,
 *   erhöhe dobbySocken um 1.
 *
 * - Wenn ein Java-Zertifikat gekauft wurde,
 *   setze hatJavaZertifikat auf true.
 *
 * - Wenn funktionierendes WLAN gekauft wurde,
 *   setze wlanVerfuegbar auf true.
 *
 * Andernfalls:
 *
 *    "Kauf nicht möglich!"
 *    "Gringotts hat deine Kreditwürdigkeit überprüft."
 *    "Bitte verkaufe nicht schon wieder deinen Zauberstab."
 *
 * Gib anschließend die verbleibenden Galleonen
 * und den aktuellen Inventarbestand aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Schokofrosch kaufen mit 250 Galleonen.
 *
 * b) Heiltrank kaufen mit genau 20 Galleonen.
 *
 * c) Feuerblitz kaufen mit 999 Galleonen.
 *
 * d) Tarnumhang kaufen mit genau 500 Galleonen.
 *
 * e) Unbekanntes Produkt kaufen mit 99999 Galleonen.
 *
 * f) Schokofrosch kaufen mit 0 Galleonen.
 *
 * g) Dobby-Socke kaufen mit genau einer Galleone.
 *
 * h) Funktionierendes WLAN kaufen mit 10000 Galleonen.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DER GEHEIMNISVOLLE RAUM DER WÜNSCHE
 * ------------------------------------------------------------
 *
 * Harry möchte den Raum der Wünsche betreten.
 *
 * Er wünscht sich einen Raum mit:
 *
 * - Funktionierendem WLAN.
 * - Unendlich vielen Schokofröschen.
 * - Einem Gaming-PC.
 * - Einer verständlichen Java-Dokumentation.
 * - Keinem Snape.
 *
 * Der Raum besitzt inzwischen ein digitales Zugangssystem.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * raumAktiv           = true
 * hatGeheimPasswort   = false
 * passwort            = "Alohomora"
 * fehlVersuche        = 2
 * schuelerGesperrt    = false
 * hatMagischeKarte    = true
 *
 * Der Raum darf in unserer Simulation betreten werden,
 * wenn:
 *
 * - Der Raum aktiv ist
 * - UND der Schüler NICHT gesperrt ist
 * - UND der Schüler mindestens 20 Magiepunkte besitzt
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Das Passwort lautet "Alohomora"
 *     UND es gab weniger als 3 Fehlversuche.
 *
 *   - Der Schüler besitzt eine magische Karte
 *     UND Hermine ist dabei.
 *
 *   - Der Schüler besitzt das geheime Passwort.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren,
 * equals() und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "RAUM DER WÜNSCHE GEÖFFNET!"
 *    "Magische Firewall erfolgreich passiert."
 *    "Achievement unlocked: Wizard of Boolean!"
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Bitte wenden Sie sich an den Hogwarts-Administrator."
 *    "Supportanfragen ausschließlich per Eule."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Der Raum wird mit dem korrekten Passwort geöffnet.
 *
 * b) Das Passwort ist falsch und es gibt keine Alternative.
 *
 * c) Das Passwort ist falsch, aber Hermine ist dabei
 *    und eine magische Karte ist vorhanden.
 *
 * d) Der Schüler besitzt das geheime Passwort,
 *    aber keine andere Zugangsberechtigung.
 *
 * e) Der Raum ist nicht aktiv.
 *
 * f) Das Passwort ist korrekt, aber es gab genau
 *    3 Fehlversuche und keine Alternative.
 *
 * g) Der Schüler besitzt genau 20 Magiepunkte.
 *
 * h) Der Schüler besitzt nur 19 Magiepunkte.
 *
 * i) Alle Zugangsberechtigungen sind vorhanden,
 *    aber der Schüler wurde gesperrt.
 *
 * Entferne anschließend testweise die äußeren Klammern,
 * welche die drei Zugangsmöglichkeiten zusammenfassen.
 *
 * Setze raumAktiv auf false und
 * hatGeheimPasswort auf true.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Kann das geheime Passwort plötzlich sämtliche
 *   anderen Voraussetzungen umgehen?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – VOLDEMORT UND DIE HORKRUXE
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Zauberschüler!
 *
 * Nach zahlreichen Schuljahren, gefährlichen Abenteuern
 * und ungefähr 9000 abgezogenen Hauspunkten steht Harry
 * endlich vor Voldemort.
 *
 * Voldemort hat inzwischen ein Unternehmen gegründet:
 *
 * "Dark Lord Enterprise Solutions GmbH"
 *
 * Geschäftsführer: Voldemort
 * Personalabteilung: Bellatrix
 * IT-Support: Wurmschwanz
 * Datenschutzbeauftragter: Nagini
 *
 * Das Geschäftsmodell:
 *
 * - Die magische Welt übernehmen.
 * - Sämtliche Administratorrechte besitzen.
 * - Horkruxe als Cloud-Abonnement verkaufen.
 * - Meetings ohne Agenda veranstalten.
 * - JavaScript als dunkle Kunst unterrichten.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * hatElderstab       = false
 * hatPhönixFeder     = true
 * hatOrdenUnterstuetzung = true
 * voldemortBesiegt   = false
 * voldemortKP        = 200
 * finalerKampfAktiv  = false
 *
 * Der finale Bosskampf darf in unserer Spielsimulation
 * begonnen werden, wenn:
 *
 * - Voldemort noch NICHT besiegt wurde
 * - UND Voldemort mehr als 0 Lebenspunkte besitzt
 * - UND keine Horkruxe mehr vorhanden sind
 * - UND Harry mindestens 50 Lebenspunkte besitzt
 * - UND Harry mindestens 40 Magiepunkte besitzt
 * - UND Harry NICHT verflucht ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Harry besitzt den Elderstab.
 *
 *   - Harry besitzt einen Zauberstab
 *     UND eine Phönixfeder.
 *
 *   - Hermine UND Ron sind dabei
 *     UND der Orden des Phönix unterstützt Harry.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze finalerKampfAktiv auf true.
 *
 * - Gib folgende Meldungen aus:
 *
 *    "FINAL BOSS FREIGESCHALTET!"
 *    "Epische Bossmusik wird geladen..."
 *    "Voldemort.exe wurde gestartet."
 *    "Harry verwendet Expelliarmus!"
 *    "Voldemort hat die Verbindung zum Server verloren."
 *
 * Andernfalls:
 *
 * - Setze finalerKampfAktiv auf false.
 *
 * - Gib folgende Meldungen aus:
 *
 *    "BOSSKAMPF NICHT MÖGLICH!"
 *    "Bitte absolviere weitere magische Nebenquests."
 *    "Voldemort verschiebt das Duell auf nächste Woche."
 *
 * Gib anschließend finalerKampfAktiv aus.
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Alle Grundvoraussetzungen erfüllt,
 *    Harry besitzt den Elderstab.
 *
 * b) Kein Elderstab, aber Zauberstab und Phönixfeder.
 *
 * c) Keine passende magische Ausrüstung,
 *    aber Hermine, Ron und der Orden helfen Harry.
 *
 * d) Alle Voraussetzungen erfüllt,
 *    aber es existiert noch genau ein Horkrux.
 *
 * e) Harry besitzt nur 49 Lebenspunkte.
 *
 * f) Harry besitzt nur 39 Magiepunkte.
 *
 * g) Voldemort wurde bereits besiegt.
 *
 * h) Voldemort besitzt 0 Lebenspunkte.
 *
 * i) Harry ist verflucht.
 *
 * j) Harry besitzt genau 50 Lebenspunkte,
 *    genau 40 Magiepunkte und die passende Ausrüstung.
 *
 * k) Harry besitzt keine magische Ausrüstung
 *    und keine Unterstützung.
 *
 * Setze die veränderten Variablen vor jedem Test zurück.
 *
 * ZUSATZAUFGABE:
 *
 * Erstelle eine weitere Variable:
 *
 * horkruxGefunden = true
 *
 * Wenn ein Horkrux gefunden wurde UND noch mindestens
 * ein Horkrux existiert:
 *
 * - Verringere horkruxe um 1.
 * - Gib die verbleibende Anzahl aus.
 *
 * Andernfalls:
 *
 *    "Kein Horkrux kann vernichtet werden."
 *
 * Teste folgende Startwerte:
 *
 * horkruxe = 7
 * horkruxe = 1
 * horkruxe = 0
 *
 * Stelle sicher, dass keine negative Anzahl an
 * Horkruxen entsteht.
 *
 * Voldemort hat bereits genug Probleme mit seiner
 * Versionsverwaltung.
 *
 * ------------------------------------------------------------
 * 14. BONUS-BONUS – DARF GRYFFINDOR DEN HAUSPOKAL GEWINNEN?
 * ------------------------------------------------------------
 *
 * Das Schuljahr ist fast vorbei.
 *
 * Slytherin liegt vorne.
 *
 * Dumbledore bereitet bereits seine jährliche
 * spontane Punktevergabe vor.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * ravenclawPunkte     = 450
 * hufflepuffPunkte    = 400
 * schuljahrBeendet    = true
 * harryHatWeltGerettet = true
 * ronHatGeholfen      = true
 * hermineHatGeholfen  = true
 * nevilleHatMutGezeigt = true
 *
 * Setze außerdem:
 *
 * gryffindorPunkte = 300
 * slytherinPunkte  = 500
 *
 * Dumbledore vergibt folgende Bonuspunkte:
 *
 * Wenn Harry die Welt gerettet hat:
 *
 * - Erhöhe gryffindorPunkte um 100.
 *
 *    "100 Punkte für Harry!"
 *    "Er hat schon wieder die Handlung gerettet."
 *
 * Wenn Ron geholfen hat:
 *
 * - Erhöhe gryffindorPunkte um 50.
 *
 *    "50 Punkte für Ron!"
 *    "Er war diesmal nicht nur wegen des Essens dabei."
 *
 * Wenn Hermine geholfen hat:
 *
 * - Erhöhe gryffindorPunkte um 100.
 *
 *    "100 Punkte für Hermine!"
 *    "Sie hat die gesamte Gruppenarbeit übernommen."
 *
 * Wenn Neville Mut gezeigt hat:
 *
 * - Erhöhe gryffindorPunkte um 50.
 *
 *    "50 Punkte für Neville!"
 *    "Endlich jemand mit funktionierender Fehlerbehandlung."
 *
 * Verwende hierfür vier unabhängige if-Anweisungen.
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Gryffindor gewinnt den Hauspokal eindeutig, wenn:
 *
 * - Das Schuljahr beendet ist
 * - UND Gryffindor mehr Punkte als Slytherin besitzt
 * - UND Gryffindor mehr Punkte als Ravenclaw besitzt
 * - UND Gryffindor mehr Punkte als Hufflepuff besitzt.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "GRYFFINDOR GEWINNT DEN HAUSPOKAL!"
 *    "Dumbledore lächelt zufrieden."
 *    "Snape reicht schriftlich Beschwerde ein."
 *
 * Andernfalls:
 *
 *    "Gryffindor gewinnt den Hauspokal nicht eindeutig."
 *    "Dumbledore sucht nach weiteren Bonusaufgaben."
 *
 * Gib anschließend die Punktestände aller vier Häuser aus.
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass:
 *
 * a) Gryffindor eindeutig gewinnt.
 *
 * b) Gryffindor trotz Bonuspunkten verliert.
 *
 * c) Gryffindor und Slytherin gleich viele Punkte besitzen
 *    und beide vor den anderen Häusern liegen.
 *
 * d) Gryffindor die meisten Punkte besitzt,
 *    das Schuljahr aber noch nicht beendet ist.
 *
 * e) Nur Hermine Bonuspunkte erhält.
 *
 * f) Niemand Bonuspunkte erhält.
 *
 * ZUSATZFRAGEN:
 *
 * - Warum werden unabhängige if-Anweisungen
 *   für die Bonuspunkte benötigt?
 *
 * - Was würde passieren, wenn du stattdessen
 *   eine if-else-if-Kette verwendest?
 *
 * - Was ist der Unterschied zwischen > und >=
 *   bei der Ermittlung des Gewinners?
 *
 * - Warum müssen die Bonuspunkte vor der Prüfung
 *   des Gewinners vergeben werden?
 *
 * ZUSATZAUFGABE:
 *
 * Erweitere dein Programm so, dass es einen Gleichstand
 * um den ersten Platz erkennt und entsprechend ausgibt.
 *
 * Teste unterschiedliche Kombinationen.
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
 * - Setze veränderte Variablen vor neuen Experimenten zurück.
 * - Schreibe deine Beobachtungen als Kommentare in den Code.
 * - Fehlermeldungen dürfen gerne noch lustiger sein.
 * - Voldemort bekommt keine Administratorrechte.
 * - Hagrid darf keine Drachen im Serverraum halten.
 * - Ron darf keine Tastaturen essen.
 * - Snape darf keine Hauspunkte ohne Bedingung abziehen.
 * - Dobby darf Open-Source-Software entwickeln.
 * - Hermine darf nicht die gesamte Aufgabe alleine lösen.
 * - Draco darf bei Syntaxfehlern nicht seinen Vater anrufen.
 * - Ein Zauberstab ersetzt keinen Debugger.
 * - Accio funktioniert nicht bei fehlenden Semikolons.
 * - Avada Kedavra ist keine gültige Methode zur Fehlerbehandlung.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 500 Hauspunkte
 * + 100 Schokofrösche
 * + 50 Heiltränke
 * + 10000 Galleonen
 * + 1 Elderstab mit USB-C-Anschluss
 * + 1 Feuerblitz mit integriertem GPS
 * + 1 sprechender Hut mit installiertem JDK
 * + 1 Dobby mit Java-Zertifikat
 * + 1 funktionierender WLAN-Router
 * + 0 NullPointerExceptions
 * - 7 Horkruxe
 * - 1 dunkler Lord
 *
 * Dein neuer legendärer Titel:
 *
 *              "Wizard of Java"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "Harry Potter und der Stein der Variablen"
 * Alle Variablen mit passenden Datentypen erstellt.
 *
 * "Harry Potter und die Kammer des Else"
 * Erste if-else-Verzweigung erfolgreich programmiert.
 *
 * "Harry Potter und der Gefangene von Javaskaban"
 * Einen besonders hartnäckigen Programmierfehler gefunden.
 *
 * "Harry Potter und der Feuer-Boolean"
 * Logische Operatoren erfolgreich kombiniert.
 *
 * "Harry Potter und der Orden der JVM"
 * Das Programm erfolgreich ausgeführt.
 *
 * "Harry Potter und der Halbblut-Programmierer"
 * Den Unterschied zwischen Präfix und Postfix verstanden.
 *
 * "Harry Potter und die Heiligtümer des Debuggings"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * "Expecto Boolean!"
 * Eine komplexe Bedingung erfolgreich programmiert.
 *
 * "Wingardium Leviosyntax"
 * Sämtliche Syntaxfehler behoben.
 *
 * "Accio Semikolon!"
 * Ein fehlendes Semikolon erfolgreich gefunden.
 *
 * "Alohomora 403"
 * Eine Zugangsbedingung korrekt programmiert.
 *
 * "Expelliarmus Exception"
 * Einen eigenen Programmierfehler beseitigt.
 *
 * "Lumos Maxima"
 * Endlich verstanden, warum die Bedingung false ergibt.
 *
 * "Avada NullPointer"
 * Einen besonders nervigen Bug gefunden.
 *
 * "The Sorting String"
 * Strings erfolgreich mit equals() verglichen.
 *
 * "Dobby Is a Free Developer"
 * Eine Aufgabe vollständig selbstständig gelöst.
 *
 * "My Father Will Hear About This Bug"
 * Einen Fehler entdeckt, den man selbst verursacht hat.
 *
 * "The Dark Lord of Legacy Code"
 * Einen unübersichtlichen Codeabschnitt verbessert.
 *
 * "Mischief Managed"
 * Sämtliche Experimente und Grenzwerte erfolgreich getestet.
 *
 * "Ten Points to Gryffindor!"
 * Eine Aufgabe beim ersten Versuch richtig gelöst.
 *
 * "The Boy Who Compiled"
 * Das gesamte Programm ohne Compilerfehler gestartet.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - 1000 Schokofrösche manuell zählen.
 * - Snape den Unterschied zwischen = und == erklären.
 * - Voldemorts sieben Horkruxe dokumentieren.
 * - Hagrid einen drachensicheren Serverraum bauen.
 * - Dobby objektorientierte Programmierung erklären.
 * - Draco bei der Passwortwiederherstellung helfen.
 * - Den sprechenden Hut in COBOL neu programmieren.
 * - Sämtliche Treppen von Hogwarts mit GPS ausstatten.
 * - Einen Dementor davon überzeugen, Unit-Tests zu schreiben.
 * - Hogwarts vollständig mit WLAN versorgen.
 * - Hermine erklären, warum Java nicht JavaScript ist.
 * - Professor McGonagall sämtliche Grenzwerte präsentieren.
 *
 * ============================================================
 *
 * Dumbledore:
 *
 * "Harry, hast du dein Programm getestet?"
 *
 * Harry:
 *
 * "Nein, aber ich habe Expelliarmus verwendet."
 *
 * Hermine:
 *
 * "Ich habe euch doch gesagt, dass ihr equals()
 *  verwenden sollt!"
 *
 * Ron:
 *
 * "Können wir jetzt etwas essen?"
 *
 * Draco:
 *
 * "Mein Vater wird von diesem Compilerfehler erfahren!"
 *
 * Voldemort:
 *
 * "Auf meinem Rechner funktioniert es!"
 *
 * Snape:
 *
 * "Ein fehlendes Semikolon.
 *  50 Punkte Abzug für Gryffindor."
 *
 * Dobby:
 *
 * "Dobby hat einen funktionierenden Build!
 *  Dobby ist ein freier Entwickler!"
 *
 * Compiler:
 *
 * "BUILD SUCCESSFUL!"
 *
 * Dumbledore:
 *
 * "Weitere 500 Punkte für Gryffindor!"
 *
 * ============================================================
 *
 *                   MISCHIEF MANAGED!
 *
 *             MÖGE DIE JVM MIT EUCH SEIN!
 *
 * ============================================================
 */
}
