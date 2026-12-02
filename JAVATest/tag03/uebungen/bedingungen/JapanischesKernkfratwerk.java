package tag03.uebungen.bedingungen;

public class JapanischesKernkfratwerk {
    /*
 * ============================================================
 * AUFGABE: JAPANISCHES KERNKRAFTWERK – NUCLEAR JAVA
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
 * Willkommen im japanischen Kernkraftwerk Java no Chikara!
 *
 * Das modernste Kraftwerk des Landes besitzt:
 *
 * - Einen hochmodernen Kontrollraum.
 * - Einen Kaffeeautomaten aus dem Jahr 1987.
 * - Einen Roboter namens Sushi-3000.
 * - Einen Server, auf dem noch Windows 98 läuft.
 * - Einen Praktikanten, der sämtliche Knöpfe ausprobieren möchte.
 *
 * Godzilla wurde auf dem Besucherparkplatz gesichtet.
 *
 * Die Geschäftsführung behauptet, es handle sich lediglich
 * um einen etwas größeren Gecko.
 *
 * Der bisherige Softwareentwickler hat gekündigt.
 *
 * Seine letzte Nachricht:
 *
 * "Ich habe nur eine Kleinigkeit geändert."
 *
 * Du bist der neue Java-Entwickler und sollst das
 * Verwaltungs- und Anzeigesystem des Kraftwerks programmieren.
 *
 * WICHTIG:
 *
 * Das Kraftwerk ist vollständig erfunden.
 * Sämtliche Regeln und Werte gehören zu einer fiktiven,
 * comicartigen Spielsimulation.
 * Sie haben nichts mit der Steuerung oder Sicherheit
 * eines echten Kernkraftwerks zu tun.
 *
 * ------------------------------------------------------------
 * 1. WILLKOMMEN IM KONTROLLRAUM
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens NuclearJava
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * mitarbeiterName     = "Professor Tanaka"
 * kraftwerkName       = "Java no Chikara"
 * energiePunkte       = 80
 * robotAkku           = 60
 * chaosLevel          = 40
 * mitarbeiter         = 12
 * besucher            = 50
 * kaffee              = 5
 * sushiPortionen      = 10
 * budget              = 5000
 * godzillaGroesse     = 120.5
 * offeneTickets       = 42
 *
 * godzillaInSicht     = false
 * hatMitarbeiterKarte = true
 * wlanVerfuegbar      = true
 * roboterAktiv        = true
 * simulationAktiv     = true
 * istAdmin            = false
 * hatGeheimCode       = false
 * japanischModus      = true
 *
 * Gib den Mitarbeiternamen, den Namen des Kraftwerks,
 * die Energiepunkte und die Anzahl offener Tickets aus.
 *
 * ------------------------------------------------------------
 * 2. DER KONTROLLRAUM – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Der Kontrollraum benötigt ein neues Meldesystem.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn der Roboter-Akku weniger als 20 Prozent besitzt:
 *
 *    "Sushi-3000 benötigt eine Steckdose!"
 *    "Der Roboter befindet sich im Kartoffelmodus."
 *
 * b) Wenn mehr als 50 Support-Tickets offen sind:
 *
 *    "Die IT-Abteilung befindet sich im Ausnahmezustand."
 *
 * c) Wenn Godzilla in Sicht ist:
 *
 *    "GODZILLA ERKANNT!"
 *    "Bitte informieren Sie die Parkplatzverwaltung."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Systemdiagnose abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * robotAkku       = 10
 * offeneTickets   = 99
 * godzillaInSicht = true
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
 * Teste außerdem die Grenzwerte 19, 20 und 21
 * für den Roboter-Akku.
 *
 * ------------------------------------------------------------
 * 3. DER KAFFEEAUTOMAT – IF-ELSE
 * ------------------------------------------------------------
 *
 * Die wichtigste Maschine der IT-Abteilung ist ausgefallen.
 *
 * Nein, nicht der Server.
 *
 * Der Kaffeeautomat!
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens ein Kaffee vorhanden ist:
 *
 * - Verringere kaffee um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldungen aus:
 *
 *    "Kaffee erfolgreich ausgegeben!"
 *    "Entwickler.exe wurde erfolgreich gestartet."
 *
 * Andernfalls:
 *
 *    "ERROR 404: Kaffee not found!"
 *    "Die IT-Abteilung wechselt in den Energiesparmodus."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für kaffee:
 *
 * 5, 3, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte kaffee-- innerhalb des if-Blocks stehen?
 *
 * - Was passiert, wenn genau ein Kaffee vorhanden ist?
 *
 * - Wird der else-Block ausgeführt, nachdem der letzte
 *   Kaffee ausgegeben wurde?
 *
 * - Warum werden nicht automatisch alle Kaffees ausgegeben?
 *
 * - Was passiert, wenn du kaffee-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. DER CHAOS-SCANNER – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Professor Tanaka hat eine Chaos-Skala entwickelt.
 *
 * 0   = Alle Mitarbeiter sind entspannt.
 * 100 = Godzilla hat das Büro des Geschäftsführers übernommen.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Chaos-Level kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger Messwert!"
 *    "Hat der Praktikant wieder die Excel-Tabelle verändert?"
 *
 * Chaos-Level genau 0:
 *
 *    "Absolut kein Chaos."
 *    "Das ist für eine IT-Abteilung äußerst verdächtig."
 *
 * Chaos-Level kleiner als 25:
 *
 *    "Alles entspannt. Sushi-Pause empfohlen."
 *
 * Chaos-Level kleiner als 50:
 *
 *    "Normaler Büroalltag."
 *    "Der Drucker verweigert bereits die Zusammenarbeit."
 *
 * Chaos-Level kleiner als 80:
 *
 *    "Erhöhtes Bürochaos."
 *    "Sushi-3000 hat sämtliche Mauszeiger gefressen."
 *
 * Chaos-Level kleiner als 100:
 *
 *    "MAXIMALES BÜROCHAOS!"
 *    "Das Management ist plötzlich im Homeoffice."
 *
 * Andernfalls:
 *
 *    "FINAL BOSS: GODZILLA!"
 *    "Epische Bossmusik wird geladen..."
 *
 * EXPERIMENT:
 *
 * Teste folgende Werte für chaosLevel:
 *
 * -10, 0, 1, 24, 25, 49, 50, 79, 80, 99, 100, 101
 *
 * Sage vor jedem Programmstart die erwartete Ausgabe voraus.
 *
 * ZUSATZFRAGE:
 *
 * Was passiert, wenn du die Prüfung auf weniger als
 * 80 Chaospunkte vor die Prüfung auf weniger als
 * 25 Chaospunkte setzt?
 *
 * Teste es mit chaosLevel = 10.
 *
 * - Welche Meldung erscheint jetzt?
 * - Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * ------------------------------------------------------------
 * 5. ZUGANG ZUR KANTINE – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Die Mitarbeiter möchten ihre Mittagspause machen.
 *
 * Der Kantinenroboter Sushi-3000 nimmt seine
 * Zugangsregeln allerdings sehr ernst.
 *
 * Ein Mitarbeiter bekommt eine Sushi-Portion, wenn:
 *
 * - Eine Mitarbeiterkarte vorhanden ist.
 * - UND der Roboter aktiv ist.
 * - UND mindestens eine Sushi-Portion vorhanden ist.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Verringere sushiPortionen um 1.
 *
 * - Gib folgende Meldungen aus:
 *
 *    "ITADAKIMASU! Guten Appetit!"
 *    "Sushi erfolgreich ausgegeben."
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Sushi-3000 empfiehlt eine Reiswaffel."
 *
 * Gib anschließend die Anzahl der Sushi-Portionen aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 * b) Die Mitarbeiterkarte fehlt.
 * c) Der Roboter ist nicht aktiv.
 * d) Es ist kein Sushi mehr vorhanden.
 * e) Es ist genau eine Portion vorhanden.
 * f) Keine Voraussetzung ist erfüllt.
 *
 * Setze vor jedem Experiment die benötigten Werte neu.
 *
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 * - Welche Bedingungen müssen gleichzeitig erfüllt sein?
 *
 * ------------------------------------------------------------
 * 6. DAS BÜRO-ALARMSYSTEM – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Professor Tanaka möchte automatisch informiert werden,
 * wenn im Büro etwas schiefläuft.
 *
 * Das Meldesystem soll eine Warnung anzeigen, wenn:
 *
 * - Kein Kaffee vorhanden ist
 * - ODER kein WLAN verfügbar ist
 * - ODER mehr als 100 Support-Tickets offen sind
 * - ODER Godzilla in Sicht ist.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "BÜRO-ALARM!"
 *    "Bitte bewahren Sie professionelle Panik."
 *
 * Andernfalls:
 *
 *    "Alle Bürosysteme funktionieren."
 *    "Bitte diesen seltenen Moment dokumentieren."
 *
 * EXPERIMENT:
 *
 * kaffee | wlanVerfuegbar | offeneTickets | godzillaInSicht
 * ------------------------------------------------------------
 *    5   |      true      |      10       |      false
 *    0   |      true      |      10       |      false
 *    5   |      false     |      10       |      false
 *    5   |      true      |     101       |      false
 *    5   |      true      |      10       |      true
 *    0   |      false     |     999       |      true
 *    1   |      true      |     100       |      false
 *
 * Sage jeweils voraus, ob eine Warnung erscheint.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum reicht Godzilla plötzlich nicht mehr aus,
 *   um eine Meldung auszulösen?
 * - Warum müssen bei && alle Bedingungen wahr sein?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. GODZILLA AUF DEM PARKPLATZ – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Die Mitarbeiter möchten ihre Fahrzeuge abholen.
 *
 * Godzilla betrachtet den Parkplatz allerdings
 * als seinen persönlichen Spielplatz.
 *
 * Wenn Godzilla NICHT in Sicht ist:
 *
 *    "Parkplatz im Spiel verfügbar."
 *    "Sie können Ihren virtuellen Firmenwagen abholen."
 *
 * Andernfalls:
 *
 *    "Parkplatz momentan belegt."
 *    "Ein Großkunde benötigt ungefähr 200 Stellplätze."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend den Wert von godzillaInSicht aus.
 *
 * EXPERIMENT:
 *
 * Teste godzillaInSicht mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Sushi-3000 darf seine virtuelle Mittagspause beginnen,
 * wenn:
 *
 * - Godzilla NICHT in Sicht ist
 * - UND der Roboter NICHT aktiv ist
 * - UND mindestens eine Sushi-Portion vorhanden ist.
 *
 * Programmiere eine weitere if-else-Verzweigung.
 *
 * Teste mindestens fünf unterschiedliche Kombinationen.
 *
 * ------------------------------------------------------------
 * 8. DAS KRAFTWERK-LEXIKON – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Das Informationssystem soll verschiedene Mitarbeiter,
 * Maschinen und Kreaturen erkennen.
 *
 * Die bisherige Software hat Godzilla als Drucker erkannt.
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * objekt = "Godzilla"
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Godzilla":
 *
 *    "Kategorie: Legendäres Monster"
 *    "Benötigt einen außergewöhnlich großen Bürostuhl."
 *
 * Bei "Sushi-3000":
 *
 *    "Kategorie: Kantinenroboter"
 *    "Betriebssystem: SushiOS 2.0"
 *
 * Bei "Professor Tanaka":
 *
 *    "Kategorie: Wissenschaftler"
 *    "Besitzt drei Doktortitel und 47 offene Browser-Tabs."
 *
 * Bei "Praktikant":
 *
 *    "Kategorie: Unbekannter Risikofaktor"
 *    "Hat bereits sämtliche Knöpfe im Aufzug getestet."
 *
 * Bei "Drucker":
 *
 *    "Kategorie: Endgegner der IT-Abteilung"
 *    "Fehlermeldung: Papierstau, obwohl kein Papier vorhanden."
 *
 * Bei "Kaffeeautomat":
 *
 *    "Kategorie: Wichtigste Büroinfrastruktur"
 *    "Ohne Kaffee findet keine Softwareentwicklung statt."
 *
 * Bei "Server":
 *
 *    "Kategorie: Legacy-Hardware"
 *    "Letzter Neustart: Irgendwann im letzten Jahrhundert."
 *
 * Bei "Mothra":
 *
 *    "Kategorie: Legendäres Flugmonster"
 *    "Benötigt eine Sondergenehmigung für den Bürolüfter."
 *
 * Bei "Pikachu":
 *
 *    "Kategorie: Falsches Franchise"
 *    "Bitte an Professor Eich weiterleiten."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Objekt not found!"
 *    "Bitte aktualisieren Sie Ihre Monster-Datenbank."
 *
 * EXPERIMENT:
 *
 * Teste alle Objekte sowie folgende Werte:
 *
 * "godzilla"
 * "GODZILLA"
 * "Godzilla "
 * "Windows"
 * "Kartoffel"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Godzilla " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER MONTAG IN JAPAN
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Es ist Montagmorgen, 08:01 Uhr.
 *
 * Godzilla sitzt auf dem Besucherparkplatz.
 * Sushi-3000 hat seinen Akku vergessen aufzuladen.
 * Der Praktikant hat das WLAN-Passwort geändert.
 * Der Kaffeeautomat ist leer.
 *
 * Der Geschäftsführer bezeichnet die Situation als:
 *
 * "Eine ausgezeichnete Gelegenheit zur Prozessoptimierung."
 *
 * Setze folgende Werte:
 *
 * robotAkku       = 5
 * kaffee          = 0
 * sushiPortionen  = 0
 * wlanVerfuegbar  = false
 * offeneTickets   = 999
 * godzillaInSicht = true
 * besucher        = 500
 *
 * Programmiere sieben unabhängige if-Anweisungen.
 *
 * Wenn der Roboter-Akku weniger als 10 Prozent besitzt:
 *
 *    "Sushi-3000 befindet sich im Energiesparmodus."
 *
 * Wenn kein Kaffee vorhanden ist:
 *
 *    "Die Entwickler haben ihre Motivation verloren."
 *
 * Wenn keine Sushi-Portionen vorhanden sind:
 *
 *    "Kantine.exe reagiert nicht."
 *
 * Wenn kein WLAN verfügbar ist:
 *
 *    "Stack Overflow nicht erreichbar!"
 *
 * Wenn mehr als 100 Support-Tickets offen sind:
 *
 *    "Das nächste Daily Scrum dauert vermutlich drei Wochen."
 *
 * Wenn Godzilla in Sicht ist:
 *
 *    "Godzilla möchte einen Termin mit der Geschäftsführung."
 *
 * Wenn mehr als 200 Besucher anwesend sind:
 *
 *    "Besucherzentrum überfüllt!"
 *    "Bitte installieren Sie das Besucher-Erweiterungs-DLC."
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum werden bei der ersten Variante alle sieben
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
 * 10. SUSHI-3000 – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Der Kantinenroboter soll die Anzahl der Sushi-Portionen
 * korrekt verwalten.
 *
 * Leider hat der Praktikant Präfix und Postfix verwechselt.
 *
 * In der Buchhaltung existieren inzwischen mehr
 * Sushi-Portionen als in der gesamten Kantine.
 *
 * Setze sushiPortionen auf 10.
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(sushiPortionen--);
 * System.out.println(--sushiPortionen);
 * System.out.println(sushiPortionen);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * EXPERIMENT:
 *
 * Setze sushiPortionen auf 1 und untersuche:
 *
 * if (sushiPortionen-- > 0) {
 *     System.out.println("Sushi erfolgreich ausgegeben!");
 * } else {
 *     System.out.println("Kein Sushi vorhanden!");
 * }
 *
 * Gib anschließend sushiPortionen aus.
 *
 * Setze sushiPortionen erneut auf 1 und ersetze
 * sushiPortionen-- durch --sushiPortionen.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist die endgültige Anzahl der Portionen unterschiedlich?
 *
 * Teste anschließend beide Varianten mit:
 *
 * sushiPortionen = 0
 * sushiPortionen = 1
 * sushiPortionen = 2
 *
 * ZUSATZEXPERIMENT:
 *
 * Setze offeneTickets auf 99 und untersuche:
 *
 * if (++offeneTickets >= 100) {
 *     System.out.println("Achievement: 100 offene Tickets!");
 * }
 *
 * Gib anschließend offeneTickets aus.
 *
 * Setze offeneTickets erneut auf 99 und ersetze
 * den Präfix-Operator durch den Postfix-Operator.
 *
 * - Welche Meldung erscheint jeweils?
 * - Warum ist der Endwert trotzdem identisch?
 *
 * ZUSATZAUFGABE:
 *
 * Programmiere eine bessere Sushi-Ausgabe, bei der
 * niemals negative Portionen entstehen können,
 * sofern der Anfangsbestand nicht negativ ist.
 *
 * Negative Sushi-Portionen sind keine japanische Spezialität.
 *
 * ------------------------------------------------------------
 * 11. BONUS – DER JAPANISCHE VERKAUFSAUTOMAT
 * ------------------------------------------------------------
 *
 * In Japan gibt es für fast alles einen Verkaufsautomaten.
 *
 * Selbst Godzilla besitzt inzwischen einen eigenen.
 *
 * Das Sortiment:
 *
 * Kaffee:                 150 Yen
 * Sushi:                  500 Yen
 * Ramen:                  800 Yen
 * Energy-Drink:           250 Yen
 * Godzilla-Figur:        2500 Yen
 * USB-Kabel:             1000 Yen
 * Funktionierender Drucker: 999999 Yen
 *
 * Der funktionierende Drucker ist ein legendärer Gegenstand.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt             = "Ramen"
 * preis               = 0
 * ramenPortionen      = 0
 * energyDrinks        = 0
 * godzillaFiguren     = 0
 * usbKabel            = 0
 * hatDrucker          = false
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
 *    "Ein echter Godzilla passt nicht in den Automaten."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Budget vorhanden ist:
 *
 * - Ziehe den Preis von budget ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn Kaffee gekauft wurde, erhöhe kaffee um 1.
 *
 * - Wenn Sushi gekauft wurde, erhöhe sushiPortionen um 1.
 *
 * - Wenn Ramen gekauft wurde, erhöhe ramenPortionen um 1.
 *
 * - Wenn ein Energy-Drink gekauft wurde,
 *   erhöhe energyDrinks um 1.
 *
 * - Wenn eine Godzilla-Figur gekauft wurde,
 *   erhöhe godzillaFiguren um 1.
 *
 * - Wenn ein USB-Kabel gekauft wurde, erhöhe usbKabel um 1.
 *
 * - Wenn ein Drucker gekauft wurde, setze hatDrucker auf true.
 *
 * Andernfalls:
 *
 *    "Kauf nicht möglich!"
 *    "Der Automat akzeptiert keine Erfahrungspunkte."
 *    "Auch eine Java-Zertifizierung ist kein Zahlungsmittel."
 *
 * Gib anschließend das verbleibende Budget
 * und den aktuellen Inventarbestand aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Ramen kaufen mit 5000 Yen.
 *
 * b) Kaffee kaufen mit genau 150 Yen.
 *
 * c) Godzilla-Figur kaufen mit 2499 Yen.
 *
 * d) Sushi kaufen mit genau 500 Yen.
 *
 * e) Unbekanntes Produkt kaufen mit 99999 Yen.
 *
 * f) Energy-Drink kaufen mit 0 Yen.
 *
 * g) Funktionierenden Drucker kaufen mit 1000000 Yen.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass das Budget bei einem gültigen
 * Anfangswert niemals negativ wird.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DER GEHEIME GODZILLA-GAMING-RAUM
 * ------------------------------------------------------------
 *
 * Unter dem Besucherzentrum befindet sich ein geheimer
 * Gaming-Raum für die Mittagspause der Mitarbeiter.
 *
 * Dort stehen:
 *
 * - Eine Nintendo-Konsole.
 * - Ein Gaming-PC mit übertriebener RGB-Beleuchtung.
 * - Ein lebensgroßer Godzilla-Simulator.
 * - Ein Kühlschrank voller Energy-Drinks.
 *
 * Professor Tanaka hat ein Zugangssystem für das
 * virtuelle Minispiel entwickelt.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * hatGamingTicket    = true
 * highscore          = 5000
 * gamingRaumAktiv    = true
 * spielerGesperrt    = false
 * feierabend         = true
 *
 * Das Minispiel darf gestartet werden, wenn:
 *
 * - Der Gaming-Raum aktiv ist
 * - UND der Spieler NICHT gesperrt ist
 * - UND Feierabend ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Spieler besitzt ein Gaming-Ticket
 *     UND hat mindestens 5000 Highscore-Punkte.
 *
 *   - Der Spieler besitzt einen Geheimcode.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren
 * und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "MINISPIEL FREIGESCHALTET!"
 *    "Godzilla Simulator 3000 wird geladen."
 *    "Achievement unlocked: Nuclear Gamer!"
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Bitte erledige zuerst deine Support-Tickets."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Das Minispiel wird erfolgreich gestartet.
 *
 * b) Der Spieler besitzt kein Gaming-Ticket
 *    und keinen Geheimcode.
 *
 * c) Der Spieler besitzt genau 5000 Highscore-Punkte
 *    und alle weiteren Voraussetzungen sind erfüllt.
 *
 * d) Der Spieler besitzt nur 4999 Punkte
 *    und keinen Geheimcode.
 *
 * e) Der Spieler darf trotz fehlendem Ticket spielen,
 *    weil er einen Geheimcode besitzt.
 *
 * f) Der Spieler besitzt sämtliche Berechtigungen,
 *    aber es ist noch kein Feierabend.
 *
 * g) Der Gaming-Raum ist nicht aktiv.
 *
 * h) Der Spieler wurde gesperrt.
 *
 * Entferne anschließend testweise die äußeren Klammern
 * um die beiden alternativen Spielberechtigungen.
 *
 * Setze feierabend auf false und
 * hatGeheimCode auf true.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Kann der Geheimcode plötzlich sämtliche anderen
 *   Voraussetzungen umgehen?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – GODZILLA GEGEN MECHAGODZILLA
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Java-Entwickler!
 *
 * Professor Tanaka hat für das Besucherzentrum
 * ein Computerspiel entwickelt.
 *
 * GODZILLA VS. MECHAGODZILLA – JAVA EDITION
 *
 * Leider besteht der Quellcode bisher ausschließlich
 * aus einer Variablendeklaration und 800 TODO-Kommentaren.
 *
 * Du sollst die Spiellogik vervollständigen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * godzillaLebensPunkte = 100
 * mechagodzillaKP      = 200
 * spezialAngriff       = 80
 * spielLevel           = 15
 * hatPowerUp           = true
 * hatBonusSchild       = true
 * spielGestartet       = false
 * bossBesiegt          = false
 * spielerBetreut       = true
 *
 * Der virtuelle Bosskampf darf gestartet werden, wenn:
 *
 * - Die Spielsimulation aktiv ist
 * - UND der Boss noch NICHT besiegt wurde
 * - UND Mechagodzilla mehr als 0 Lebenspunkte besitzt
 * - UND Godzilla mindestens 50 Lebenspunkte besitzt
 * - UND der Spieler mindestens Level 10 erreicht hat
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Spieler besitzt ein Power-up
 *     UND mindestens 80 Spezialangriffspunkte.
 *
 *   - Der Spieler besitzt einen Bonus-Schild
 *     UND wird von einem Spielpartner unterstützt.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze spielGestartet auf true.
 *
 * - Gib folgende Meldungen aus:
 *
 *    "FINAL BOSS FREIGESCHALTET!"
 *    "Godzilla.exe wurde gestartet."
 *    "Mechagodzilla lädt seine Bossmusik."
 *    "Bitte installieren Sie währenddessen keine Updates."
 *
 * Andernfalls:
 *
 * - Setze spielGestartet auf false.
 *
 * - Gib folgende Meldungen aus:
 *
 *    "BOSSKAMPF NICHT MÖGLICH!"
 *    "Bitte sammle weitere Erfahrungspunkte."
 *    "Godzilla macht solange eine Sushi-Pause."
 *
 * Gib anschließend den Wert von spielGestartet aus.
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Alle Voraussetzungen erfüllt,
 *    Power-up und 80 Spezialangriffspunkte vorhanden.
 *
 * b) Kein Power-up, aber Bonus-Schild und Spielpartner.
 *
 * c) Power-up vorhanden, aber nur 79 Spezialangriffspunkte
 *    und keine alternative Spielberechtigung.
 *
 * d) Perfekte Ausrüstung, aber nur 49 Lebenspunkte.
 *
 * e) Perfekte Ausrüstung, aber nur Level 9.
 *
 * f) Mechagodzilla wurde bereits besiegt.
 *
 * g) Mechagodzilla besitzt 0 Lebenspunkte.
 *
 * h) Die Spielsimulation ist nicht aktiv.
 *
 * i) Godzilla besitzt genau 50 Lebenspunkte,
 *    exakt Level 10 und die passende Ausrüstung.
 *
 * Setze die veränderten Variablen vor jedem Test zurück.
 *
 * ------------------------------------------------------------
 * 14. BONUS-BONUS – DARF DIE IT-ABTEILUNG FEIERABEND MACHEN?
 * ------------------------------------------------------------
 *
 * Es ist Freitag.
 *
 * Professor Tanaka möchte nach Hause.
 *
 * Der Praktikant behauptet, sämtliche Aufgaben erledigt
 * zu haben.
 *
 * Godzilla hat bereits seinen Schlafanzug angezogen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * bugs                = 42
 * testsBestanden      = false
 * dokumentationFertig = false
 * backupVorhanden     = true
 * istFreitag          = true
 * uhrzeit             = 16
 * ramenBestellt       = true
 * energyDrinksVorrat  = 5
 *
 * Die IT-Abteilung darf in unserer Bürogeschichte
 * Feierabend machen, wenn:
 *
 * - Keine offenen Tickets vorhanden sind
 * - UND keine Bugs vorhanden sind
 * - UND alle Softwaretests bestanden wurden
 * - UND die Dokumentation fertig ist
 * - UND ein Backup des Büroprojekts vorhanden ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Es ist Freitag UND mindestens 16 Uhr.
 *
 *   - Es ist NICHT Freitag UND mindestens 17 Uhr.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "FEIERABEND FREIGESCHALTET!"
 *    "Professor Tanaka ist zufrieden."
 *    "Godzilla und Sushi-3000 gehen Karaoke singen."
 *
 * Andernfalls:
 *
 *    "FEIERABEND NICHT MÖGLICH!"
 *    "Das nächste Support-Ticket wurde bereits erstellt."
 *    "Willkommen im Endlos-Support-DLC."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass:
 *
 * a) Freitag um 16 Uhr Feierabend möglich ist.
 *
 * b) Freitag um 15 Uhr noch kein Feierabend möglich ist.
 *
 * c) Montag um 17 Uhr Feierabend möglich ist.
 *
 * d) Montag um 16 Uhr kein Feierabend möglich ist.
 *
 * e) Ein einziger Bug den Feierabend verhindert.
 *
 * f) Eine fehlende Dokumentation den Feierabend verhindert.
 *
 * g) Ein einziges offenes Ticket den Feierabend verhindert.
 *
 * ZUSATZAUFGABE:
 *
 * Wenn kein Kaffee UND keine Energy-Drinks vorhanden sind,
 * soll unabhängig vom Ergebnis zusätzlich folgende
 * Meldung erscheinen:
 *
 *    "ENTWICKLER-AKKU LEER!"
 *    "Bitte schließen Sie die IT-Abteilung an ein Ladegerät an."
 *
 * Wenn Ramen bestellt wurde, soll ebenfalls unabhängig
 * vom Ergebnis folgende Meldung erscheinen:
 *
 *    "RAMEN UNTERWEGS!"
 *    "Die Motivation der Entwickler steigt um 9000 Prozent."
 *
 * Überlege, ob du hierfür weitere unabhängige
 * if-Anweisungen oder else if benötigst.
 *
 * Begründe deine Entscheidung.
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
 * - Godzilla bekommt keine Administratorrechte.
 * - Mechagodzilla darf keine Pull Requests genehmigen.
 * - Sushi-3000 darf keine Tastaturen frittieren.
 * - Ramen gehören nicht in das DVD-Laufwerk.
 * - Wasabi ist keine Wärmeleitpaste.
 * - Reis ist kein Ersatz für Arbeitsspeicher.
 * - Der Praktikant bekommt ausschließlich virtuelle Knöpfe.
 * - Freitag ist kein guter Tag für spontane Software-Updates.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 500 Sushi-Portionen
 * + 100 Schüsseln Ramen
 * + 50000 Yen
 * + 1 Godzilla mit Java-Zertifikat
 * + 1 Mechagodzilla mit USB-C-Anschluss
 * + 1 Sushi-Roboter ohne Softwarefehler
 * + 1 funktionierender Drucker (legendär)
 * + 1 lebenslanger Kaffeevorrat
 * + 0 NullPointerExceptions
 *
 * Dein neuer legendärer Titel:
 *
 *              "Nuclear Java Sensei"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "Godzilla vs. the Missing Semicolon"
 * Ein fehlendes Semikolon erfolgreich gefunden.
 *
 * "The Return of the Else"
 * Erste Verzweigung erfolgreich programmiert.
 *
 * "Shin Java"
 * Sämtliche Variablen korrekt deklariert.
 *
 * "Godzilla Minus Bug"
 * Einen eigenen Programmierfehler gefunden.
 *
 * "MechaBoolean"
 * Logische Operatoren erfolgreich kombiniert.
 *
 * "Attack on Syntax"
 * Sämtliche Syntaxfehler erfolgreich behoben.
 *
 * "One Punch Code"
 * Eine Aufgabe beim ersten Versuch gelöst.
 *
 * "Dragon Boolean Z"
 * Die logischen Operatoren gemeistert.
 *
 * "It's Over 9000!"
 * Einen selbst gewählten extremen Testwert ausprobiert.
 *
 * "Neon Genesis Exception"
 * Eine unerwartete Fehlermeldung erfolgreich untersucht.
 *
 * "Sushi Overflow"
 * Einen Fehler bei der Inventarverwaltung gefunden.
 *
 * "Ramen Runtime"
 * Das Programm erfolgreich ausgeführt.
 *
 * "Tokyo Drift: Postfix Edition"
 * Präfix und Postfix erfolgreich unterschieden.
 *
 * "Ghost in the JVM"
 * Einen besonders gut versteckten Fehler entdeckt.
 *
 * "The Last Semicolon Samurai"
 * Sämtliche Anweisungen korrekt abgeschlossen.
 *
 * "Kaiju of Logic"
 * Alle Grenzwerte erfolgreich getestet.
 *
 * "Java no Jutsu"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * "Friday Deployment Survivor"
 * Die Feierabend-Bedingung korrekt programmiert.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - Godzilla eine ergonomische Tastatur bauen.
 * - 1000 Sushi-Portionen manuell zählen.
 * - Mechagodzilla den Unterschied zwischen = und == erklären.
 * - Einen Drucker ohne Fehlermeldung zum Laufen bringen.
 * - Sämtliche Support-Tickets alphabetisch sortieren.
 * - Windows 98 auf einem Reiskocher installieren.
 * - Sushi-3000 objektorientierte Programmierung erklären.
 * - Godzilla den Unterschied zwischen Java und JavaScript erklären.
 * - Einen riesigen Roboter mit einem USB-Kabel aufladen.
 * - 800 TODO-Kommentare vollständig abarbeiten.
 *
 * ============================================================
 *
 * Professor Tanaka:
 *
 * "Ist die Software endlich fertig?"
 *
 * Praktikant:
 *
 * "Ich habe nur eine Kleinigkeit geändert."
 *
 * Sushi-3000:
 *
 * "ERROR 404: Motivation not found!"
 *
 * Mechagodzilla:
 *
 * "Auf meinem Rechner funktioniert es!"
 *
 * Godzilla:
 *
 * "ROOOOOAAAAAR!"
 *
 * Professor Tanaka:
 *
 * "Wer hat das Semikolon vergessen?"
 *
 * Compiler:
 *
 * "BUILD SUCCESSFUL!"
 *
 * Godzilla:
 *
 * "Können wir jetzt endlich Ramen essen?"
 *
 * ============================================================
 *
 *                 おめでとうございます！
 *
 *                     Glückwunsch!
 *
 *             MÖGE DIE JVM MIT EUCH SEIN!
 *
 * ============================================================
 */
}
