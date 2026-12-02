package tag03.uebungen.bedingungen;

public class Dinos {
    /*
 * ============================================================
 * AUFGABE: JURASSIC PARK – JURASSIC JAVA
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
 * Willkommen im Jurassic Park!
 *
 * Wissenschaftler haben es geschafft, Dinosaurier
 * wieder zum Leben zu erwecken.
 *
 * Leider haben sie es nicht geschafft, einen kompetenten
 * Softwareentwickler einzustellen.
 *
 * Das Sicherheitssystem läuft unter Windows 95.
 * Ein Velociraptor hat das WLAN-Passwort herausgefunden.
 * Der T-Rex wurde versehentlich als Haustier registriert.
 * Ein Brachiosaurus blockiert den Mitarbeiterparkplatz.
 *
 * Der bisherige Administrator wurde zuletzt dabei gesehen,
 * wie er sehr schnell in Richtung Ausgang lief.
 *
 * Seine letzte Nachricht:
 *
 * "Auf meinem Rechner hat es funktioniert!"
 *
 * Du bist der neue Java-Entwickler des Parks.
 *
 * Deine Aufgabe ist es, ein neues Verwaltungssystem
 * für unsere Dinosaurier-Spielsimulation zu programmieren.
 *
 * Was soll schon schiefgehen?
 *
 * Alle Grenzwerte und Regeln sind frei erfundene Spielregeln.
 *
 * ------------------------------------------------------------
 * 1. WILLKOMMEN IM JURASSIC PARK
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens JurassicJava
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * mitarbeiterName    = "Dr. NullPointer"
 * dinoName           = "T-Rex"
 * dinoAnzahl         = 42
 * lebensPunkte       = 100
 * hunger             = 60
 * aggression         = 40
 * futterPortionen    = 10
 * besucher           = 150
 * mitarbeiter        = 12
 * stromProzent       = 80
 * kaffee             = 5
 * parkDollar         = 1500
 *
 * zaunAktiv          = true
 * torGeschlossen     = true
 * generatorAktiv     = true
 * dinoEntkommen      = false
 * istFleischfresser  = true
 * hatZugangskarte    = true
 * wlanVerfuegbar     = false
 *
 * Gib den Mitarbeiternamen, den Namen des Dinosauriers,
 * die Anzahl der Dinosaurier und die Besucherzahl aus.
 *
 * ------------------------------------------------------------
 * 2. DER DINO-SCANNER – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Der Park benötigt ein automatisches Meldesystem.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn der Hunger größer als 70 ist:
 *
 *    "WARNUNG: Dinosaurier hat Hunger!"
 *    "Mitarbeiter sind kein Bestandteil des Speiseplans."
 *
 * b) Wenn die Aggression mindestens 80 beträgt:
 *
 *    "Dinosaurier befindet sich im Rage-Modus!"
 *    "Bitte keine Diskussion über JavaScript beginnen."
 *
 * c) Wenn kein WLAN verfügbar ist:
 *
 *    "Internet nicht verfügbar!"
 *    "Der IT-Abteilung fehlt ihre wichtigste Überlebensstrategie."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Jurassic-Systemdiagnose abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * hunger         = 95
 * aggression     = 90
 * wlanVerfuegbar = true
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
 * 3. FÜTTERUNGSZEIT – IF-ELSE
 * ------------------------------------------------------------
 *
 * Der T-Rex hat Hunger.
 *
 * Er hat bereits versucht, einen Mitarbeiter davon
 * zu überzeugen, dass dieser eigentlich ein Schnitzel ist.
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens eine Futterportion vorhanden ist:
 *
 * - Verringere futterPortionen um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldungen aus:
 *
 *   "Dinosaurier wurde gefüttert!"
 *   "T-Rex bewertet den Lieferservice mit 5 Sternen."
 *
 * Andernfalls:
 *
 *   "ERROR 404: Futter not found!"
 *   "Der T-Rex möchte mit dem Geschäftsführer sprechen."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für futterPortionen:
 *
 * 10, 5, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte futterPortionen-- innerhalb
 *   des if-Blocks stehen?
 *
 * - Was passiert bei genau einer Futterportion?
 *
 * - Wird der else-Block ausgeführt, nachdem die letzte
 *   Portion verbraucht wurde?
 *
 * - Warum werden nicht automatisch alle Portionen verfüttert?
 *
 * - Was passiert, wenn du futterPortionen-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. DER AGGRESSIONS-SCANNER – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Die Wissenschaftler haben eine Aggressionsskala entwickelt.
 *
 * 0   = Dinosaurier ist tiefenentspannt.
 * 100 = Dinosaurier hat seinen Kündigungsbrief geschrieben.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Aggression kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger Messwert!"
 *    "Hat der Praktikant wieder am Sensor geleckt?"
 *
 * Aggression genau 0:
 *
 *    "Dinosaurier befindet sich im Zen-Modus."
 *    "Vermutlich hat er gerade Yoga gemacht."
 *
 * Aggression kleiner als 25:
 *
 *    "Dinosaurier ist entspannt."
 *    "Er könnte als Bürohund durchgehen."
 *
 * Aggression kleiner als 50:
 *
 *    "Dinosaurier ist leicht genervt."
 *    "Vergleichbar mit einem Entwickler vor dem ersten Kaffee."
 *
 * Aggression kleiner als 80:
 *
 *    "Dinosaurier ist schlecht gelaunt."
 *    "Bitte keine weiteren Meetings ansetzen."
 *
 * Aggression kleiner als 100:
 *
 *    "Dinosaurier befindet sich im Rage-Modus!"
 *    "Das Management ist plötzlich im Homeoffice."
 *
 * Andernfalls:
 *
 *    "FINAL BOSS ERKANNT!"
 *    "Epische Bossmusik wird geladen..."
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
 * 80 Aggressionspunkte vor die Prüfung auf weniger
 * als 25 Aggressionspunkte setzt?
 *
 * Teste es mit aggression = 10.
 *
 * - Welche Meldung erscheint?
 * - Warum wird der passendere Zustand nicht erkannt?
 * - Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * ------------------------------------------------------------
 * 5. DAS DINO-GEHEGE – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Der Tierpfleger möchte in unserer Spielsimulation
 * das Dinosauriergehege betreten.
 *
 * Leider hat er seine Zugangskarte zuletzt als
 * Untersetzer für seinen Kaffee verwendet.
 *
 * Der Zugang wird erlaubt, wenn:
 *
 * - Der Mitarbeiter eine Zugangskarte besitzt.
 * - UND der Zaun aktiv ist.
 * - UND kein Dinosaurier entkommen ist.
 * - UND die Aggression kleiner als 30 ist.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze torGeschlossen auf false.
 *
 * - Gib folgende Meldungen aus:
 *
 *   "ZUGRIFF ERLAUBT!"
 *   "Willkommen im Dinosaurier-Streichelzoo."
 *   "Haftungsausschluss.exe wurde geladen."
 *
 * Andernfalls:
 *
 * - Setze torGeschlossen auf true.
 *
 * - Gib folgende Meldungen aus:
 *
 *   "ACCESS DENIED!"
 *   "Der Dinosaurier akzeptiert keine spontanen Besucher."
 *
 * Gib anschließend den Wert von torGeschlossen aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 *
 * b) Die Zugangskarte fehlt.
 *
 * c) Der Zaun ist nicht aktiv.
 *
 * d) Ein Dinosaurier ist entkommen.
 *
 * e) Die Aggression beträgt genau 30.
 *
 * f) Die Aggression beträgt genau 29.
 *
 * g) Keine Voraussetzung ist erfüllt.
 *
 * Setze vor jedem Experiment die benötigten Werte neu.
 *
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 * - Welche Bedingungen müssen gleichzeitig erfüllt sein?
 *
 * ------------------------------------------------------------
 * 6. JURASSIC-ALARM – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Der Park besitzt ein automatisches Alarmsystem.
 *
 * Die bisherige Version hat lediglich dann Alarm ausgelöst,
 * wenn jemand den Kaffeeautomaten ausgeschaltet hat.
 *
 * Wir benötigen dringend ein Update.
 *
 * Der Alarm soll ausgelöst werden, wenn:
 *
 * - Ein Dinosaurier entkommen ist
 * - ODER der Zaun nicht aktiv ist
 * - ODER der Generator nicht aktiv ist
 * - ODER stromProzent kleiner als 20 ist.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "JURASSIC ALARM!"
 *    "Bitte bewahren Sie professionelle Panik."
 *    "Das Management ist telefonisch nicht erreichbar."
 *
 * Andernfalls:
 *
 *    "Alle Systeme funktionieren."
 *    "Das ist für Jurassic Park äußerst verdächtig."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * dinoEntkommen | zaunAktiv | generatorAktiv | stromProzent
 * ------------------------------------------------------------
 *     false     |   true    |      true      |     100
 *     true      |   true    |      true      |     100
 *     false     |   false   |      true      |     100
 *     false     |   true    |      false     |     100
 *     false     |   true    |      true      |      19
 *     true      |   false   |      false     |       0
 *     false     |   true    |      true      |      20
 *
 * Sage jeweils voraus, ob der Alarm ausgelöst wird.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum löst ein entkommener Dinosaurier allein
 *   plötzlich keinen Alarm mehr aus?
 * - Warum wäre dieses Alarmsystem im Spiel ungeeignet?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. DER VEGETARISCHE DINOSAURIER – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Ein Dinosaurier steht vor dem vegetarischen Buffet.
 *
 * Der Küchenchef möchte wissen, ob er dort essen darf.
 *
 * Wenn der Dinosaurier KEIN Fleischfresser ist:
 *
 *    "Willkommen am vegetarischen Buffet!"
 *    "Heute gibt es 300 Kilogramm Salat."
 *
 * Andernfalls:
 *
 *    "Falsches Buffet!"
 *    "Der Küchenchef ist keine Proteinbeilage."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend den Wert von istFleischfresser aus.
 *
 * EXPERIMENT:
 *
 * Teste istFleischfresser mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Der Dinosaurier darf nur am vegetarischen Buffet essen,
 * wenn er:
 *
 * - KEIN Fleischfresser ist
 * - UND mindestens eine Futterportion vorhanden ist.
 *
 * Erweitere deine Bedingung entsprechend.
 *
 * Teste alle vier Kombinationen:
 *
 * istFleischfresser = false; futterPortionen = 5;
 * istFleischfresser = true;  futterPortionen = 5;
 * istFleischfresser = false; futterPortionen = 0;
 * istFleischfresser = true;  futterPortionen = 0;
 *
 * ------------------------------------------------------------
 * 8. DER DINODEX – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Der Jurassic Park benötigt ein digitales Dinosaurierlexikon.
 *
 * Die bisherige Software hat einen T-Rex als
 * übergewichtigen Goldhamster identifiziert.
 *
 * Verwende dinoName und eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "T-Rex":
 *
 *    "Tyrannosaurus Rex erkannt!"
 *    "Sehr große Zähne, sehr kleine Arme."
 *    "Kann leider keine Tastenkombinationen drücken."
 *
 * Bei "Velociraptor":
 *
 *    "Velociraptor erkannt!"
 *    "Hat vermutlich bereits dein Passwort erraten."
 *
 * Bei "Triceratops":
 *
 *    "Triceratops erkannt!"
 *    "Drei Hörner und null Interesse an deinem Meeting."
 *
 * Bei "Brachiosaurus":
 *
 *    "Brachiosaurus erkannt!"
 *    "Benötigt einen höhenverstellbaren Schreibtisch."
 *
 * Bei "Stegosaurus":
 *
 *    "Stegosaurus erkannt!"
 *    "Besitzt serienmäßig eine RGB-Rückenbeleuchtung."
 *
 * Bei "Ankylosaurus":
 *
 *    "Ankylosaurus erkannt!"
 *    "Verfügt über eine integrierte Hardware-Firewall."
 *
 * Bei "Spinosaurus":
 *
 *    "Spinosaurus erkannt!"
 *    "Das größte Problem der Personalabteilung."
 *
 * Bei "Compsognathus":
 *
 *    "Compsognathus erkannt!"
 *    "Klein, schnell und vermutlich voller Bugs."
 *
 * Bei "Diplodocus":
 *
 *    "Diplodocus erkannt!"
 *    "Benötigt drei Parkplätze und einen eigenen Bus."
 *
 * Bei "Godzilla":
 *
 *    "ERROR: Kein gewöhnlicher Dinosaurier!"
 *    "Bitte an die japanische Niederlassung weiterleiten."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Dinosaurier not found!"
 *    "Bitte aktualisieren Sie Ihre Kreidezeit-Datenbank."
 *
 * EXPERIMENT:
 *
 * Teste alle Dinosaurier sowie folgende Werte:
 *
 * "t-rex"
 * "T-REX"
 * "T-Rex "
 * "Pikachu"
 * "Huhn"
 * "Praktikant"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "T-Rex " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER MONTAG IM JURASSIC PARK
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Es ist Montagmorgen, 08:01 Uhr.
 *
 * Der T-Rex hat Hunger.
 * Ein Velociraptor sitzt im Serverraum.
 * Der Generator funktioniert nicht.
 * Die Besucher möchten ihr Geld zurück.
 * Der Kaffeeautomat ist leer.
 *
 * Der Geschäftsführer bezeichnet die Situation als:
 *
 * "Kleine organisatorische Herausforderung."
 *
 * Setze folgende Werte:
 *
 * hunger         = 95
 * dinoEntkommen  = true
 * generatorAktiv = false
 * besucher       = 500
 * kaffee         = 0
 * wlanVerfuegbar = false
 *
 * Programmiere sechs unabhängige if-Anweisungen.
 *
 * Wenn der Hunger größer als 80 ist:
 *
 *    "Der T-Rex hat die Speisekarte erweitert."
 *
 * Wenn ein Dinosaurier entkommen ist:
 *
 *    "Ein Dinosaurier arbeitet jetzt außerhalb des Geheges."
 *
 * Wenn der Generator nicht aktiv ist:
 *
 *    "Stromversorgung.exe reagiert nicht."
 *
 * Wenn mehr als 300 Besucher im Park sind:
 *
 *    "Zu viele Besucher!"
 *    "Der Parkplatz benötigt ein eigenes Betriebssystem."
 *
 * Wenn kein Kaffee vorhanden ist:
 *
 *    "Die IT-Abteilung ist kampfunfähig."
 *
 * Wenn kein WLAN verfügbar ist:
 *
 *    "Der Velociraptor hat den Router neu konfiguriert."
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum erscheinen bei der ersten Variante sechs Meldungen?
 *
 * - Warum erscheint bei der zweiten Variante nur eine?
 *
 * - Welche Variante eignet sich besser, wenn alle
 *   Probleme angezeigt werden sollen?
 *
 * - Was passiert, wenn du die Reihenfolge veränderst?
 *
 * - Was passiert, wenn keine Bedingung erfüllt ist?
 *
 * Teste anschließend eigene Kombinationen.
 *
 * ------------------------------------------------------------
 * 10. DINO-NACHWUCHS – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Die Wissenschaftler haben neue Dinosauriereier ausgebrütet.
 *
 * Leider ist sich die Buchhaltung nicht sicher,
 * wie viele Dinosaurier der Park inzwischen besitzt.
 *
 * Ein Dinosaurier wurde sogar zweimal abgerechnet.
 *
 * Setze dinoAnzahl auf 42.
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(dinoAnzahl++);
 * System.out.println(++dinoAnzahl);
 * System.out.println(dinoAnzahl);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * EXPERIMENT:
 *
 * Setze dinoAnzahl auf 49 und untersuche:
 *
 * if (dinoAnzahl++ >= 50) {
 *     System.out.println("Dino-Kapazität erreicht!");
 * } else {
 *     System.out.println("Weitere Dinosaurier möglich!");
 * }
 *
 * Gib anschließend dinoAnzahl aus.
 *
 * Setze dinoAnzahl erneut auf 49 und ersetze
 * dinoAnzahl++ durch ++dinoAnzahl.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist die endgültige Anzahl der Dinosaurier unterschiedlich?
 *
 * Teste anschließend beide Varianten mit:
 *
 * dinoAnzahl = 48
 * dinoAnzahl = 49
 * dinoAnzahl = 50
 *
 * ZUSATZEXPERIMENT:
 *
 * Setze futterPortionen auf 0 und untersuche:
 *
 * if (futterPortionen-- > 0) {
 *     System.out.println("Dinosaurier gefüttert!");
 * } else {
 *     System.out.println("Kein Futter vorhanden!");
 * }
 *
 * Gib anschließend futterPortionen aus.
 *
 * - Warum besitzt der Park plötzlich -1 Futterportionen?
 * - Warum wird der Wert verändert, obwohl die
 *   Bedingung false ergibt?
 *
 * Programmiere eine bessere Variante, bei der eine
 * Futterportion nur dann abgezogen wird,
 * wenn tatsächlich eine vorhanden ist.
 *
 * Der T-Rex akzeptiert leider keine imaginären Schnitzel.
 *
 * ------------------------------------------------------------
 * 11. BONUS – DER JURASSIC-SOUVENIRSHOP
 * ------------------------------------------------------------
 *
 * Willkommen im offiziellen Jurassic-Park-Souvenirshop!
 *
 * Das Sortiment:
 *
 * Dino-Plüschtier:      200 Park-Dollar
 * Dino-Ei:              500 Park-Dollar
 * Kaffee:                50 Park-Dollar
 * Fossil:               800 Park-Dollar
 * T-Rex-Armverlängerung: 999 Park-Dollar
 *
 * Die T-Rex-Armverlängerung ist unser Bestseller.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt        = "Dino-Ei"
 * preis          = 0
 * gekaufteEier   = 0
 * plueschDinos   = 0
 * fossile        = 0
 * armVerlaengerungen = 0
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
 *   "Ein echter T-Rex steht nicht zum Verkauf."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Park-Dollar vorhanden sind:
 *
 * - Ziehe den Preis von parkDollar ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn ein Dino-Ei gekauft wurde,
 *   erhöhe gekaufteEier um 1.
 *
 * - Wenn Kaffee gekauft wurde,
 *   erhöhe kaffee um 1.
 *
 * - Wenn ein Dino-Plüschtier gekauft wurde,
 *   erhöhe plueschDinos um 1.
 *
 * - Wenn ein Fossil gekauft wurde,
 *   erhöhe fossile um 1.
 *
 * - Wenn eine T-Rex-Armverlängerung gekauft wurde,
 *   erhöhe armVerlaengerungen um 1.
 *
 * Andernfalls:
 *
 *   "Kauf nicht möglich!"
 *   "Der Jurassic Park akzeptiert keine Kieselsteine."
 *
 * Gib anschließend den verbleibenden Kontostand
 * und alle gekauften Gegenstände aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Dino-Ei kaufen mit 1500 Park-Dollar.
 *
 * b) Kaffee kaufen mit genau 50 Park-Dollar.
 *
 * c) Fossil kaufen mit 799 Park-Dollar.
 *
 * d) Dino-Plüschtier kaufen mit 200 Park-Dollar.
 *
 * e) Unbekanntes Produkt kaufen mit 99999 Park-Dollar.
 *
 * f) Kaffee kaufen mit 0 Park-Dollar.
 *
 * g) T-Rex-Armverlängerung kaufen mit 1000 Park-Dollar.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * ------------------------------------------------------------
 * 12. BONUS – FLUCHT VON ISLA NUBLAR
 * ------------------------------------------------------------
 *
 * Der Jurassic Park befindet sich im Ausnahmezustand.
 *
 * Der T-Rex hat das Besucherzentrum übernommen.
 * Die Velociraptoren veranstalten ein Daily Scrum.
 * Ein Stegosaurus hat sich auf den Firmenwagen gesetzt.
 *
 * Die Mitarbeiter möchten mit einem Fahrzeug fliehen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * tankFuellung       = 60
 * freieSitzplaetze   = 15
 * motorFunktioniert  = true
 * strasseFrei        = false
 * alternativRoute   = true
 * hatFahrzeugSchluessel = true
 *
 * Eine Flucht ist in unserer Spielsimulation möglich, wenn:
 *
 * - Der Motor funktioniert
 * - UND mindestens 30 Prozent Tankfüllung vorhanden sind
 * - UND genügend Sitzplätze für alle Mitarbeiter existieren
 * - UND der Fahrzeugschlüssel vorhanden ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Die Straße ist frei.
 *   - Eine alternative Route existiert.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren
 * und passende Klammern.
 *
 * Wenn die Flucht möglich ist:
 *
 *    "MISSION COMPLETE!"
 *    "Alle Mitarbeiter haben den Park verlassen."
 *    "Die Dinosaurier übernehmen ab sofort die Geschäftsführung."
 *
 * Andernfalls:
 *
 *    "MISSION FAILED!"
 *    "Bitte bleiben Sie ruhig."
 *    "Der T-Rex möchte nur kurz mit Ihnen sprechen."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Alle Mitarbeiter können fliehen.
 *
 * b) Die Flucht scheitert wegen eines fehlenden Sitzplatzes.
 *
 * c) Die Flucht gelingt trotz blockierter Straße.
 *
 * d) Die Flucht scheitert trotz vollem Tank.
 *
 * e) Die Flucht scheitert wegen eines fehlenden Schlüssels.
 *
 * f) Die Flucht scheitert, weil beide Routen blockiert sind.
 *
 * g) Die Flucht gelingt mit genau 30 Prozent Tankfüllung.
 *
 * h) Es gibt genau so viele Sitzplätze wie Mitarbeiter.
 *
 * Entferne anschließend testweise die Klammern
 * um die ODER-Bedingung.
 *
 * Setze motorFunktioniert auf false und
 * alternativRoute auf true.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Kann das Fahrzeug plötzlich ohne Motor fahren?
 * - Hat der Praktikant einen Fluchtwagen mit
 *   Fred-Feuerstein-Antrieb programmiert?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – DER VELOCIRAPTOR-ADMINISTRATOR
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Dinosaurier-Entwickler!
 *
 * Die Velociraptoren haben inzwischen eine eigene
 * IT-Abteilung gegründet.
 *
 * Firmenname:
 *
 * "Raptor Software Solutions GmbH"
 *
 * Der T-Rex ist Geschäftsführer.
 * Ein Triceratops ist Scrum Master.
 * Der Brachiosaurus arbeitet im Cloud Computing.
 * Der Stegosaurus ist für Hardware zuständig.
 *
 * Ein Velociraptor besitzt Administratorrechte.
 *
 * Das erklärt, warum sämtliche Mitarbeiterpasswörter
 * plötzlich aus dem Wort "FLEISCH" bestehen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * bugs               = 42
 * testsBestanden     = false
 * istFreitag         = true
 * uhrzeit            = 16
 * raptorHatAdmin     = true
 * backupVorhanden    = false
 *
 * Ein Software-Update darf veröffentlicht werden, wenn:
 *
 * - Keine Bugs vorhanden sind
 * - UND alle Tests bestanden wurden
 * - UND der Velociraptor KEINE Administratorrechte besitzt
 * - UND ein Backup vorhanden ist
 * - UND es NICHT Freitag ab 16 Uhr ist.
 *
 * Wenn das Update veröffentlicht werden darf:
 *
 *    "Deployment erfolgreich!"
 *    "JurassicOS wurde aktualisiert."
 *    "Heute wurde niemand von einem Bug überrascht."
 *
 * Andernfalls:
 *
 *    "Deployment verweigert!"
 *    "Wir hatten bereits genug Jurassic-Park-Filme!"
 *    "Bitte verursachen Sie keine weitere Fortsetzung."
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Freitag, 15 Uhr, keine Bugs, Tests bestanden,
 *    Backup vorhanden, Raptor hat keine Adminrechte.
 *
 * b) Freitag, 16 Uhr, alle anderen Voraussetzungen erfüllt.
 *
 * c) Montag, 16 Uhr, alle anderen Voraussetzungen erfüllt.
 *
 * d) Montag, 10 Uhr, ein Bug, alle anderen
 *    Voraussetzungen erfüllt.
 *
 * e) Montag, 10 Uhr, keine Bugs, aber der Raptor
 *    besitzt Administratorrechte.
 *
 * f) Montag, 10 Uhr, alle Voraussetzungen erfüllt,
 *    außer dass kein Backup vorhanden ist.
 *
 * g) Montag, 10 Uhr, keine Bugs,
 *    aber die Tests wurden nicht bestanden.
 *
 * Überlege, wie du das logische NICHT auf eine
 * zusammengesetzte Bedingung anwenden kannst.
 *
 * BONUS-BONUS:
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * trexImServerraum = true
 *
 * Wenn sich der T-Rex im Serverraum befindet,
 * soll unabhängig von allen anderen Bedingungen
 * zusätzlich folgende Meldung erscheinen:
 *
 *    "HARDWARE-PROBLEM ERKANNT!"
 *    "Der T-Rex versucht, Strg + Alt + Entf zu drücken."
 *    "Geschätzte Dauer: 65 Millionen Jahre."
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
 * - Velociraptoren bekommen keine Administratorrechte.
 * - Der T-Rex darf keine Tastaturen essen.
 * - Dinosaurier dürfen nicht im Serverraum übernachten.
 * - Fossilien sind keine gültigen USB-Sticks.
 * - Ein Backup ist günstiger als ein neuer Jurassic Park.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 50 Dino-Eier
 * + 300 Kilogramm Dinosaurierfutter
 * + 10000 Park-Dollar
 * + 1 funktionierender Generator
 * + 1 Velociraptor mit Java-Zertifikat
 * + 2 Armverlängerungen für den T-Rex
 * + 0 NullPointerExceptions
 *
 * Dein neuer legendärer Titel:
 *
 *              "Jurassic Java Master"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "Jurassic IF"
 * Erste Verzweigung erfolgreich programmiert.
 *
 * "The Lost Else"
 * Den fehlenden else-Block wiedergefunden.
 *
 * "Jurassic Park III: Return of the Bugs"
 * Drei eigene Programmierfehler gefunden.
 *
 * "VelociRAPTOR Exception"
 * Einen Fehler schneller gefunden als ein Dinosaurier.
 *
 * "T-Rex Can't Reach the Keyboard"
 * Sämtliche Anweisungen selbst geschrieben.
 *
 * "TriceraTOP Developer"
 * Logische Operatoren erfolgreich kombiniert.
 *
 * "BrachioSTACK Overflow"
 * Zu viele Fragen auf einmal gestellt.
 *
 * "StegoSAURUS.exe"
 * Das Programm erfolgreich gestartet.
 *
 * "65 Million Years of Legacy Code"
 * Einen besonders alten Programmierfehler entdeckt.
 *
 * "Life Finds a Way"
 * Eine funktionierende Lösung selbstständig entwickelt.
 *
 * "Java Finds an Else"
 * Sämtliche Verzweigungen korrekt programmiert.
 *
 * "Clever Girl"
 * Alle Grenzwerte und Bonusaufgaben erfolgreich getestet.
 *
 * "Extinction Level Exception"
 * Ein fehlendes Semikolon hat den gesamten Park lahmgelegt.
 *
 * "Git Push to the Cretaceous"
 * Das Projekt erfolgreich gesichert.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - Dem T-Rex eine ergonomische Tastatur bauen.
 * - 500 Dinosauriereier manuell zählen.
 * - Einem Velociraptor den Unterschied zwischen = und == erklären.
 * - Einen Brachiosaurus durch den TÜV bringen.
 * - Sämtliche Fossilien alphabetisch sortieren.
 * - Die Jurassic-Park-Software in COBOL neu schreiben.
 * - Einem Stegosaurus objektorientierte Programmierung erklären.
 * - Windows 95 auf einem Dinosaurier installieren.
 *
 * ============================================================
 *
 * Dr. Ian Malcolm:
 *
 * "Ihre Wissenschaftler waren so sehr damit beschäftigt,
 *  ob sie es programmieren könnten, dass sie nicht darüber
 *  nachgedacht haben, ob sie es testen sollten."
 *
 * T-Rex:
 *
 * "ROOOOOAAAAAR!"
 *
 * Velociraptor:
 *
 * "Auf meinem Rechner funktioniert es!"
 *
 * Praktikant:
 *
 * "Ich habe nur eine Kleinigkeit geändert."
 *
 * Compiler:
 *
 * "BUILD SUCCESSFUL!"
 *
 * Geschäftsführer:
 *
 * "Willkommen im Jurassic Park!"
 *
 * ============================================================
 * MÖGE DIE JVM DAS MASSENAUSSTERBEN ÜBERLEBEN!
 * ============================================================
 */
}
