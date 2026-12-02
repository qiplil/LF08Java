package tag03.uebungen.bedingungen;

public class HerrDerRinge {
    /*
 * ============================================================
 * AUFGABE: DER HERR DER RINGE – DIE GEFÄHRTEN DER JVM
 * ============================================================
 *
 * Bearbeitungszeit: ca. 20–30 Minuten
 * Mit allen Experimenten und Bonusaufgaben: ca. 45–60 Minuten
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
 * Mittelerde befindet sich in großer Gefahr!
 *
 * Sauron hat den Einen Ring geschmiedet und dabei
 * sämtliche Administratorrechte an sich gerissen.
 *
 * Gandalf versucht seit drei Tagen, sein Passwort
 * zurückzusetzen.
 *
 * Frodo hat den Ring versehentlich als Bluetooth-Gerät
 * mit seinem Smartphone verbunden.
 *
 * Legolas und Gimli streiten darüber, wer mehr Bugs
 * gefunden hat.
 *
 * Aragorn möchte König werden, hat aber noch keinen
 * gültigen Lizenzschlüssel.
 *
 * Gollum arbeitet inzwischen in der IT-Abteilung
 * und bezeichnet den Quellcode als "Mein Schatz".
 *
 * Der Eine Ring trägt folgende Inschrift:
 *
 * Ein Ring, sie zu knechten,
 * sie alle zu finden,
 * ins Repository zu treiben
 * und ewig an Legacy-Code zu binden.
 *
 * Deine Aufgabe ist es, ein Verwaltungssystem für
 * die Gefährten zu programmieren und Mittelerde
 * vor dem endgültigen Systemabsturz zu retten.
 *
 * Alle Regeln sind vereinfachte Regeln unserer Spielsimulation.
 *
 * ------------------------------------------------------------
 * 1. ERSTELLE DEINEN HELDEN
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens HerrDerRinge
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * heldenName          = "Frodo"
 * lebensPunkte        = 100
 * ausdauer            = 80
 * willenskraft        = 75
 * hunger              = 60
 * gefaehrten          = 9
 * orkAnzahl           = 15
 * lembasBrote         = 5
 * pfeile              = 20
 * heilTraenke         = 3
 * goldMuenzen         = 500
 * entfernungZuMordor  = 300
 * besiegteOrks        = 0
 *
 * hatRing             = true
 * hatSchwert          = true
 * gandalfDabei        = true
 * wurdeEntdeckt       = false
 * istVerflucht        = false
 * brueckeIntakt       = true
 * gollumDabei         = false
 * hatZweitesFruehstueck = false
 *
 * Gib den Namen des Helden, seine Lebenspunkte,
 * die Anzahl der Gefährten und die Entfernung
 * nach Mordor aus.
 *
 * ------------------------------------------------------------
 * 2. GANDALFS GEFAHRENRADAR – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Gandalf möchte die Gefährten automatisch
 * vor möglichen Gefahren warnen.
 *
 * Sein bisheriges Warnsystem bestand ausschließlich
 * aus dramatischen Blicken und lautem Schreien.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn mehr als 20 Orks in der Nähe sind:
 *
 *    "WARNUNG: Ungewöhnlich viele Orks erkannt!"
 *    "Gimli betrachtet das als Teambuilding-Maßnahme."
 *
 * b) Wenn die Lebenspunkte kleiner als 30 sind:
 *
 *    "Frodo benötigt dringend Heilung!"
 *    "Sam hat bereits eine Kartoffelsuppe vorbereitet."
 *
 * c) Wenn kein zweites Frühstück stattgefunden hat:
 *
 *    "KRITISCHER HOBBIT-FEHLER!"
 *    "SecondBreakfastException wurde ausgelöst."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Gandalfs Systemdiagnose abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * orkAnzahl             = 50
 * lebensPunkte          = 20
 * hatZweitesFruehstueck = true
 *
 * Überlege vor dem Programmstart:
 *
 * - Welche Meldungen erscheinen?
 * - Welche Meldungen werden übersprungen?
 * - Können alle drei if-Blöcke ausgeführt werden?
 * - Welche Meldung erscheint unabhängig von den Werten?
 *
 * Verändere die Werte anschließend selbstständig so,
 * dass keine der drei Bedingungen erfüllt ist.
 *
 * ------------------------------------------------------------
 * 3. LEMBAS-BROT – IF-ELSE
 * ------------------------------------------------------------
 *
 * Die Gefährten sind hungrig.
 *
 * Legolas behauptet, ein kleines Stück Lembas-Brot
 * würde einen Erwachsenen den ganzen Tag satt machen.
 *
 * Merry und Pippin haben bereits vier Stück gegessen
 * und fragen nach dem Hauptgericht.
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens ein Lembas-Brot vorhanden ist:
 *
 * - Verringere lembasBrote um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldungen aus:
 *
 *   "Lembas-Brot gegessen!"
 *   "Pippin fragt, wann es Mittagessen gibt."
 *
 * Andernfalls:
 *
 *   "ERROR 404: Lembas not found!"
 *   "Die Hobbits diskutieren über eine Gewerkschaft."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für lembasBrote:
 *
 * 5, 3, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte lembasBrote-- innerhalb
 *   des if-Blocks stehen?
 *
 * - Was passiert bei genau einem Lembas-Brot?
 *
 * - Wird der else-Block ausgeführt, nachdem das letzte
 *   Brot gegessen wurde?
 *
 * - Warum werden nicht automatisch alle Brote gegessen?
 *
 * - Was passiert, wenn du lembasBrote-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. FRODOS WILLENSKRAFT – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Der Eine Ring versucht, Frodo zu beeinflussen.
 *
 * Gandalf hat deshalb eine Willenskraft-Skala entwickelt.
 *
 * 0   = Frodo möchte Saurons Geschäftspartner werden.
 * 100 = Frodo ignoriert sogar die Versuchung eines
 *       kostenlosen zweiten Frühstücks.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Willenskraft kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger Wert!"
 *    "Gollum hat vermutlich die Datenbank manipuliert."
 *
 * Willenskraft genau 0:
 *
 *    "Frodo wurde vom Ring vollständig beeinflusst!"
 *    "Benutzerkonto an Sauron übertragen."
 *
 * Willenskraft kleiner als 25:
 *
 *    "Kritischer Zustand!"
 *    "Frodo nennt den Ring bereits Mein Schatz."
 *
 * Willenskraft kleiner als 50:
 *
 *    "Der Ring gewinnt an Einfluss."
 *    "Bitte keine weiteren Schmuckgeschäfte besuchen."
 *
 * Willenskraft kleiner als 80:
 *
 *    "Frodo kämpft gegen die Versuchung."
 *    "Sam hält eine motivierende Rede über Kartoffeln."
 *
 * Willenskraft kleiner als 100:
 *
 *    "Frodo ist mental stabil."
 *    "Zumindest für jemanden, der nach Mordor läuft."
 *
 * Andernfalls:
 *
 *    "LEGENDÄRE WILLENSKRAFT!"
 *    "Frodo hat sämtliche Cookies von Sauron abgelehnt."
 *
 * EXPERIMENT:
 *
 * Teste folgende Werte:
 *
 * -10, 0, 1, 24, 25, 49, 50, 79, 80, 99, 100, 101
 *
 * Sage vor jedem Programmstart die erwartete Ausgabe voraus.
 *
 * ZUSATZFRAGE:
 *
 * Was passiert, wenn du die Prüfung auf weniger als
 * 80 Willenskraft vor die Prüfung auf weniger als
 * 25 Willenskraft setzt?
 *
 * Teste es mit willenskraft = 10.
 *
 * - Welche Meldung erscheint?
 * - Warum wird der kritischere Zustand nicht erkannt?
 * - Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * ------------------------------------------------------------
 * 5. DIE BRÜCKE VON KHAZAD-DÛM – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Die Gefährten stehen vor einer Brücke in Moria.
 *
 * Gandalf hat ein digitales Zugangssystem installiert.
 *
 * Der Balrog besitzt leider keinen gültigen QR-Code.
 *
 * Die Gefährten dürfen in unserer Spielsimulation
 * die Brücke überqueren, wenn:
 *
 * - Gandalf dabei ist.
 * - UND die Brücke intakt ist.
 * - UND keine Orks in der Nähe sind.
 * - UND der Held mindestens 20 Ausdauer besitzt.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "PASSAGE ERLAUBT!"
 *    "Die Gefährten überqueren die Brücke."
 *    "Gandalf muss heute nicht dramatisch schreien."
 *
 * Andernfalls:
 *
 *    "YOU SHALL NOT PASS!"
 *    "Gandalf verweigert den Zugriff."
 *    "HTTP 403: Forbidden by Wizard."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 *
 * b) Gandalf ist nicht dabei.
 *
 * c) Die Brücke ist nicht intakt.
 *
 * d) Es befindet sich genau ein Ork in der Nähe.
 *
 * e) Die Ausdauer beträgt genau 19.
 *
 * f) Die Ausdauer beträgt genau 20.
 *
 * g) Keine Voraussetzung ist erfüllt.
 *
 * Setze vor jedem Experiment die benötigten Werte neu.
 *
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 * - Welche Bedingungen müssen gleichzeitig erfüllt sein?
 *
 * ------------------------------------------------------------
 * 6. SAURONS AUGE – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Die Gefährten benötigen ein automatisches Warnsystem.
 *
 * Saurons Auge ist inzwischen mit einer Gesichtserkennung
 * und einer sehr schlechten Datenschutzerklärung ausgestattet.
 *
 * Ein Alarm soll ausgelöst werden, wenn:
 *
 * - Mehr als 30 Orks in der Nähe sind
 * - ODER die Gefährten entdeckt wurden
 * - ODER Frodo weniger als 20 Willenskraft besitzt
 * - ODER Frodo verflucht ist.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "ALARM! SAURONS AUGE IST AKTIV!"
 *    "Bitte akzeptieren Sie nicht alle Cookies."
 *    "Gandalf empfiehlt professionelle Panik."
 *
 * Andernfalls:
 *
 *    "Keine unmittelbare Gefahr erkannt."
 *    "Zeit für ein weiteres Frühstück."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * orkAnzahl | wurdeEntdeckt | willenskraft | istVerflucht
 * ------------------------------------------------------------
 *     0     |     false     |     100      |    false
 *    31     |     false     |     100      |    false
 *     0     |     true      |     100      |    false
 *     0     |     false     |      19      |    false
 *     0     |     false     |     100      |    true
 *    50     |     true      |       5      |    true
 *    30     |     false     |      20      |    false
 *
 * Sage jeweils voraus, ob der Alarm ausgelöst wird.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum reichen 500 Orks plötzlich nicht mehr aus,
 *   um einen Alarm auszulösen?
 * - Warum wäre dieses Warnsystem in unserem Spiel nutzlos?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. GOLLUM IST VERTRAUENSWÜRDIG – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Gollum möchte sich den Gefährten anschließen.
 *
 * Sein Lebenslauf besteht aus folgenden Angaben:
 *
 * Berufserfahrung: 500 Jahre
 * Besondere Fähigkeiten: Schleichen und Fisch essen
 * Schwächen: Schmuck
 * Referenzen: Keine
 *
 * Wenn Gollum NICHT dabei ist:
 *
 *    "Die Gefährten reisen ohne Gollum."
 *    "Der Ring kann unbeaufsichtigt bleiben."
 *
 * Andernfalls:
 *
 *    "Gollum ist Teil der Gruppe."
 *    "Bitte aktivieren Sie die Zwei-Faktor-Authentifizierung."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend den Wert von gollumDabei aus.
 *
 * EXPERIMENT:
 *
 * Teste gollumDabei mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Eine Rast soll in unserer Simulation nur möglich sein,
 * wenn die Gefährten:
 *
 * - NICHT entdeckt wurden
 * - UND NICHT verflucht sind
 * - UND keine Orks in der Nähe sind.
 *
 * Programmiere eine weitere if-else-Verzweigung.
 *
 * Wenn eine Rast möglich ist:
 *
 *    "Rast freigeschaltet!"
 *    "Sam kocht Kartoffeln."
 *
 * Andernfalls:
 *
 *    "Rast nicht möglich!"
 *    "Die Kartoffeln müssen warten."
 *
 * Teste mindestens fünf unterschiedliche Kombinationen.
 *
 * ------------------------------------------------------------
 * 8. DAS MITTELERDE-LEXIKON – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Elrond möchte ein digitales Lexikon sämtlicher
 * Bewohner von Mittelerde entwickeln.
 *
 * Die bisherige Software hat Gandalf als
 * besonders großen Gartenzwerg identifiziert.
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * charakter = "Gandalf"
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Frodo":
 *
 *    "Klasse: Hobbit"
 *    "Besitzt einen Ring und massive Motivationsprobleme."
 *
 * Bei "Sam":
 *
 *    "Klasse: Hobbit"
 *    "Spezialfähigkeit: Kartoffeln in jeder Lebenslage."
 *    "Eigentlicher Projektleiter der gesamten Reise."
 *
 * Bei "Gandalf":
 *
 *    "Klasse: Zauberer"
 *    "Administratorrechte: Unbegrenzt."
 *    "Erscheint niemals zu spät, laut eigener Aussage."
 *
 * Bei "Aragorn":
 *
 *    "Klasse: Waldläufer"
 *    "König von Gondor."
 *    "Hat sein Betriebssystem erfolgreich geupgradet."
 *
 * Bei "Legolas":
 *
 *    "Klasse: Elb"
 *    "Treffsicherheit: 100 Prozent."
 *    "Frisur bleibt selbst bei Systemabstürzen perfekt."
 *
 * Bei "Gimli":
 *
 *    "Klasse: Zwerg"
 *    "Besitzt eine Axt und eine sehr direkte Feedback-Kultur."
 *    "Zählt jeden besiegten Gegner als abgeschlossenes Ticket."
 *
 * Bei "Gollum":
 *
 *    "Klasse: Unbekannt"
 *    "Passwort: MeinSchatz123"
 *    "Datenschutzbeauftragter empfiehlt besondere Vorsicht."
 *
 * Bei "Sauron":
 *
 *    "Klasse: Dunkler Herrscher"
 *    "Betreibt das größte Überwachungssystem Mittelerdes."
 *    "Hat sämtliche Nutzungsbedingungen selbst geschrieben."
 *
 * Bei "Balrog":
 *
 *    "Klasse: Feuerdämon"
 *    "CPU-Temperatur: Kritisch."
 *    "Benötigt dringend einen besseren Kühler."
 *
 * Bei "Pippin":
 *
 *    "Klasse: Hobbit"
 *    "Spezialfähigkeit: Knöpfe drücken, die man nicht drücken soll."
 *    "Hat versehentlich den Produktionsserver neugestartet."
 *
 * Bei "Merry":
 *
 *    "Klasse: Hobbit"
 *    "Spezialfähigkeit: Pippin bei schlechten Ideen unterstützen."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Bewohner von Mittelerde not found!"
 *    "Bitte aktualisieren Sie Ihre Tolkien-Datenbank."
 *
 * EXPERIMENT:
 *
 * Teste alle Charaktere sowie folgende Werte:
 *
 * "gandalf"
 * "GANDALF"
 * "Gandalf "
 * "Dumbledore"
 * "Pikachu"
 * "Windows"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Gandalf " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER MONTAG IN MITTELERDE
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Die Gefährten sind seit mehreren Wochen unterwegs.
 *
 * Frodo ist erschöpft.
 * Gandalf ist verschwunden.
 * Gimli hat Hunger.
 * Legolas hat keine Pfeile mehr.
 * Pippin hat schon wieder etwas angefasst.
 *
 * Aragorn bezeichnet die Situation als:
 *
 * "Eine kleine Abweichung vom Projektplan."
 *
 * Setze folgende Werte:
 *
 * lebensPunkte         = 10
 * ausdauer             = 5
 * lembasBrote          = 0
 * pfeile               = 0
 * gandalfDabei         = false
 * orkAnzahl            = 100
 * hatZweitesFruehstueck = false
 *
 * Programmiere sieben unabhängige if-Anweisungen.
 *
 * Wenn die Lebenspunkte kleiner als 20 sind:
 *
 *    "Frodo benötigt dringend Heilung."
 *
 * Wenn die Ausdauer kleiner als 10 ist:
 *
 *    "Frodo befindet sich im Energiesparmodus."
 *
 * Wenn kein Lembas-Brot vorhanden ist:
 *
 *    "Die Hobbits erklären den Ausnahmezustand."
 *
 * Wenn keine Pfeile vorhanden sind:
 *
 *    "Legolas muss auf Nahkampf-DLC umsteigen."
 *
 * Wenn Gandalf nicht dabei ist:
 *
 *    "Der technische Support ist momentan nicht erreichbar."
 *
 * Wenn mehr als 50 Orks in der Nähe sind:
 *
 *    "Gimli freut sich über das hohe Ticketaufkommen."
 *
 * Wenn kein zweites Frühstück stattgefunden hat:
 *
 *    "Die wichtigste Geschäftsanforderung wurde ignoriert!"
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum erscheinen bei der ersten Variante sieben Meldungen?
 *
 * - Warum erscheint bei der zweiten Variante nur eine?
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
 * 10. LEGOLAS GEGEN GIMLI – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Legolas und Gimli veranstalten einen Wettbewerb.
 *
 * Wer mehr Orks besiegt, gewinnt.
 *
 * Leider haben beide unterschiedliche Vorstellungen
 * davon, wie ein Zähler funktioniert.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * legolasPunkte = 41
 * gimliPunkte   = 41
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(legolasPunkte++);
 * System.out.println(++gimliPunkte);
 *
 * System.out.println(legolasPunkte);
 * System.out.println(gimliPunkte);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * - Warum unterscheiden sich die ersten Ausgaben?
 * - Warum sind die endgültigen Punktestände identisch?
 * - Hat Gimli beim Zählen geschummelt?
 *
 * EXPERIMENT:
 *
 * Setze besiegteOrks auf 49 und untersuche:
 *
 * if (besiegteOrks++ >= 50) {
 *     System.out.println("Achievement: Ork-Jäger!");
 * } else {
 *     System.out.println("Achievement noch nicht erreicht.");
 * }
 *
 * Gib anschließend besiegteOrks aus.
 *
 * Setze besiegteOrks erneut auf 49 und ersetze
 * besiegteOrks++ durch ++besiegteOrks.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist die endgültige Anzahl der besiegten Orks unterschiedlich?
 *
 * Teste anschließend beide Varianten mit:
 *
 * besiegteOrks = 48
 * besiegteOrks = 49
 * besiegteOrks = 50
 *
 * ZUSATZEXPERIMENT:
 *
 * Setze pfeile auf 0 und untersuche:
 *
 * if (pfeile-- > 0) {
 *     System.out.println("Legolas schießt einen Pfeil!");
 * } else {
 *     System.out.println("Keine Pfeile vorhanden!");
 * }
 *
 * Gib anschließend pfeile aus.
 *
 * - Warum besitzt Legolas plötzlich -1 Pfeile?
 * - Warum wird der Wert verändert, obwohl die
 *   Bedingung false ergibt?
 *
 * Programmiere eine bessere Variante, bei der ein
 * Pfeil nur dann abgezogen wird, wenn einer vorhanden ist.
 *
 * Selbst Elben können keine negativen Pfeile verschießen.
 *
 * ------------------------------------------------------------
 * 11. BONUS – DAS GASTHAUS ZUM TÄNZELNDEN PONY
 * ------------------------------------------------------------
 *
 * Willkommen im Gasthaus zum Tänzelnden Pony!
 *
 * Der Wirt hat inzwischen einen Online-Shop eröffnet.
 *
 * Leider funktioniert die Bezahlung ausschließlich
 * mit Goldmünzen und nicht mit legendären Ringen.
 *
 * Das Sortiment:
 *
 * Lembas-Brot:           20 Goldmünzen
 * Heiltrank:             50 Goldmünzen
 * Pfeil:                 10 Goldmünzen
 * Kartoffel:              5 Goldmünzen
 * Zweites Frühstück:     30 Goldmünzen
 * Gandalf-Actionfigur:  999 Goldmünzen
 *
 * Die Gandalf-Actionfigur besitzt einen eingebauten
 * Lautsprecher mit der Funktion "YOU SHALL NOT PASS".
 *
 * Batterien sind nicht enthalten.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt           = "Kartoffel"
 * preis             = 0
 * kartoffeln        = 0
 * gandalfFiguren    = 0
 *
 * Verwende eine if-else-if-else-Verzweigung, um anhand
 * des Produktnamens den passenden Preis zu ermitteln.
 *
 * Bei einem unbekannten Produkt:
 *
 * - Setze preis auf 0.
 * - Gib folgende Meldungen aus:
 *
 *   "Dieses Produkt existiert nicht!"
 *   "Der Eine Ring ist ausdrücklich nicht im Angebot."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Goldmünzen vorhanden sind:
 *
 * - Ziehe den Preis von goldMuenzen ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn Lembas-Brot gekauft wurde,
 *   erhöhe lembasBrote um 1.
 *
 * - Wenn ein Heiltrank gekauft wurde,
 *   erhöhe heilTraenke um 1.
 *
 * - Wenn ein Pfeil gekauft wurde,
 *   erhöhe pfeile um 1.
 *
 * - Wenn eine Kartoffel gekauft wurde,
 *   erhöhe kartoffeln um 1.
 *
 * - Wenn ein zweites Frühstück gekauft wurde,
 *   setze hatZweitesFruehstueck auf true.
 *
 * - Wenn eine Gandalf-Actionfigur gekauft wurde,
 *   erhöhe gandalfFiguren um 1.
 *
 * Andernfalls:
 *
 *   "Kauf nicht möglich!"
 *   "Gollum bietet allerdings fragwürdige Kredite an."
 *
 * Gib anschließend den verbleibenden Kontostand
 * und den aktuellen Inventarbestand aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Kartoffel kaufen mit 500 Goldmünzen.
 *
 * b) Heiltrank kaufen mit genau 50 Goldmünzen.
 *
 * c) Gandalf-Actionfigur kaufen mit 998 Goldmünzen.
 *
 * d) Zweites Frühstück kaufen mit 30 Goldmünzen.
 *
 * e) Unbekanntes Produkt kaufen mit 99999 Goldmünzen.
 *
 * f) Pfeil kaufen mit 0 Goldmünzen.
 *
 * g) Lembas-Brot kaufen mit genau 20 Goldmünzen.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * Mittelerde benötigt keine weitere Finanzkrise.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DIE TORE VON MORIA
 * ------------------------------------------------------------
 *
 * Die Gefährten stehen vor den Toren von Moria.
 *
 * Gandalf hat sein Passwort vergessen.
 *
 * Nach drei falschen Versuchen wurde sein Benutzerkonto
 * für 30 Minuten gesperrt.
 *
 * Legolas empfiehlt, den Router neu zu starten.
 * Gimli möchte das Problem mit seiner Axt lösen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * passwort           = "Mellon"
 * versuche           = 2
 * torAktiv           = true
 * kontoGesperrt      = false
 * hatGeheimSchluessel = false
 *
 * Das Tor darf in unserer Simulation geöffnet werden,
 * wenn:
 *
 * - Das Tor aktiv ist
 * - UND das Benutzerkonto NICHT gesperrt ist
 * - UND mindestens ein Gefährte vorhanden ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Das Passwort lautet "Mellon"
 *     UND es gab weniger als 3 Fehlversuche.
 *
 *   - Ein Geheimschlüssel ist vorhanden.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren,
 * equals() und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "TOR GEÖFFNET!"
 *    "Willkommen in Moria."
 *    "Gandalf behauptet, er habe das Passwort gewusst."
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Bitte wenden Sie sich an den Zwergen-Administrator."
 *    "Supportzeiten: Montag bis Freitag, 3000 v. Z. bis heute."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Das Tor wird erfolgreich geöffnet.
 *
 * b) Das Passwort ist falsch.
 *
 * c) Das Passwort ist korrekt, aber das Konto ist gesperrt.
 *
 * d) Das Passwort ist falsch, aber ein Geheimschlüssel
 *    ist vorhanden und alle übrigen Voraussetzungen stimmen.
 *
 * e) Das Tor ist nicht aktiv.
 *
 * f) Das Passwort ist korrekt, aber es gab genau
 *    3 Fehlversuche und kein Geheimschlüssel ist vorhanden.
 *
 * g) Das Passwort ist korrekt und es gab genau
 *    2 Fehlversuche.
 *
 * h) Es sind keine Gefährten mehr vorhanden.
 *
 * Entferne anschließend testweise die Klammern
 * um die Bedingung mit dem Geheimschlüssel.
 *
 * Setze torAktiv auf false und
 * hatGeheimSchluessel auf true.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Kann der Geheimschlüssel plötzlich sämtliche
 *   anderen Voraussetzungen umgehen?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – DER SCHICKSALSBERG
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Gefährten!
 *
 * Nach zahlreichen Ork-Begegnungen, 47 Frühstückspausen
 * und ungefähr 900 Diskussionen über den richtigen Weg
 * erreicht Frodo endlich den Schicksalsberg.
 *
 * Sauron hat inzwischen ein Unternehmen gegründet:
 *
 * "Mordor Enterprise Solutions GmbH"
 *
 * Geschäftsführer: Sauron
 * Personalabteilung: Saruman
 * IT-Support: Gollum
 * Brandschutzbeauftragter: Balrog
 *
 * Das Geschäftsmodell:
 *
 * - Mittelerde übernehmen.
 * - Sämtliche Administratorrechte besitzen.
 * - Meetings ohne Agenda veranstalten.
 * - Den Einen Ring als Software-Abonnement verkaufen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * amSchicksalsberg    = true
 * samDabei            = true
 * sauronBesiegt       = false
 * ringVernichtet      = false
 * schicksalsbergAktiv = true
 * hatElbenMagie       = false
 *
 * Der Eine Ring darf in unserer Spielsimulation
 * vernichtet werden, wenn:
 *
 * - Frodo den Ring besitzt
 * - UND Frodo am Schicksalsberg angekommen ist
 * - UND der Schicksalsberg aktiv ist
 * - UND Frodo mehr als 0 Lebenspunkte besitzt
 * - UND Frodo NICHT verflucht ist
 * - UND der Ring noch NICHT vernichtet wurde
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Frodo besitzt mindestens 80 Willenskraft.
 *
 *   - Frodo besitzt mindestens 40 Willenskraft
 *     UND Sam ist dabei.
 *
 *   - Gandalf ist dabei
 *     UND Elbenmagie ist verfügbar.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze ringVernichtet auf true.
 * - Setze sauronBesiegt auf true.
 * - Setze hatRing auf false.
 *
 * Gib folgende Meldungen aus:
 *
 *    "MISSION COMPLETE!"
 *    "Der Eine Ring wurde vernichtet!"
 *    "Saurons Administratorrechte wurden entzogen."
 *    "MordorOS wurde erfolgreich heruntergefahren."
 *    "Sam fragt, ob es jetzt endlich Kartoffeln gibt."
 *
 * Andernfalls:
 *
 *    "MISSION FAILED!"
 *    "Sauron besitzt weiterhin Administratorrechte."
 *    "Bitte erstellen Sie ein Support-Ticket."
 *    "Geschätzte Bearbeitungszeit: Ein weiteres Zeitalter."
 *
 * Gib anschließend folgende Variablen aus:
 *
 * ringVernichtet
 * sauronBesiegt
 * hatRing
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Alle Grundvoraussetzungen erfüllt,
 *    Frodo besitzt 100 Willenskraft.
 *
 * b) Frodo besitzt genau 80 Willenskraft,
 *    Sam und Gandalf sind nicht dabei.
 *
 * c) Frodo besitzt genau 40 Willenskraft
 *    und Sam ist dabei.
 *
 * d) Frodo besitzt 39 Willenskraft,
 *    Sam ist dabei, aber keine Elbenmagie ist verfügbar.
 *
 * e) Frodo besitzt nur 10 Willenskraft,
 *    Gandalf und Elbenmagie sind verfügbar.
 *
 * f) Frodo besitzt 100 Willenskraft,
 *    aber er hat den Ring nicht.
 *
 * g) Alle Voraussetzungen sind erfüllt,
 *    aber Frodo ist verflucht.
 *
 * h) Alle Voraussetzungen sind erfüllt,
 *    aber der Schicksalsberg ist nicht aktiv.
 *
 * i) Der Ring wurde bereits vernichtet.
 *
 * j) Frodo besitzt genau 0 Lebenspunkte.
 *
 * Setze die veränderten Variablen vor jedem Test zurück.
 *
 * ------------------------------------------------------------
 * 14. BONUS-BONUS – DIE HOBBIT-NOTFALLVERSORGUNG
 * ------------------------------------------------------------
 *
 * Der Ring wurde vernichtet.
 *
 * Sauron wurde besiegt.
 *
 * Mittelerde ist gerettet.
 *
 * Pippin hat trotzdem Hunger.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * fruehstuecke       = 1
 * kartoffelVorrat    = 10
 * pilze              = 5
 * hatMittagGegessen  = false
 *
 * Programmiere unabhängige if-Anweisungen.
 *
 * Wenn weniger als zwei Frühstücke stattgefunden haben:
 *
 *    "WARNUNG: Hobbit-Mindestanforderungen nicht erfüllt!"
 *
 * Wenn weniger als fünf Kartoffeln vorhanden sind:
 *
 *    "Sam eröffnet ein kritisches Support-Ticket."
 *
 * Wenn keine Pilze vorhanden sind:
 *
 *    "Merry und Pippin starten eine neue Nebenquest."
 *
 * Wenn noch kein Mittagessen stattgefunden hat:
 *
 *    "Der nächste Tagesordnungspunkt lautet: Essen."
 *
 * Wenn alle vier Probleme gleichzeitig auftreten:
 *
 *    "HOBBIT APOKALYPSE!"
 *    "Das Ende Mittelerdes ist näher als gedacht."
 *
 * Die letzte Meldung soll zusätzlich zu allen anderen
 * zutreffenden Meldungen erscheinen.
 *
 * Überlege:
 *
 * - Benötigst du mehrere unabhängige if-Anweisungen?
 * - Benötigst du eine if-else-if-Kette?
 * - Welche logischen Operatoren sind notwendig?
 *
 * Teste verschiedene Kombinationen.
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
 * - Fehlermeldungen dürfen gerne noch lustiger sein.
 * - Sauron bekommt keine Administratorrechte.
 * - Gollum darf keine Passwörter verwalten.
 * - Pippin darf keine Produktionsserver bedienen.
 * - Balrogs dürfen nicht im Serverraum übernachten.
 * - Gimlis Axt ist kein gültiges Debugging-Werkzeug.
 * - Legolas darf seine Punkte nicht heimlich erhöhen.
 * - Gandalf darf keine Exceptions mit Magie unterdrücken.
 * - Das zweite Frühstück ist keine optionale Anforderung.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 50 Lembas-Brote
 * + 300 Kartoffeln
 * + 10000 Goldmünzen
 * + 1 funktionierender Palantír mit WLAN
 * + 1 Mithril-Rüstung mit USB-C-Anschluss
 * + 1 Gandalf mit Java-Zertifikat
 * + 2 Frühstücke
 * + 0 NullPointerExceptions
 * - 1 dunkler Herrscher
 *
 * Dein neuer legendärer Titel:
 *
 *              "Lord of the Java Rings"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "The Fellowship of the IF"
 * Erste Verzweigung erfolgreich programmiert.
 *
 * "The Two Operators"
 * UND und ODER erfolgreich angewendet.
 *
 * "The Return of the Else"
 * Sämtliche Alternativen korrekt programmiert.
 *
 * "An Unexpected Exception"
 * Einen eigenen Programmierfehler gefunden.
 *
 * "The Desolation of Syntax"
 * Sämtliche Syntaxfehler erfolgreich behoben.
 *
 * "You Shall Not Compile!"
 * Ein fehlendes Semikolon entdeckt.
 *
 * "One Does Not Simply Walk into Production"
 * Das Programm vor der Veröffentlichung getestet.
 *
 * "My Precious Variable"
 * Variablen korrekt verwendet.
 *
 * "The Battle of the Five Booleans"
 * Mehrere logische Bedingungen erfolgreich kombiniert.
 *
 * "The Mines of Memory"
 * Den Unterschied zwischen Zuweisung und Vergleich verstanden.
 *
 * "Gandalf the Debugger"
 * Sämtliche Grenzwerte erfolgreich getestet.
 *
 * "The Eye of Sauron"
 * Einen besonders gut versteckten Fehler entdeckt.
 *
 * "Second BreakfastException"
 * Eine wichtige Hobbit-Anforderung vergessen.
 *
 * "The Lord of the Strings"
 * Strings erfolgreich mit equals() verglichen.
 *
 * "There and Back Again"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * "One Branch to Rule Them All"
 * Die perfekte if-else-if-Kette programmiert.
 *
 * "The Ring Has Been Deprecated"
 * Saurons Legacy-Code erfolgreich ersetzt.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - Zu Fuß nach Mordor laufen.
 * - Gollum den Unterschied zwischen = und == erklären.
 * - Gandalf bei der Passwortwiederherstellung helfen.
 * - 1000 Kartoffeln für Sam schälen.
 * - Sämtliche Orks alphabetisch sortieren.
 * - Saurons Legacy-Code dokumentieren.
 * - Gimli erklären, warum eine Axt kein Debugger ist.
 * - Legolas den Unterschied zwischen ++i und i++ erklären.
 * - Pippin erklären, warum man nicht direkt in main pusht.
 * - Einen Balrog mit einem USB-Ventilator kühlen.
 * - Den Einen Ring in COBOL neu programmieren.
 *
 * ============================================================
 *
 * Frodo:
 *
 * "Ich wünschte, der Ring wäre nie zu mir gekommen."
 *
 * Gandalf:
 *
 * "Ich wünschte, du hättest Unit-Tests geschrieben."
 *
 * Gollum:
 *
 * "Mein Schaaaaatz... mein Quellcode!"
 *
 * Legolas:
 *
 * "Das waren 42!"
 *
 * Gimli:
 *
 * "Bei mir auch! Ich habe Präfix verwendet!"
 *
 * Pippin:
 *
 * "Was ist mit dem zweiten Frühstück?"
 *
 * Sauron:
 *
 * "Auf meinem Rechner funktioniert es!"
 *
 * Gandalf:
 *
 * "YOU SHALL NOT PUSH TO MAIN!"
 *
 * Compiler:
 *
 * "BUILD SUCCESSFUL!"
 *
 * ============================================================
 * EIN CODE, SIE ZU KNECHTEN,
 * SIE ALLE ZU FINDEN,
 * INS REPOSITORY ZU TREIBEN
 * UND EWIG AN JAVA ZU BINDEN.
 *
 * MÖGE DIE JVM MIT EUCH SEIN!
 * ============================================================
 */
}
