package tag03.uebungen.bedingungen;

public class Hacker {
    /*
 * ============================================================
 * AUFGABE: HACKER – THE MATRIX: RETURN OF THE BOOLEAN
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
 * Willkommen im geheimen Hacker-Kollektiv NULL SECTOR!
 *
 * Dein Hackername lautet NeoNullPointer.
 *
 * Dein Arbeitsplatz besteht aus:
 *
 * - Sechs Monitoren, von denen zwei funktionieren.
 * - Einer mechanischen Tastatur mit 9000 Dezibel.
 * - Einem Gaming-PC mit unnötig viel RGB-Beleuchtung.
 * - Einem Kühlschrank voller Energy-Drinks.
 * - Einer Gummiente für schwierige Debugging-Sitzungen.
 * - Einem Server namens Kartoffel.
 * - Einer Katze namens Root.
 *
 * Root besitzt mehr Administratorrechte als du.
 *
 * Dein größter Feind ist der mysteriöse Hacker
 * namens Agent Semikolon.
 *
 * Seine Spezialfähigkeit besteht darin, einzelne
 * Semikolons aus deinem Quellcode zu entfernen.
 *
 * Deine Aufgabe ist es, ein Kontrollsystem für dein
 * eigenes virtuelles Hacker-Trainingslabor zu programmieren.
 *
 * Alle Aufgaben finden ausschließlich in einer erfundenen
 * Simulation statt. Es werden keine echten Systeme,
 * Netzwerke oder fremden Benutzerkonten angegriffen.
 *
 * ------------------------------------------------------------
 * 1. ERSTELLE DEINEN HACKER
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens HackerAbenteuer
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * hackerName          = "NeoNullPointer"
 * betriebssystem      = "Linux"
 * hackerLevel         = 15
 * erfahrungsPunkte    = 950
 * energie             = 80
 * kaffee              = 5
 * energyDrinks        = 10
 * arbeitsspeicher     = 32
 * cpuAuslastung       = 45
 * akkuProzent         = 75
 * offeneTickets       = 42
 * bugs                = 7
 * fehlVersuche        = 0
 * credits             = 2500
 * internetGeschwindigkeit = 100.5
 *
 * istAdmin            = false
 * passwortKorrekt     = true
 * wlanVerfuegbar      = true
 * firewallAktiv       = true
 * serverOnline        = true
 * kontoGesperrt       = false
 * trainingsModus      = true
 * katzeAufTastatur    = false
 * hatKapuze           = true
 * hatSonnenbrille     = true
 *
 * Gib den Hackernamen, das Betriebssystem, das Hacker-Level,
 * die Energie und den Arbeitsspeicher aus.
 *
 * ZUSATZFRAGE:
 *
 * Welche Datentypen hast du verwendet und warum?
 *
 * Warum ist ein boolean für istAdmin sinnvoller
 * als ein String mit dem Inhalt "ja"?
 *
 * ------------------------------------------------------------
 * 2. DER SYSTEM-SCANNER – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Dein Hacker-PC benötigt ein Diagnosesystem.
 *
 * Das bisherige Diagnosesystem bestand darin,
 * gegen das Gehäuse zu klopfen.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn die CPU-Auslastung größer als 90 ist:
 *
 *    "WARNUNG: CPU-Auslastung kritisch!"
 *    "Dein Prozessor versucht, zur Sonne zu werden."
 *
 * b) Wenn der Akku weniger als 15 Prozent besitzt:
 *
 *    "AKKU FAST LEER!"
 *    "Bitte speichere deine schlechten Entscheidungen."
 *
 * c) Wenn die Katze auf der Tastatur sitzt:
 *
 *    "ROOT-ZUGRIFF ERKANNT!"
 *    "Die Katze übernimmt die Systemadministration."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Systemdiagnose abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * cpuAuslastung    = 95
 * akkuProzent      = 5
 * katzeAufTastatur = true
 *
 * Überlege vor dem Programmstart:
 *
 * - Welche Meldungen erscheinen?
 * - Können alle drei if-Blöcke ausgeführt werden?
 * - Welche Meldung erscheint immer?
 *
 * Verändere die Werte anschließend selbstständig so,
 * dass keine Warnung ausgegeben wird.
 *
 * Teste außerdem folgende Grenzwerte:
 *
 * cpuAuslastung = 89, 90, 91
 * akkuProzent   = 14, 15, 16
 *
 * ------------------------------------------------------------
 * 3. DER HACKER-KAFFEEAUTOMAT – IF-ELSE
 * ------------------------------------------------------------
 *
 * Es ist 03:17 Uhr.
 *
 * Du sitzt seit Stunden vor deinem Bildschirm.
 *
 * Dein bisheriger Programmierfortschritt:
 *
 * - Eine Variable erstellt.
 * - Drei Stunden nach einem Fehler gesucht.
 * - Vier neue Browser-Tabs geöffnet.
 * - Einen Kommentar geschrieben.
 *
 * Zeit für Kaffee!
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens ein Kaffee vorhanden ist:
 *
 * - Verringere kaffee um 1.
 * - Gib die verbleibende Anzahl aus.
 *
 *    "Kaffee erfolgreich konsumiert!"
 *    "Hacker.exe wurde erfolgreich gestartet."
 *
 * Andernfalls:
 *
 *    "ERROR 404: Kaffee not found!"
 *    "Gehirn befindet sich im abgesicherten Modus."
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
 * - Was passiert bei genau einem Kaffee?
 *
 * - Wird der else-Block ausgeführt, nachdem der letzte
 *   Kaffee verbraucht wurde?
 *
 * - Warum werden nicht automatisch alle Kaffees getrunken?
 *
 * - Was passiert, wenn du kaffee-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. DER HACKER-ENERGIE-SCANNER – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Dein Computer soll automatisch feststellen,
 * in welchem Zustand sich der Hacker befindet.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Energie kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger Energiewert!"
 *    "Hat jemand wieder Cheat-Codes eingegeben?"
 *
 * Energie genau 0:
 *
 *    "Hacker.exe reagiert nicht."
 *    "Bitte legen Sie den Entwickler ins Bett."
 *
 * Energie kleiner als 25:
 *
 *    "Kritischer Zustand!"
 *    "Der Hacker verwechselt Java mit JavaScript."
 *
 * Energie kleiner als 50:
 *
 *    "Energie niedrig."
 *    "Der Hacker googelt, wie man Google öffnet."
 *
 * Energie kleiner als 80:
 *
 *    "Normaler Betriebszustand."
 *    "Der Hacker besitzt 47 offene Browser-Tabs."
 *
 * Energie kleiner als 100:
 *
 *    "Hacker ist einsatzbereit!"
 *    "Die Tastatur beginnt vor Angst zu zittern."
 *
 * Andernfalls:
 *
 *    "LEGENDÄRER HACKER-MODUS!"
 *    "Du kannst jetzt Fehlermeldungen vollständig lesen."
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
 * 80 Energiepunkte vor die Prüfung auf weniger als
 * 25 Energiepunkte setzt?
 *
 * Teste es mit energie = 10.
 *
 * - Welche Meldung erscheint jetzt?
 * - Warum wird der kritischere Zustand nicht erkannt?
 * - Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * ------------------------------------------------------------
 * 5. ZUGANG ZUM TRAININGSSERVER – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Dein virtuelles Hacker-Labor besitzt einen eigenen
 * Trainingsserver namens Kartoffel-3000.
 *
 * Der Server wurde mit einem Aufkleber ausgestattet:
 *
 * "Enterprise High Performance Computing Potato"
 *
 * Der simulierte Administratorbereich darf betreten
 * werden, wenn:
 *
 * - Der Benutzer Administrator ist.
 * - UND das Passwort als korrekt markiert wurde.
 * - UND das Benutzerkonto NICHT gesperrt ist.
 * - UND der Trainingsmodus aktiv ist.
 * - UND der Server online ist.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "ACCESS GRANTED!"
 *    "Willkommen im virtuellen Administratorbereich."
 *    "Epische Hacker-Musik wird geladen..."
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Du besitzt momentan die Rechte eines Toasters."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 * b) Der Benutzer ist kein Administrator.
 * c) Das Passwort wurde als falsch markiert.
 * d) Das Benutzerkonto ist gesperrt.
 * e) Der Trainingsmodus ist nicht aktiv.
 * f) Der Server ist offline.
 * g) Keine Voraussetzung ist erfüllt.
 *
 * Setze vor jedem Experiment die benötigten Werte neu.
 *
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 * - Welche Bedingungen müssen gleichzeitig erfüllt sein?
 * - Welchen Operator benötigst du für kontoGesperrt?
 *
 * ------------------------------------------------------------
 * 6. DAS IT-ALARMSYSTEM – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Dein Trainingslabor benötigt ein Warnsystem.
 *
 * Das bisherige Warnsystem bestand aus einem
 * Praktikanten, der gelegentlich "OH NEIN!" gerufen hat.
 *
 * Eine Warnung soll angezeigt werden, wenn:
 *
 * - Die CPU-Auslastung größer als 95 ist
 * - ODER der Server offline ist
 * - ODER kein WLAN verfügbar ist
 * - ODER mehr als 100 Support-Tickets offen sind
 * - ODER die Katze auf der Tastatur sitzt.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "SYSTEM-ALARM!"
 *    "Bitte bewahren Sie professionelle Panik."
 *    "Die IT-Abteilung wurde benachrichtigt."
 *
 * Andernfalls:
 *
 *    "Alle Systeme funktionieren."
 *    "Das ist äußerst verdächtig."
 *
 * EXPERIMENT:
 *
 * Teste folgende Kombinationen:
 *
 * CPU | Server | WLAN  | Tickets | Katze
 * --------------------------------------
 *  40 | true   | true  |    10   | false
 *  96 | true   | true  |    10   | false
 *  40 | false  | true  |    10   | false
 *  40 | true   | false |    10   | false
 *  40 | true   | true  |   101   | false
 *  40 | true   | true  |    10   | true
 * 100 | false  | false |   999   | true
 *  95 | true   | true  |   100   | false
 *
 * Sage jeweils voraus, ob eine Warnung erscheint.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum löst die Katze allein keinen Alarm mehr aus?
 * - Warum wäre dieses Warnsystem ungeeignet,
 *   wenn jedes einzelne Problem gemeldet werden soll?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. ROOT, DIE ADMINISTRATOR-KATZE – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Deine Katze Root hat beschlossen, dass die Tastatur
 * ein beheiztes Katzenbett ist.
 *
 * Programmieren ist nur möglich, wenn die Katze
 * NICHT auf der Tastatur sitzt.
 *
 * Wenn die Katze nicht auf der Tastatur sitzt:
 *
 *    "Tastatur verfügbar!"
 *    "Der Hacker kann endlich programmieren."
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED BY CAT!"
 *    "Die Tastatur gehört jetzt Root."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend katzeAufTastatur aus.
 *
 * EXPERIMENT:
 *
 * Teste katzeAufTastatur mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * katzenFutterVorhanden = true
 *
 * Der Hacker darf programmieren, wenn:
 *
 * - Die Katze NICHT auf der Tastatur sitzt
 * - ODER Katzenfutter vorhanden ist.
 *
 * Wenn die Katze auf der Tastatur sitzt UND
 * Katzenfutter vorhanden ist, soll sie in unserer
 * Simulation zum Futternapf wechseln.
 *
 * Setze in diesem Fall katzeAufTastatur auf false.
 *
 * Teste alle vier möglichen Kombinationen.
 *
 * ------------------------------------------------------------
 * 8. DAS BETRIEBSSYSTEM-LEXIKON – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Dein Hacker-Computer soll automatisch erkennen,
 * welches Betriebssystem verwendet wird.
 *
 * Verwende die Variable betriebssystem.
 *
 * Programmiere eine if-else-if-else-Verzweigung
 * und vergleiche die Strings mit equals().
 *
 * Bei "Linux":
 *
 *    "Willkommen im Linux-Modus!"
 *    "Du hast freiwillig drei Stunden einen Treiber installiert."
 *
 * Bei "Windows":
 *
 *    "Willkommen im Windows-Modus!"
 *    "Ein Neustart ist erforderlich."
 *    "Ein weiterer Neustart ist ebenfalls erforderlich."
 *
 * Bei "macOS":
 *
 *    "Willkommen im macOS-Modus!"
 *    "Der passende Adapter kostet vermutlich 99 Euro."
 *
 * Bei "Android":
 *
 *    "Willkommen im Android-Modus!"
 *    "37 Apps möchten auf deinen Standort zugreifen."
 *
 * Bei "DOS":
 *
 *    "LEGACY-MODUS AKTIVIERT!"
 *    "Bitte legen Sie Diskette 47 ein."
 *
 * Bei "TempleOS":
 *
 *    "Legendäres Betriebssystem erkannt."
 *    "Die Dokumentation benötigt göttliche Unterstützung."
 *
 * Bei "Hannah Montana Linux":
 *
 *    "ULTIMATIVER HACKER-MODUS!"
 *    "Niemand ist auf dieses Betriebssystem vorbereitet."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Betriebssystem not found!"
 *    "Läuft dein Computer möglicherweise auf einer Kartoffel?"
 *
 * EXPERIMENT:
 *
 * Teste alle Betriebssysteme sowie folgende Werte:
 *
 * "linux"
 * "LINUX"
 * "Linux "
 * "Java"
 * "Minecraft"
 * "KartoffelOS"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Linux " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER MONTAG IN DER IT
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Es ist Montagmorgen, 08:01 Uhr.
 *
 * Der Server ist offline.
 * Die CPU glüht.
 * Der Kaffee ist leer.
 * Die Katze hat das Büro übernommen.
 *
 * Das Management fragt, warum die neue App
 * noch nicht fertig ist.
 *
 * Setze folgende Werte:
 *
 * energie          = 5
 * kaffee           = 0
 * energyDrinks     = 0
 * cpuAuslastung    = 99
 * akkuProzent      = 2
 * serverOnline     = false
 * wlanVerfuegbar   = false
 * katzeAufTastatur = true
 * offeneTickets    = 999
 *
 * Programmiere neun unabhängige if-Anweisungen.
 *
 * Wenn die Energie kleiner als 10 ist:
 *
 *    "Hacker befindet sich im Energiesparmodus."
 *
 * Wenn kein Kaffee vorhanden ist:
 *
 *    "Kaffeeversorgung.exe reagiert nicht."
 *
 * Wenn keine Energy-Drinks vorhanden sind:
 *
 *    "Notstromversorgung des Entwicklers ausgefallen."
 *
 * Wenn die CPU-Auslastung größer als 95 ist:
 *
 *    "Der Prozessor beantragt Urlaub."
 *
 * Wenn der Akku weniger als 5 Prozent besitzt:
 *
 *    "Bitte speichern, bevor die Zivilisation endet."
 *
 * Wenn der Server offline ist:
 *
 *    "Server Kartoffel wurde nicht gefunden."
 *
 * Wenn kein WLAN verfügbar ist:
 *
 *    "Stack Overflow nicht erreichbar!"
 *    "Eigenständiges Denken erforderlich."
 *
 * Wenn die Katze auf der Tastatur sitzt:
 *
 *    "Administrator Root führt Wartungsarbeiten durch."
 *
 * Wenn mehr als 100 Tickets offen sind:
 *
 *    "Das nächste Daily Scrum dauert ungefähr drei Wochen."
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum werden bei der ersten Variante alle neun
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
 * 10. HACKER-LEVEL-UP – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Du hast erfolgreich einen Programmierfehler gefunden.
 *
 * Leider war es dein eigener.
 *
 * Trotzdem erhältst du Erfahrungspunkte.
 *
 * Setze erfahrungsPunkte auf 950.
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(erfahrungsPunkte++);
 * System.out.println(++erfahrungsPunkte);
 * System.out.println(erfahrungsPunkte);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * EXPERIMENT:
 *
 * Setze erfahrungsPunkte auf 999 und untersuche:
 *
 * if (erfahrungsPunkte++ >= 1000) {
 *     System.out.println("LEVEL UP! Elite-Hacker freigeschaltet!");
 * } else {
 *     System.out.println("Du bist weiterhin Praktikant.");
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
 * Setze energyDrinks auf 0 und untersuche:
 *
 * if (energyDrinks-- > 0) {
 *     System.out.println("Energy-Drink konsumiert!");
 * } else {
 *     System.out.println("Keine Energy-Drinks vorhanden!");
 * }
 *
 * Gib anschließend energyDrinks aus.
 *
 * - Warum besitzt der Hacker plötzlich -1 Energy-Drinks?
 * - Warum wird der Wert verändert, obwohl die
 *   Bedingung false ergibt?
 *
 * Programmiere eine bessere Variante, bei der ein
 * Energy-Drink nur dann abgezogen wird, wenn einer
 * vorhanden ist.
 *
 * Negative Energy-Drinks machen leider nicht müde,
 * sondern lediglich die Buchhaltung kaputt.
 *
 * ------------------------------------------------------------
 * 11. BONUS – DER GEHEIME NERD-SHOP
 * ------------------------------------------------------------
 *
 * Im virtuellen Hacker-Labor befindet sich ein Shop
 * für besonders wichtige Hacker-Ausrüstung.
 *
 * Das Sortiment:
 *
 * Kaffee:                    5 Credits
 * Energy-Drink:              3 Credits
 * Mechanische Tastatur:    150 Credits
 * Gaming-Maus:              80 Credits
 * RAM-Upgrade (16 GB):     100 Credits
 * RGB-Beleuchtung:         200 Credits
 * Hacker-Kapuze:            50 Credits
 * Sonnenbrille:             30 Credits
 * Gummiente:                 1 Credit
 * Legendärer Server:      9999 Credits
 * Funktionierender Drucker: 999999 Credits
 *
 * Der funktionierende Drucker besitzt die
 * Seltenheitsstufe "Mythisch".
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt             = "RAM-Upgrade"
 * preis               = 0
 * hatGamingMaus       = false
 * hatMechanischeTastatur = false
 * hatRGB              = false
 * gummiEnten          = 0
 * hatLegendaerenServer = false
 * hatDrucker          = false
 *
 * Verwende eine if-else-if-else-Verzweigung, um anhand
 * des Produktnamens den passenden Preis zu ermitteln.
 *
 * Bei einem unbekannten Produkt:
 *
 * - Setze preis auf 0.
 *
 *    "Dieses Produkt existiert nicht!"
 *    "Nein, wir verkaufen keinen herunterladbaren Arbeitsspeicher."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Credits vorhanden sind:
 *
 * - Ziehe den Preis von credits ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn Kaffee gekauft wurde, erhöhe kaffee um 1.
 *
 * - Wenn ein Energy-Drink gekauft wurde,
 *   erhöhe energyDrinks um 1.
 *
 * - Wenn ein RAM-Upgrade gekauft wurde,
 *   erhöhe arbeitsspeicher um 16.
 *
 * - Wenn eine mechanische Tastatur gekauft wurde,
 *   setze hatMechanischeTastatur auf true.
 *
 * - Wenn eine Gaming-Maus gekauft wurde,
 *   setze hatGamingMaus auf true.
 *
 * - Wenn RGB-Beleuchtung gekauft wurde,
 *   setze hatRGB auf true.
 *
 * - Wenn eine Hacker-Kapuze gekauft wurde,
 *   setze hatKapuze auf true.
 *
 * - Wenn eine Sonnenbrille gekauft wurde,
 *   setze hatSonnenbrille auf true.
 *
 * - Wenn eine Gummiente gekauft wurde,
 *   erhöhe gummiEnten um 1.
 *
 * - Wenn ein legendärer Server gekauft wurde,
 *   setze hatLegendaerenServer auf true.
 *
 * - Wenn ein funktionierender Drucker gekauft wurde,
 *   setze hatDrucker auf true.
 *
 * Andernfalls:
 *
 *    "KAUF NICHT MÖGLICH!"
 *    "Dein Kontostand befindet sich im Dark Mode."
 *    "Der Shop akzeptiert keine GitHub-Sterne."
 *
 * Gib anschließend die verbleibenden Credits
 * und den aktuellen Inventarbestand aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) RAM-Upgrade kaufen mit 2500 Credits.
 * b) Kaffee kaufen mit genau 5 Credits.
 * c) Gaming-Maus kaufen mit 79 Credits.
 * d) Gummiente kaufen mit genau einem Credit.
 * e) Unbekanntes Produkt kaufen mit 99999 Credits.
 * f) Energy-Drink kaufen mit 0 Credits.
 * g) Legendären Server kaufen mit genau 9999 Credits.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DAS GEHEIME HACKER-TRAININGSLABOR
 * ------------------------------------------------------------
 *
 * Dein Hacker-Kollektiv hat ein virtuelles
 * Trainingslabor für Programmieraufgaben eingerichtet.
 *
 * Dort befinden sich:
 *
 * - 500 absichtlich fehlerhafte Java-Programme.
 * - Ein virtueller Server.
 * - Eine Sammlung von NullPointerExceptions.
 * - Eine Gummiente mit Doktortitel.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * laborAktiv          = true
 * hatTrainingsTicket  = true
 * hatEinladung        = false
 * tutorialBestanden   = true
 * mentorDabei         = false
 * trainingsPunkte     = 500
 *
 * Das virtuelle Trainingslabor darf betreten werden,
 * wenn:
 *
 * - Das Labor aktiv ist
 * - UND der Trainingsmodus aktiv ist
 * - UND das Benutzerkonto NICHT gesperrt ist
 * - UND der Hacker mindestens Level 10 erreicht hat
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Hacker besitzt ein Trainings-Ticket
 *     UND hat das Tutorial bestanden.
 *
 *   - Der Hacker besitzt eine Einladung
 *     UND ein Mentor ist dabei.
 *
 *   - Der Hacker besitzt mindestens 1000 Trainingspunkte.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren
 * und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "TRAININGSLABOR FREIGESCHALTET!"
 *    "Welcome to the Matrix!"
 *    "Achievement unlocked: Master of Boolean."
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Bitte absolviere zunächst das Java-Tutorial."
 *    "Die Gummiente ist enttäuscht."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Der Zugang gelingt über das Trainings-Ticket.
 *
 * b) Der Zugang gelingt über die Einladung und den Mentor.
 *
 * c) Der Zugang gelingt über die Trainingspunkte.
 *
 * d) Der Hacker besitzt ein Ticket, hat aber das Tutorial
 *    nicht bestanden und keine alternative Berechtigung.
 *
 * e) Der Hacker besitzt genau 1000 Trainingspunkte.
 *
 * f) Der Hacker besitzt nur 999 Trainingspunkte
 *    und keine alternative Berechtigung.
 *
 * g) Der Hacker besitzt genau Level 10.
 *
 * h) Der Hacker besitzt nur Level 9.
 *
 * i) Alle Berechtigungen sind vorhanden,
 *    aber das Benutzerkonto ist gesperrt.
 *
 * j) Das Labor ist nicht aktiv.
 *
 * ZUSATZEXPERIMENT:
 *
 * Entferne testweise die äußeren Klammern,
 * welche die drei alternativen Berechtigungen zusammenfassen.
 *
 * Setze laborAktiv auf false und
 * trainingsPunkte auf 1000.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Warum ist die Reihenfolge der logischen Auswertung wichtig?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – AGENT SEMIKOLON
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Hacker!
 *
 * Nach zahlreichen Debugging-Sitzungen erreichst du
 * den geheimen Endgegner deines Trainingsspiels.
 *
 *                  AGENT SEMIKOLON
 *
 * Seine Spezialfähigkeiten:
 *
 * - Entfernt Semikolons aus Java-Programmen.
 * - Vertauscht = und ==.
 * - Ersetzt && durch ||.
 * - Vergisst regelmäßig geschweifte Klammern.
 * - Nennt jede Variable einfach x.
 * - Schreibt 800 Zeilen Code ohne einen Kommentar.
 * - Behauptet, dass auf seinem Rechner alles funktioniert.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * bossLebensPunkte    = 200
 * bossBesiegt         = false
 * debugPunkte         = 80
 * hatDebugger         = true
 * hatGummiente        = true
 * javaGrundlagenSicher = true
 * dokumentationGelesen = false
 * bossKampfAktiv      = false
 *
 * Der virtuelle Bosskampf darf begonnen werden, wenn:
 *
 * - Der Trainingsmodus aktiv ist
 * - UND der Boss noch NICHT besiegt wurde
 * - UND der Boss mehr als 0 Lebenspunkte besitzt
 * - UND der Hacker mindestens Level 15 erreicht hat
 * - UND der Hacker mindestens 50 Energie besitzt
 * - UND die Java-Grundlagen sicher beherrscht werden
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Hacker besitzt einen Debugger
 *     UND mindestens 80 Debug-Punkte.
 *
 *   - Der Hacker besitzt eine Gummiente
 *     UND hat die Dokumentation gelesen.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze bossKampfAktiv auf true.
 *
 *    "FINAL BOSS FREIGESCHALTET!"
 *    "Agent Semikolon wurde geladen."
 *    "NeoNullPointer verwendet System.out.println!"
 *    "Die Gummiente nickt anerkennend."
 *
 * Andernfalls:
 *
 * - Setze bossKampfAktiv auf false.
 *
 *    "BOSSKAMPF NICHT MÖGLICH!"
 *    "Bitte absolviere weitere Debugging-Nebenquests."
 *
 * Gib anschließend bossKampfAktiv aus.
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 *
 * b) Kein Debugger, aber eine Gummiente und
 *    die Dokumentation wurde gelesen.
 *
 * c) Debugger vorhanden, aber nur 79 Debug-Punkte
 *    und keine alternative Ausrüstung.
 *
 * d) Der Hacker besitzt genau 50 Energie.
 *
 * e) Der Hacker besitzt nur 49 Energie.
 *
 * f) Der Hacker besitzt nur Level 14.
 *
 * g) Der Boss wurde bereits besiegt.
 *
 * h) Der Boss besitzt 0 Lebenspunkte.
 *
 * i) Die Java-Grundlagen werden nicht sicher beherrscht.
 *
 * j) Der Hacker besitzt keine passende Ausrüstung.
 *
 * Setze die veränderten Variablen vor jedem Test zurück.
 *
 * ------------------------------------------------------------
 * 14. BONUS-BONUS – DAS FREITAGS-DEPLOYMENT
 * ------------------------------------------------------------
 *
 * Es ist Freitag, 16:59 Uhr.
 *
 * Der Praktikant steht vor deinem Schreibtisch.
 *
 * Er sagt den gefährlichsten Satz der IT-Geschichte:
 *
 * "Ich habe nur eine Kleinigkeit geändert."
 *
 * Dein Projekt enthält:
 *
 * - 42 bekannte Bugs.
 * - 99 offene Tickets.
 * - Keine Dokumentation.
 * - Einen Kommentar mit dem Inhalt "TODO: Alles reparieren".
 *
 * Du sollst entscheiden, ob eine neue Version
 * des virtuellen Trainingsprogramms freigegeben werden darf.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * testsBestanden      = false
 * backupVorhanden     = true
 * dokumentationFertig = false
 * codeReviewBestanden = false
 * istFreitag          = true
 * uhrzeit             = 16
 * praktikantHatGeaendert = true
 * deploymentErlaubt   = false
 *
 * Setze außerdem:
 *
 * bugs          = 42
 * offeneTickets = 99
 *
 * Die Software darf nach unseren erfundenen
 * Projektregeln freigegeben werden, wenn:
 *
 * - Keine Bugs vorhanden sind
 * - UND keine offenen Tickets vorhanden sind
 * - UND alle Tests bestanden wurden
 * - UND ein Backup vorhanden ist
 * - UND die Dokumentation fertig ist
 * - UND das Code Review bestanden wurde
 * - UND es NICHT Freitag ab 16 Uhr ist.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze deploymentErlaubt auf true.
 *
 *    "DEPLOYMENT FREIGEGEBEN!"
 *    "BUILD SUCCESSFUL!"
 *    "Die IT-Abteilung kann beruhigt schlafen."
 *
 * Andernfalls:
 *
 * - Setze deploymentErlaubt auf false.
 *
 *    "DEPLOYMENT ABGEBROCHEN!"
 *    "Der Server bedankt sich für deine Entscheidung."
 *    "Bitte entferne die Hand des Praktikanten vom Enter-Knopf."
 *
 * Gib anschließend deploymentErlaubt aus.
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass:
 *
 * a) Die Software am Montag freigegeben werden darf.
 *
 * b) Ein einziger Bug die Freigabe verhindert.
 *
 * c) Ein fehlendes Backup die Freigabe verhindert.
 *
 * d) Die Freigabe trotz bestandener Tests scheitert,
 *    weil die Dokumentation fehlt.
 *
 * e) Freitag um 15 Uhr eine Freigabe möglich ist.
 *
 * f) Freitag um 16 Uhr keine Freigabe möglich ist.
 *
 * g) Freitag um 17 Uhr keine Freigabe möglich ist.
 *
 * h) Montag um 17 Uhr eine Freigabe möglich ist.
 *
 * ZUSATZAUFGABE:
 *
 * Wenn der Praktikant etwas geändert hat,
 * soll unabhängig vom Ergebnis zusätzlich folgende
 * Meldung erscheinen:
 *
 *    "UNBEKANNTE ÄNDERUNG ERKANNT!"
 *    "Bitte überprüfe den Quellcode."
 *
 * Wenn die Katze auf der Tastatur sitzt:
 *
 *    "ROOT HAT DAS CODE REVIEW ÜBERNOMMEN!"
 *
 * Wenn weder Kaffee noch Energy-Drinks vorhanden sind:
 *
 *    "ENTWICKLER-AKKU LEER!"
 *    "Bitte schließen Sie den Hacker an ein Ladegerät an."
 *
 * Überlege, ob du hierfür weitere unabhängige
 * if-Anweisungen oder else if benötigst.
 *
 * Begründe deine Entscheidung.
 *
 * ------------------------------------------------------------
 * 15. GEHEIME NEBENQUEST – DER HOLLYWOOD-HACKER
 * ------------------------------------------------------------
 *
 * In Hollywood benötigt ein Hacker keine Programmierkenntnisse.
 *
 * Er benötigt lediglich:
 *
 * - Eine schwarze Kapuze.
 * - Eine Sonnenbrille.
 * - Grüne Schrift auf schwarzem Hintergrund.
 * - Mindestens drei Monitore.
 * - Dramatische Musik.
 * - Eine Tastatur, auf der möglichst schnell getippt wird.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * monitorAnzahl       = 6
 * grueneSchrift       = true
 * dramatischeMusik    = true
 * tippGeschwindigkeit = 120
 * verstehtJava        = false
 *
 * Der Hollywood-Hacker-Modus wird aktiviert, wenn:
 *
 * - Der Hacker eine Kapuze trägt
 * - UND eine Sonnenbrille trägt
 * - UND mindestens drei Monitore besitzt
 * - UND grüne Schrift aktiviert ist
 * - UND dramatische Musik läuft
 * - UND die Tippgeschwindigkeit mindestens 100 beträgt.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "HOLLYWOOD-HACKER-MODUS AKTIVIERT!"
 *    "Ich bin drin!"
 *    "Niemand weiß, was gerade passiert ist."
 *
 * Andernfalls:
 *
 *    "Hollywood-Hacker-Modus nicht verfügbar."
 *    "Bitte kaufe mehr RGB-Beleuchtung."
 *
 * Programmiere anschließend eine unabhängige if-else-Verzweigung.
 *
 * Wenn der Hacker Java versteht:
 *
 *    "ECHTE PROGRAMMIERKENNTNISSE ERKANNT!"
 *    "Du benötigst keine dramatische Musik."
 *
 * Andernfalls:
 *
 *    "Bitte beginne mit Variablen und Bedingungen."
 *    "Eine Kapuze ersetzt keine Ausbildung."
 *
 * EXPERIMENT:
 *
 * Verändere sämtliche Werte selbstständig.
 *
 * Erzeuge folgende Situationen:
 *
 * a) Hollywood-Hacker ohne Programmierkenntnisse.
 *
 * b) Programmierer ohne Hollywood-Ausrüstung.
 *
 * c) Programmierer mit vollständiger Hollywood-Ausrüstung.
 *
 * d) Weder Programmierer noch Hollywood-Hacker.
 *
 * e) Alles vorhanden, aber nur zwei Monitore.
 *
 * f) Alles vorhanden, aber keine dramatische Musik.
 *
 * - Warum sind hier zwei unabhängige Verzweigungen sinnvoll?
 * - Kann jemand beide Bedingungen gleichzeitig erfüllen?
 * - Erhöht RGB-Beleuchtung tatsächlich die Java-Kenntnisse?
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
 * - Alle Aufgaben bleiben innerhalb der virtuellen Simulation.
 * - Die Katze bekommt keine zusätzlichen Administratorrechte.
 * - RGB-Beleuchtung erhöht nicht den Arbeitsspeicher.
 * - Arbeitsspeicher kann nicht heruntergeladen werden.
 * - Eine Kapuze ersetzt keine Programmierkenntnisse.
 * - Eine Sonnenbrille ist kein Debugger.
 * - Kaffee ist kein gültiger Java-Datentyp.
 * - Eine Gummiente ist ein legitimer Gesprächspartner.
 * - Java und JavaScript sind nicht dasselbe.
 * - Der Praktikant darf freitags nicht deployen.
 * - Fehlermeldungen müssen gelesen werden.
 * - "Auf meinem Rechner funktioniert es" ist kein Testverfahren.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 64 GB virtueller Arbeitsspeicher
 * + 100 Energy-Drinks
 * + 500 Tassen Kaffee
 * + 10000 Credits
 * + 1 mechanische Tastatur mit RGB-Beleuchtung
 * + 1 legendäre Hacker-Kapuze
 * + 1 Gummiente mit Administratorrechten im Spiel
 * + 1 Katze mit Java-Zertifikat
 * + 1 funktionierender Drucker (mythisch)
 * + 1 Server mit verständlicher Dokumentation
 * + 0 NullPointerExceptions
 * - 42 Bugs
 * - 99 Support-Tickets
 *
 * Dein neuer legendärer Titel:
 *
 *               "NeoNullPointer – Master of the JVM"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "Hello, Hacker!"
 * Das erste Programm erfolgreich gestartet.
 *
 * "The Matrix: Reloaded"
 * Das Programm nach einer Wertänderung erneut ausgeführt.
 *
 * "The Matrix: Recompiled"
 * Sämtliche Compilerfehler erfolgreich behoben.
 *
 * "Mr. Robot.java"
 * Alle Variablen mit passenden Datentypen erstellt.
 *
 * "Hackerman"
 * Eine Aufgabe beim ersten Versuch gelöst.
 *
 * "Access Granted"
 * Eine UND-Verknüpfung korrekt programmiert.
 *
 * "Access Denied"
 * Eine falsche Bedingung erfolgreich erkannt.
 *
 * "Boolean Rhapsody"
 * Logische Operatoren erfolgreich kombiniert.
 *
 * "The Dark Side of Else"
 * Eine if-else-if-Kette korrekt programmiert.
 *
 * "Ctrl + Alt + Debug"
 * Einen eigenen Programmierfehler gefunden.
 *
 * "Root of All Evil"
 * Die Administrator-Katze erfolgreich berücksichtigt.
 *
 * "404: Sleep Not Found"
 * Sämtliche Energie-Grenzwerte getestet.
 *
 * "Stack Overflow Survivor"
 * Eine Aufgabe selbstständig gelöst.
 *
 * "Rubber Duck Senior Developer"
 * Der Gummiente den eigenen Quellcode erklärt.
 *
 * "The Missing Semicolon"
 * Ein fehlendes Semikolon nach 20 Minuten gefunden.
 *
 * "sudo make me a sandwich"
 * Den virtuellen Nerd-Shop erfolgreich programmiert.
 *
 * "RAMbo"
 * Das Arbeitsspeicher-Upgrade erfolgreich gekauft.
 *
 * "Git Happens"
 * Einen selbst verursachten Fehler behoben.
 *
 * "It Works on My Machine"
 * Das Programm erfolgreich gestartet.
 *
 * "Friday Deployment Survivor"
 * Die Freigabebedingung korrekt programmiert.
 *
 * "There Is No Spoon"
 * Verstanden, warum eine Bedingung false ergibt.
 *
 * "I Know Java"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - Windows 11 auf einem Taschenrechner installieren.
 * - Einer Gummiente objektorientierte Programmierung erklären.
 * - 1000 Support-Tickets alphabetisch sortieren.
 * - Einen Drucker ohne Fehlermeldung zum Laufen bringen.
 * - Linux auf einer Mikrowelle installieren.
 * - Sämtliche Variablen eines Legacy-Projekts umbenennen.
 * - Der Katze den Unterschied zwischen = und == erklären.
 * - 800 TODO-Kommentare vollständig abarbeiten.
 * - Einen Server mit einer Kartoffel betreiben.
 * - Einen Gaming-PC ohne RGB-Beleuchtung benutzen.
 * - Die Java-Dokumentation freiwillig lesen.
 * - Dem Praktikanten erklären, warum Tests wichtig sind.
 * - Java und JavaScript vor einem Prüfungsausschuss vergleichen.
 *
 * ============================================================
 *
 * Morpheus:
 *
 * "Du hast die Wahl zwischen zwei Pillen."
 *
 * "Die blaue Pille: Dein Programm funktioniert angeblich."
 *
 * "Die rote Pille: Du liest die Fehlermeldung."
 *
 * NeoNullPointer:
 *
 * "Kann ich stattdessen einen Energy-Drink haben?"
 *
 * Agent Semikolon:
 *
 * "Auf meinem Rechner funktioniert es!"
 *
 * Praktikant:
 *
 * "Ich habe nur eine Kleinigkeit geändert."
 *
 * Administrator-Katze Root:
 *
 * "Miau."
 *
 * Gummiente:
 *
 * "..."
 *
 * Compiler:
 *
 * "BUILD SUCCESSFUL!"
 *
 * NeoNullPointer:
 *
 * "Ich bin drin!"
 *
 * Senior-Entwickler:
 *
 * "Du hast lediglich eine if-Anweisung geschrieben."
 *
 * ============================================================
 *
 *                  WAKE UP, PROGRAMMER...
 *
 *                    THE JVM HAS YOU.
 *
 *               FOLLOW THE WHITE GUMMIENTE.
 *
 * ============================================================
 */
}
