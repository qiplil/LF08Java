package tag03.uebungen.bedingungen;

public class Zelda {
    /*
 * ============================================================
 * AUFGABE: THE LEGEND OF ZELDA – BREATH OF THE CODE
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
 * Das Königreich Hyrule befindet sich erneut in Gefahr!
 *
 * Ganondorf hat diesmal nicht die Prinzessin entführt,
 * sondern das Git-Repository des Königreichs übernommen.
 *
 * Sämtliche Schreine werfen Fehlermeldungen.
 * Das Master-Schwert benötigt ein Firmware-Update.
 * Die Krogs haben das WLAN-Passwort geändert.
 *
 * Link steht wie immer schweigend in der Gegend herum.
 *
 * Zelda hat inzwischen herausgefunden, dass man Probleme
 * auch lösen kann, ohne sämtliche Töpfe zu zerstören.
 *
 * Deshalb wurdest du als königlicher Java-Entwickler
 * eingestellt.
 *
 * Deine Aufgabe ist es, ein neues Abenteuersystem
 * für Link zu programmieren.
 *
 * Alle Regeln sind vereinfachte Regeln unserer Spielsimulation.
 *
 * ------------------------------------------------------------
 * 1. DEIN HELDENPROFIL
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens ZeldaAbenteuer
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * heldenName         = "Link"
 * herzen             = 8
 * maximaleHerzen     = 10
 * ausdauer           = 80
 * rubine             = 500
 * pfeile             = 15
 * heilTraenke        = 3
 * krogSamen          = 42
 * besiegteGegner     = 12
 * abgeschlosseneSchreine = 20
 * hunger             = 60
 *
 * hatMasterSchwert   = false
 * hatSchild          = true
 * hatSchluessel      = true
 * istVergiftet       = false
 * istNass            = false
 * gewitterAktiv      = false
 * traegtMetall       = true
 * ganondorfInSicht   = false
 *
 * Gib den Namen des Helden, seine Herzen,
 * seine Ausdauer und seine Rubine aus.
 *
 * ------------------------------------------------------------
 * 2. DER SHIEKAH-STEIN – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Der Shiekah-Stein soll Link automatisch auf
 * wichtige Situationen aufmerksam machen.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn Link weniger als 3 Herzen besitzt:
 *
 *    "WARNUNG: Link benötigt dringend Heilung!"
 *    "Das nächste Huhn könnte dein Endboss sein."
 *
 * b) Wenn Link mindestens 100 Krog-Samen besitzt:
 *
 *    "Inventar-Erweiterung verfügbar!"
 *    "Du hast eindeutig zu viel Freizeit."
 *
 * c) Wenn Ganondorf in Sicht ist:
 *
 *    "BOSS ENCOUNTER!"
 *    "Bitte überspringe nicht wieder die Zwischensequenz."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Shiekah-Systemdiagnose abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * herzen           = 2
 * krogSamen        = 150
 * ganondorfInSicht = true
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
 * ------------------------------------------------------------
 * 3. DER LETZTE PFEIL – IF-ELSE
 * ------------------------------------------------------------
 *
 * Ein Bokblin steht vor Link.
 *
 * Link zieht seinen Bogen.
 *
 * Der Bokblin zieht einen Stock.
 *
 * Beide halten sich für hervorragend ausgerüstet.
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens ein Pfeil vorhanden ist:
 *
 * - Verringere die Anzahl der Pfeile um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldungen aus:
 *
 *   "Pfeil abgeschossen!"
 *   "Der Bokblin bereut seine Berufswahl."
 *
 * Andernfalls:
 *
 *   "ERROR 404: Pfeil not found!"
 *   "Link wirft dem Gegner einen enttäuschten Blick zu."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für pfeile:
 *
 * 15, 5, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte pfeile-- innerhalb des if-Blocks stehen?
 *
 * - Was passiert, wenn genau ein Pfeil vorhanden ist?
 *
 * - Wird der else-Block ausgeführt, nachdem der letzte
 *   Pfeil abgeschossen wurde?
 *
 * - Warum werden nicht automatisch alle Pfeile verschossen?
 *
 * - Was passiert, wenn du pfeile-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. LINKS GESUNDHEITSZUSTAND – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Zelda möchte wissen, in welchem Zustand sich
 * der legendäre Held befindet.
 *
 * Leider antwortet Link auf sämtliche Fragen mit:
 *
 * "HYAAAH!"
 *
 * Deshalb benötigen wir eine automatische Auswertung.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Herzen kleiner als 0 oder größer als maximaleHerzen:
 *
 *    "Ungültige Anzahl an Herzen!"
 *    "Hat Link wieder einen Glitch benutzt?"
 *
 * Herzen genau 0:
 *
 *    "GAME OVER!"
 *    "Link.exe wurde unerwartet beendet."
 *
 * Herzen kleiner als 3:
 *
 *    "Kritischer Zustand!"
 *    "Bitte keine Hühner provozieren."
 *
 * Herzen kleiner als 5:
 *
 *    "Link benötigt dringend eine Mahlzeit."
 *
 * Herzen kleiner als 8:
 *
 *    "Leicht angeschlagen."
 *    "Ein Topf weniger wäre vielleicht sinnvoll gewesen."
 *
 * Andernfalls:
 *
 *    "Link ist bereit, Hyrule zu retten!"
 *    "Oder weitere 200 Nebenquests anzunehmen."
 *
 * EXPERIMENT:
 *
 * Teste folgende Werte für herzen:
 *
 * -5, 0, 1, 2, 3, 4, 5, 7, 8, 10, 11
 *
 * Sage vor jedem Programmstart die erwartete Ausgabe voraus.
 *
 * ZUSATZFRAGE:
 *
 * Was passiert, wenn du die Prüfung auf weniger als
 * 8 Herzen vor die Prüfung auf weniger als 3 Herzen setzt?
 *
 * Teste es mit 2 Herzen.
 *
 * - Welche Meldung erscheint jetzt?
 * - Warum wird der kritischere Zustand nicht erkannt?
 * - Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * ------------------------------------------------------------
 * 5. DAS MASTERSCHWERT – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Link steht vor dem legendären Master-Schwert.
 *
 * Der Deku-Baum hat inzwischen ein digitales
 * Berechtigungssystem eingeführt.
 *
 * Das Schwert darf in unserer Simulation gezogen werden,
 * wenn folgende Voraussetzungen erfüllt sind:
 *
 * - Link besitzt mindestens 13 maximale Herzen.
 * - UND Link besitzt aktuell mindestens 13 Herzen.
 * - UND Link ist NICHT vergiftet.
 * - UND Link besitzt das Master-Schwert noch nicht.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze hatMasterSchwert auf true.
 *
 * - Gib folgende Meldungen aus:
 *
 *   "Das Master-Schwert wurde erhalten!"
 *   "Legendary Item unlocked!"
 *   "Garantie: 100 Jahre oder bis zum nächsten Bosskampf."
 *
 * Andernfalls:
 *
 *   "ACCESS DENIED!"
 *   "Der Deku-Baum empfiehlt weitere Nebenquests."
 *
 * Gib anschließend den Wert von hatMasterSchwert aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) 13 maximale Herzen, 13 aktuelle Herzen,
 *    nicht vergiftet, kein Master-Schwert.
 *
 * b) 12 maximale Herzen, 12 aktuelle Herzen,
 *    nicht vergiftet, kein Master-Schwert.
 *
 * c) 15 maximale Herzen, 10 aktuelle Herzen,
 *    nicht vergiftet, kein Master-Schwert.
 *
 * d) 15 maximale Herzen, 15 aktuelle Herzen,
 *    vergiftet, kein Master-Schwert.
 *
 * e) Alle Voraussetzungen erfüllt, aber Link besitzt
 *    das Master-Schwert bereits.
 *
 * Setze die benötigten Startwerte vor jedem Test neu.
 *
 * - Welche Voraussetzungen müssen gleichzeitig erfüllt sein?
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 *
 * ------------------------------------------------------------
 * 6. GEFAHR IN HYRULE – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Der Shiekah-Stein besitzt eine automatische
 * Gefahrenwarnung.
 *
 * Leider wurde die erste Version von einem Krog entwickelt,
 * dessen einzige Qualifikation "Yahaha!" war.
 *
 * Eine Warnung soll ausgegeben werden, wenn:
 *
 * - Link weniger als 3 Herzen besitzt
 * - ODER Link weniger als 20 Ausdauer besitzt
 * - ODER Ganondorf in Sicht ist
 * - ODER Link vergiftet ist.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "WARNUNG: Gefahr erkannt!"
 *    "Empfohlene Strategie: Professionelle Panik."
 *
 * Andernfalls:
 *
 *    "Keine unmittelbare Gefahr erkannt."
 *    "Zeit, sämtliche Töpfe im nächsten Dorf zu zerstören."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * herzen | ausdauer | ganondorfInSicht | istVergiftet
 * ------------------------------------------------------------
 *   10   |   100    |      false      |    false
 *    2   |   100    |      false      |    false
 *   10   |    10    |      false      |    false
 *   10   |   100    |      true       |    false
 *   10   |   100    |      false      |    true
 *    1   |     5    |      true       |    true
 *    3   |    20    |      false      |    false
 *
 * Sage jeweils voraus, ob eine Warnung erscheint.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum wird Ganondorf plötzlich nicht mehr
 *   als ausreichende Gefahr erkannt?
 * - Warum wäre dieses Warnsystem ziemlich nutzlos?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. LINK UND DAS WETTER – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Link möchte einen Berg erklimmen.
 *
 * Natürlich beginnt es genau in diesem Moment zu regnen.
 *
 * Die Physik-Engine von Hyrule hat beschlossen,
 * dass nasse Berge grundsätzlich aus Seife bestehen.
 *
 * Wenn Link NICHT nass ist:
 *
 *    "Klettern möglich!"
 *    "Link beginnt seinen 45-minütigen Umweg."
 *
 * Andernfalls:
 *
 *    "Klettern nicht möglich!"
 *    "Link rutscht zum 37. Mal vom selben Felsen."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend den Wert von istNass aus.
 *
 * EXPERIMENT:
 *
 * Teste istNass mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Link soll nur klettern können, wenn er:
 *
 * - NICHT nass ist
 * - UND mindestens 30 Ausdauer besitzt.
 *
 * Erweitere deine Bedingung entsprechend.
 *
 * Teste folgende Kombinationen:
 *
 * istNass = false; ausdauer = 80;
 * istNass = true;  ausdauer = 80;
 * istNass = false; ausdauer = 10;
 * istNass = true;  ausdauer = 10;
 *
 * ------------------------------------------------------------
 * 8. DAS HYRULE-LEXIKON – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Zelda möchte ein digitales Lexikon sämtlicher
 * Bewohner und Gegner von Hyrule entwickeln.
 *
 * Die bisherige Software erkennt Ganondorf als
 * besonders schlecht gelaunten Gemüsehändler.
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * charakter = "Ganondorf"
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Link":
 *
 *    "Legendärer Held von Hyrule."
 *    "Kommuniziert hauptsächlich durch Kampfgeräusche."
 *
 * Bei "Zelda":
 *
 *    "Prinzessin von Hyrule."
 *    "Die einzige Person, die tatsächlich einen Plan hat."
 *
 * Bei "Ganondorf":
 *
 *    "König der Gerudo und professioneller Endboss."
 *    "Seit Jahrzehnten dasselbe Geschäftsmodell."
 *
 * Bei "Bokblin":
 *
 *    "Standardgegner mit fragwürdiger Intelligenz."
 *    "Besitzt ungefähr 4 MB Arbeitsspeicher."
 *
 * Bei "Leune":
 *
 *    "Extrem gefährlicher Gegner."
 *    "Empfohlene Strategie: Alt + F4."
 *
 * Bei "Krog":
 *
 *    "Yahaha! Du hast mich gefunden!"
 *    "Noch 899 weitere. Viel Spaß."
 *
 * Bei "Navi":
 *
 *    "HEY! LISTEN!"
 *    "Benachrichtigungen können nicht deaktiviert werden."
 *
 * Bei "Huhn":
 *
 *    "GEHEIMER ENDBOSS!"
 *    "Bitte nicht provozieren. Wirklich nicht."
 *
 * Bei "Tingle":
 *
 *    "35 Jahre alt und professioneller Kartenverkäufer."
 *    "Hat sein eigenes Geschäftsmodell nie hinterfragt."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Charakter not found!"
 *    "Das Hyrule-Lexikon benötigt ein Update."
 *
 * EXPERIMENT:
 *
 * Teste alle Charaktere sowie folgende Werte:
 *
 * "link"
 * "LINK"
 * "Link "
 * "Pikachu"
 * "Windows"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Link " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER TAG IN HYRULE
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Link wollte eigentlich Zelda retten.
 *
 * Stattdessen hat er:
 *
 * - 47 Pilze gesammelt.
 * - 12 Berge erklommen.
 * - 300 Töpfe zerstört.
 * - Einen Stein 20 Minuten durch die Gegend getragen.
 * - Versucht, eine Brücke aus Käse zu bauen.
 *
 * Jetzt hat er mehrere Probleme gleichzeitig.
 *
 * Setze folgende Werte:
 *
 * herzen           = 2
 * pfeile           = 0
 * hunger           = 95
 * gewitterAktiv    = true
 * traegtMetall     = true
 * ganondorfInSicht = true
 *
 * Programmiere fünf unabhängige if-Anweisungen.
 *
 * Wenn Link weniger als 3 Herzen besitzt:
 *
 *    "Link benötigt dringend Heilung!"
 *
 * Wenn keine Pfeile vorhanden sind:
 *
 *    "Fernkampf-DLC nicht installiert."
 *
 * Wenn der Hunger größer als 80 ist:
 *
 *    "Link könnte inzwischen sogar einen Krog essen."
 *
 * Wenn ein Gewitter aktiv ist UND Link Metall trägt:
 *
 *    "WARNUNG: Link hat sich als Blitzableiter beworben."
 *
 * Wenn Ganondorf in Sicht ist:
 *
 *    "Ganondorf wartet seit 100 Jahren auf seinen Bosskampf."
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum erscheinen bei der ersten Variante fünf Meldungen?
 *
 * - Warum erscheint bei der zweiten Variante nur eine?
 *
 * - Welche Variante eignet sich besser, wenn alle
 *   Probleme gleichzeitig angezeigt werden sollen?
 *
 * - Was passiert, wenn du die Reihenfolge veränderst?
 *
 * Teste anschließend eigene Kombinationen.
 *
 * ------------------------------------------------------------
 * 10. DER HEILTRANK – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Link besitzt noch drei Heiltränke.
 *
 * Zelda hat ihm ausdrücklich gesagt, dass er diese
 * nur im Notfall verwenden soll.
 *
 * Link verwendet sie beim Versuch, einen Apfel
 * von einem Baum zu holen.
 *
 * Setze heilTraenke auf 3.
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(heilTraenke--);
 * System.out.println(--heilTraenke);
 * System.out.println(heilTraenke);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * EXPERIMENT:
 *
 * Setze heilTraenke erneut auf 1 und untersuche:
 *
 * if (heilTraenke-- > 0) {
 *     System.out.println("Heiltrank verwendet!");
 * } else {
 *     System.out.println("Keine Heiltränke vorhanden!");
 * }
 *
 * Gib anschließend heilTraenke aus.
 *
 * Setze heilTraenke erneut auf 1 und ersetze heilTraenke--
 * durch --heilTraenke.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist die endgültige Anzahl der Heiltränke unterschiedlich?
 *
 * Teste anschließend beide Varianten mit:
 *
 * heilTraenke = 0
 * heilTraenke = 1
 * heilTraenke = 2
 *
 * ZUSATZFRAGE:
 *
 * Warum kann Link plötzlich negative Heiltränke besitzen?
 *
 * Programmiere eine bessere Variante, bei der ein
 * Heiltrank nur dann abgezogen wird, wenn einer vorhanden ist.
 *
 * Zelda möchte keine Gegenstände aus dem negativen
 * Zahlenuniversum mehr in Links Inventar sehen.
 *
 * ZUSATZEXPERIMENT:
 *
 * Setze abgeschlosseneSchreine auf 3 und untersuche:
 *
 * if (++abgeschlosseneSchreine >= 4) {
 *     System.out.println("Herzcontainer verfügbar!");
 * }
 *
 * Setze abgeschlosseneSchreine erneut auf 3 und ersetze
 * den Präfix-Operator durch den Postfix-Operator.
 *
 * - Welche Meldung erscheint jeweils?
 * - Warum ist der Endwert trotzdem identisch?
 *
 * ------------------------------------------------------------
 * 11. BONUS – TERRIS MOBILER KRÄMERLADEN
 * ------------------------------------------------------------
 *
 * Willkommen bei Terri!
 *
 * Terri hat inzwischen einen Online-Shop eröffnet.
 *
 * Lieferzeit: 3 bis 5 Blutmonde.
 *
 * Das Sortiment:
 *
 * Pfeil:          20 Rubine
 * Heiltrank:     100 Rubine
 * Schild:        250 Rubine
 * Rüstung:       500 Rubine
 * Goldener Topf: 999 Rubine
 *
 * Der goldene Topf hat keine besondere Funktion.
 * Link möchte ihn trotzdem unbedingt zerstören.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt = "Pfeil"
 * preis   = 0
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
 *   "Nein, Zelda steht nicht zum Verkauf."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND Link genügend Rubine besitzt:
 *
 * - Ziehe den Preis von rubine ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn ein Pfeil gekauft wurde, erhöhe pfeile um 1.
 *
 * - Wenn ein Heiltrank gekauft wurde,
 *   erhöhe heilTraenke um 1.
 *
 * - Wenn ein Schild gekauft wurde,
 *   setze hatSchild auf true.
 *
 * Andernfalls:
 *
 *   "Kauf nicht möglich!"
 *   "Terri akzeptiert keine Krog-Samen als Zahlungsmittel."
 *
 * Gib anschließend die verbleibenden Rubine,
 * die Pfeile, die Heiltränke und hatSchild aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Pfeil kaufen mit 500 Rubinen.
 *
 * b) Heiltrank kaufen mit genau 100 Rubinen.
 *
 * c) Goldenen Topf kaufen mit 50 Rubinen.
 *
 * d) Schild kaufen mit genau 250 Rubinen.
 *
 * e) Unbekanntes Produkt kaufen mit 99999 Rubinen.
 *
 * f) Pfeil kaufen mit 0 Rubinen.
 *
 * g) Rüstung kaufen mit 499 Rubinen.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * Terri möchte keine Finanzkrise in Hyrule auslösen.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DER GEHEIME SCHREIN DER BOOLEAN-GÖTTER
 * ------------------------------------------------------------
 *
 * Link entdeckt einen bisher unbekannten Schrein.
 *
 * Sein Name:
 *
 * "Der Schrein der verschachtelten Bedingungen"
 *
 * Die Inschrift lautet:
 *
 * "Nur wer die Macht von UND, ODER und NICHT beherrscht,
 *  darf diesen heiligen Ort betreten."
 *
 * Darunter steht in kleiner Schrift:
 *
 * "JavaScript-Entwickler bitte den Hintereingang benutzen."
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * hatShiekahStein    = true
 * hatGeheimCode      = false
 * raetselGeloest     = true
 * schreinAktiv       = true
 *
 * Der Schrein darf betreten werden, wenn:
 *
 * - Der Schrein aktiv ist
 * - UND Link den Shiekah-Stein besitzt
 * - UND Link mindestens 5 Herzen besitzt
 * - UND Link NICHT vergiftet ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Link besitzt einen Schlüssel
 *     UND hat das Rätsel gelöst.
 *
 *   - Link besitzt den Geheimcode.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren
 * und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "SCHREIN GEÖFFNET!"
 *    "Die Göttin Hylia akzeptiert deinen Quellcode."
 *    "Achievement unlocked: Boolean Hero!"
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Die Göttin Hylia hat deinen Pull Request abgelehnt."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Link darf den Schrein betreten.
 *
 * b) Link darf trotz Schlüssel nicht eintreten,
 *    weil das Rätsel nicht gelöst wurde.
 *
 * c) Link darf ohne Schlüssel eintreten,
 *    weil er den Geheimcode besitzt.
 *
 * d) Link scheitert trotz Geheimcode,
 *    weil er vergiftet ist.
 *
 * e) Link scheitert trotz 100 Herzen.
 *
 * f) Link darf mit genau 5 Herzen eintreten.
 *
 * g) Link besitzt alle Gegenstände,
 *    aber der Schrein ist nicht aktiv.
 *
 * Entferne anschließend testweise die Klammern
 * um die Bedingung mit dem Geheimcode.
 *
 * Setze schreinAktiv auf false und
 * hatGeheimCode auf true.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Kann der Geheimcode plötzlich alle anderen
 *   Voraussetzungen umgehen?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – GANONDORF UND DER LEGACY-CODE
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Helden!
 *
 * Nach 200 Stunden Spielzeit, 500 Nebenquests,
 * 900 Krog-Samen und 8000 zerstörten Töpfen
 * erinnert sich Link endlich an Zelda.
 *
 * Ganondorf wartet im Schloss.
 *
 * Er hat inzwischen eine Firma gegründet:
 *
 * "Ganondorf Enterprise Solutions GmbH"
 *
 * Sein Geschäftsmodell:
 *
 * - Hyrule übernehmen.
 * - Sämtliche Software auf COBOL umstellen.
 * - Meetings ohne Agenda veranstalten.
 * - Java-Lizenzen verkaufen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * hatLichtbogen       = true
 * hatVerbuendete      = true
 * ganondorfBesiegt    = false
 * bossLebensPunkte    = 100
 *
 * Link darf den finalen Bosskampf in unserer
 * Spielsimulation beginnen, wenn:
 *
 * - Ganondorf noch NICHT besiegt wurde
 * - UND Link mindestens 8 Herzen besitzt
 * - UND Link mindestens 50 Ausdauer besitzt
 * - UND Ganondorf mehr als 0 Lebenspunkte besitzt
 * - UND Link NICHT vergiftet ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Link besitzt das Master-Schwert
 *     UND einen Schild.
 *
 *   - Link besitzt den Lichtbogen
 *     UND mindestens 10 Pfeile
 *     UND Verbündete.
 *
 * Wenn der Bosskampf begonnen werden darf:
 *
 *    "FINAL BOSS FREIGESCHALTET!"
 *    "Epische Musik wird geladen..."
 *    "Ganondorf.exe startet."
 *
 * Andernfalls:
 *
 *    "BOSSKAMPF NICHT MÖGLICH!"
 *    "Bitte absolviere weitere 47 Nebenquests."
 *    "Zelda wartet. Wie immer."
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Alle Voraussetzungen erfüllt,
 *    Master-Schwert und Schild vorhanden.
 *
 * b) Kein Master-Schwert, aber Lichtbogen,
 *    genügend Pfeile und Verbündete vorhanden.
 *
 * c) Master-Schwert vorhanden, aber kein Schild
 *    und keine alternative Ausrüstung.
 *
 * d) Perfekte Ausrüstung, aber nur 7 Herzen.
 *
 * e) Perfekte Ausrüstung, aber nur 49 Ausdauer.
 *
 * f) Ganondorf wurde bereits besiegt.
 *
 * g) Ganondorf besitzt 0 Lebenspunkte.
 *
 * h) Link ist vergiftet, obwohl alle anderen
 *    Voraussetzungen erfüllt sind.
 *
 * i) Link besitzt genau 8 Herzen, genau 50 Ausdauer
 *    und erfüllt alle weiteren Voraussetzungen.
 *
 * BONUS-BONUS:
 *
 * Erweitere das Programm um folgende Variable:
 *
 * huehnerInSicht = 1
 *
 * Wenn mindestens ein Huhn in Sicht ist,
 * soll unabhängig von allen anderen Bedingungen
 * zusätzlich folgende Meldung erscheinen:
 *
 *    "OPTIONALER ENDBOSS ERKANNT!"
 *    "Ganondorf empfiehlt ebenfalls die Flucht."
 *
 * Überlege, ob du dafür eine weitere unabhängige
 * if-Anweisung oder ein else if benötigst.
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
 * - Fehlermeldungen dürfen gerne noch lustiger sein.
 * - Ganondorf bekommt keine Administratorrechte.
 * - Krogs dürfen keine Datenbanken verwalten.
 * - Navi darf keine Push-Benachrichtigungen verschicken.
 * - Link darf keine Töpfe im Serverraum zerstören.
 * - Hühner sind keine gewöhnlichen Gegner.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 20 Herzcontainer
 * + 10000 Rubine
 * + 900 Krog-Samen
 * + 1 Master-Schwert mit USB-C-Anschluss
 * + 1 Shiekah-Stein mit installiertem JDK
 * + 1 zufriedene Prinzessin
 * + 0 NullPointerExceptions
 *
 * Dein neuer legendärer Titel:
 *
 *              "Hero of Java"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "The Legend of Else"
 * Erste Verzweigung erfolgreich programmiert.
 *
 * "A Link to the Class"
 * Die Java-Klasse erfolgreich erstellt.
 *
 * "Ocarina of Runtime"
 * Das Programm erfolgreich ausgeführt.
 *
 * "Majora's Masked Exception"
 * Einen eigenen Programmierfehler gefunden.
 *
 * "The Wind Debugger"
 * Sämtliche Grenzwerte erfolgreich getestet.
 *
 * "Twilight Programmer"
 * Mehrere Bedingungen korrekt miteinander verknüpft.
 *
 * "Breath of the Boolean"
 * Logische Operatoren gemeistert.
 *
 * "Tears of the Compiler"
 * Ein Semikolon vergessen und 20 Minuten danach gesucht.
 *
 * "Skyward Syntax"
 * Sämtliche Syntaxfehler behoben.
 *
 * "Echoes of Else If"
 * Die Reihenfolge von Bedingungen verstanden.
 *
 * "Triforce of Logic"
 * UND, ODER und NICHT erfolgreich kombiniert.
 *
 * "The Master Branch"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * "Yahaha! You Found a Bug!"
 * Einen versteckten Programmierfehler entdeckt.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - 900 Krog-Samen ohne Schnellreise sammeln.
 * - Navi erklären, warum if keine Schleife ist.
 * - Ganondorfs Legacy-Code dokumentieren.
 * - Sämtliche Töpfe in Hyrule wieder zusammenkleben.
 * - Einen Leunen mit einem Holzlöffel beeindrucken.
 * - Zelda erklären, warum Java nicht JavaScript ist.
 * - Dem Deku-Baum den Unterschied zwischen = und == erklären.
 *
 * Navi:
 * "HEY! LISTEN!"
 *
 * Link:
 * "HYAAAH!"
 *
 * Zelda:
 * "Link, hast du Hyrule endlich gerettet?"
 *
 * Link:
 * "..."
 *
 * Ganondorf:
 * "Auf meinem Rechner funktioniert es!"
 *
 * Compiler:
 * "BUILD SUCCESSFUL!"
 *
 * Krog:
 * "Yahaha! Du hast das fehlende Semikolon gefunden!"
 *
 * ============================================================
 * MÖGE DIE TRIFORCE DER JVM MIT EUCH SEIN!
 * ============================================================
 */
}
