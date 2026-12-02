package tag03.uebungen.bedingungen;

public class Abenteuer {
    /*
 * ============================================================
 * AUFGABE: DAS VERLORENE ARTEFAKT – RAIDERS OF THE LOST CODE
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
 * Tief im unerforschten Dschungel befindet sich ein
 * geheimnisvoller Tempel.
 *
 * Der Legende nach liegt dort ein mächtiges Artefakt:
 *
 *                  DER GOLDENE USB-STICK
 *
 * Auf ihm befindet sich der einzige fehlerfreie
 * Java-Quellcode der Menschheitsgeschichte.
 *
 * Zahlreiche Abenteurer haben bereits versucht,
 * das Artefakt zu finden.
 *
 * Einige scheiterten an gefährlichen Fallen.
 * Andere verliefen sich im Dschungel.
 * Die meisten scheiterten an einem fehlenden Semikolon.
 *
 * Du bist Indiana Java, professioneller Schatzjäger,
 * Hobby-Archäologe und zertifizierter Bug-Beseitiger.
 *
 * Deine Ausrüstung besteht aus einem Rucksack,
 * einer Taschenlampe und einem Laptop mit 12 % Akku.
 *
 * Dein Expeditionspartner Kevin ist Praktikant.
 *
 * Kevin hat die Schatzkarte ausgedruckt.
 * Leider nur die Rückseite.
 *
 * Deine Aufgabe ist es, ein Kontrollsystem für
 * dein Abenteuer zu programmieren.
 *
 * Alle Regeln sind frei erfundene Spielregeln.
 *
 * ------------------------------------------------------------
 * 1. ERSTELLE DEINEN ABENTEURER
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens DschungelAbenteuer
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * heldenName          = "Indiana Java"
 * lebensPunkte        = 100
 * ausdauer            = 80
 * hunger              = 40
 * wasserFlaschen      = 5
 * heilTraenke         = 3
 * goldMuenzen         = 250
 * fackeln             = 4
 * gegnerAnzahl        = 5
 * erfahrungsPunkte    = 950
 * rucksackGewicht     = 12.5
 * akkuProzent         = 12
 *
 * hatSchatzkarte      = true
 * hatSchluessel       = false
 * hatSeil             = true
 * hatKompass          = true
 * istVergiftet        = false
 * falleAktiv          = true
 * brueckeIntakt       = false
 * kevinDabei          = true
 * wlanVerfuegbar      = false
 *
 * Gib den Namen des Abenteurers, seine Lebenspunkte,
 * seine Ausdauer und das Gewicht seines Rucksacks aus.
 *
 * ------------------------------------------------------------
 * 2. WILLKOMMEN IM DSCHUNGEL – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Dein Abenteuer beginnt.
 *
 * Nach ungefähr fünf Minuten hat Kevin bereits
 * den Kompass verloren und einen Affen beleidigt.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn der Hunger größer als 70 ist:
 *
 *    "WARNUNG: Dein Magen hat einen eigenen Soundtrack."
 *
 * b) Wenn der Akku weniger als 20 Prozent besitzt:
 *
 *    "KRITISCHER AKKUSTAND!"
 *    "Die größte Gefahr im Dschungel ist fehlender Strom."
 *
 * c) Wenn mehr als 10 Gegner in der Nähe sind:
 *
 *    "Unangekündigte Besucher erkannt!"
 *    "Bitte keine Freundschaftsanfragen verschicken."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Expeditionsdiagnose abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * hunger       = 90
 * akkuProzent  = 5
 * gegnerAnzahl = 15
 *
 * Überlege vor dem Programmstart:
 *
 * - Welche Meldungen erscheinen?
 * - Können alle drei if-Blöcke ausgeführt werden?
 * - Welche Meldung erscheint immer?
 *
 * Verändere die Werte anschließend selbstständig so,
 * dass keine der drei Bedingungen erfüllt ist.
 *
 * Teste außerdem die exakten Grenzwerte.
 *
 * ------------------------------------------------------------
 * 3. DIE LETZTE WASSERFLASCHE – IF-ELSE
 * ------------------------------------------------------------
 *
 * Nach mehreren Stunden im Dschungel hast du Durst.
 *
 * Kevin schlägt vor, einfach eine Kokosnuss zu öffnen.
 *
 * Mit dem Laptop.
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens eine Wasserflasche vorhanden ist:
 *
 * - Verringere wasserFlaschen um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldungen aus:
 *
 *   "Wasser getrunken!"
 *   "Abenteurer.exe wurde erfolgreich rehydriert."
 *
 * Andernfalls:
 *
 *   "ERROR 404: Wasser not found!"
 *   "Kevin schlägt vor, eine Wolke herunterzuladen."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für wasserFlaschen:
 *
 * 5, 2, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte wasserFlaschen-- innerhalb
 *   des if-Blocks stehen?
 *
 * - Was passiert bei genau einer Wasserflasche?
 *
 * - Wird der else-Block ausgeführt, nachdem die letzte
 *   Wasserflasche verbraucht wurde?
 *
 * - Warum werden nicht automatisch alle Flaschen getrunken?
 *
 * - Was passiert, wenn du wasserFlaschen-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. DER ABENTEURER-STATUS – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Dein Expeditionscomputer soll automatisch bewerten,
 * in welchem Zustand sich der Abenteurer befindet.
 *
 * Kevin wollte diese Aufgabe übernehmen.
 *
 * Seine bisherige Bewertung lautete:
 *
 * "Sieht noch lebendig aus."
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Lebenspunkte kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger Wert!"
 *    "Hat Kevin wieder Cheat-Codes eingegeben?"
 *
 * Lebenspunkte genau 0:
 *
 *    "GAME OVER!"
 *    "Bitte laden Sie Ihren letzten Speicherstand."
 *
 * Lebenspunkte kleiner als 25:
 *
 *    "Kritischer Zustand!"
 *    "Du siehst aus wie ein Entwickler nach einem Nachtdienst."
 *
 * Lebenspunkte kleiner als 50:
 *
 *    "Stark angeschlagen."
 *    "Selbst die Mücken machen sich Sorgen."
 *
 * Lebenspunkte kleiner als 80:
 *
 *    "Leicht angeschlagen."
 *    "Eine Pause und ein belegtes Brötchen wären sinnvoll."
 *
 * Lebenspunkte kleiner als 100:
 *
 *    "Abenteurer ist einsatzbereit!"
 *    "Die nächste schlechte Entscheidung kann kommen."
 *
 * Andernfalls:
 *
 *    "PERFEKTER ZUSTAND!"
 *    "Indiana Java befindet sich im Legendary-Modus."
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
 * 80 Lebenspunkte vor die Prüfung auf weniger als
 * 25 Lebenspunkte setzt?
 *
 * Teste es mit lebensPunkte = 10.
 *
 * - Welche Meldung erscheint jetzt?
 * - Warum wird der kritischere Zustand nicht erkannt?
 * - Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * ------------------------------------------------------------
 * 5. DIE HÄNGEBRÜCKE DES TODES – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Vor dir befindet sich eine uralte Hängebrücke.
 *
 * Laut Kevin wurde sie zuletzt vor 800 Jahren gewartet.
 *
 * Der TÜV-Aufkleber ist nicht mehr lesbar.
 *
 * Die Brücke darf in unserer Spielsimulation
 * überquert werden, wenn:
 *
 * - Die Brücke intakt ist.
 * - UND ein Seil vorhanden ist.
 * - UND der Abenteurer mindestens 30 Ausdauer besitzt.
 * - UND das Rucksackgewicht höchstens 20 Kilogramm beträgt.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "BRÜCKE FREIGEGEBEN!"
 *    "Du erreichst erfolgreich die andere Seite."
 *    "Achievement unlocked: Bridge Over Troubled Java."
 *
 * Andernfalls:
 *
 *    "ÜBERQUERUNG NICHT MÖGLICH!"
 *    "Die Brücke unterstützt deine Hardware nicht."
 *    "Kevin empfiehlt einen Neustart der Brücke."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 *
 * b) Die Brücke ist nicht intakt.
 *
 * c) Es ist kein Seil vorhanden.
 *
 * d) Die Ausdauer beträgt genau 29.
 *
 * e) Die Ausdauer beträgt genau 30.
 *
 * f) Der Rucksack wiegt genau 20 Kilogramm.
 *
 * g) Der Rucksack wiegt 20.1 Kilogramm.
 *
 * h) Keine Voraussetzung ist erfüllt.
 *
 * Setze vor jedem Experiment die benötigten Werte neu.
 *
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 * - Welche Bedingungen müssen gleichzeitig erfüllt sein?
 *
 * ------------------------------------------------------------
 * 6. DER FALLEN-DETEKTOR – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Du erreichst den Eingang des geheimnisvollen Tempels.
 *
 * Über dem Eingang steht:
 *
 * "Betreten auf eigene Gefahr. Keine Rückerstattung."
 *
 * Kevin drückt sofort auf einen großen roten Knopf.
 *
 * Dein Warnsystem soll Alarm auslösen, wenn:
 *
 * - Eine Falle aktiv ist
 * - ODER mehr als 10 Gegner in der Nähe sind
 * - ODER der Abenteurer vergiftet ist
 * - ODER weniger als 20 Lebenspunkte vorhanden sind.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "TEMPEL-ALARM!"
 *    "Bitte bewahren Sie professionelle Panik."
 *    "Kevin darf ab sofort nichts mehr anfassen."
 *
 * Andernfalls:
 *
 *    "Keine Gefahr erkannt."
 *    "Das ist für einen uralten Tempel äußerst verdächtig."
 *
 * EXPERIMENT:
 *
 * falleAktiv | gegnerAnzahl | istVergiftet | lebensPunkte
 * ------------------------------------------------------------
 *   false    |      0       |    false     |     100
 *   true     |      0       |    false     |     100
 *   false    |     11       |    false     |     100
 *   false    |      0       |    true      |     100
 *   false    |      0       |    false     |      19
 *   true     |     50       |    true      |       5
 *   false    |     10       |    false     |      20
 *
 * Sage jeweils voraus, ob der Alarm ausgelöst wird.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum löst eine aktive Falle allein plötzlich
 *   keinen Alarm mehr aus?
 * - Warum wäre dieses Warnsystem im Spiel ungeeignet?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. KEVIN UND DIE VERBOTENE TRUHE – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Du findest eine geheimnisvolle Schatztruhe.
 *
 * Auf der Truhe steht:
 *
 * "Nicht öffnen!"
 *
 * Kevin interpretiert dies als unverbindliche Empfehlung.
 *
 * Die Truhe darf untersucht werden, wenn die Falle
 * NICHT aktiv ist.
 *
 * Wenn die Falle nicht aktiv ist:
 *
 *    "Schatztruhe kann untersucht werden!"
 *    "Kevin darf unter Aufsicht näherkommen."
 *
 * Andernfalls:
 *
 *    "FALLE ERKANNT!"
 *    "Kevin, nimm sofort die Finger davon!"
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend den Wert von falleAktiv aus.
 *
 * EXPERIMENT:
 *
 * Teste falleAktiv mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Eine Rast soll nur möglich sein, wenn:
 *
 * - Der Abenteurer NICHT vergiftet ist
 * - UND keine Falle aktiv ist
 * - UND keine Gegner in der Nähe sind.
 *
 * Programmiere eine weitere if-else-Verzweigung.
 *
 * Wenn eine Rast möglich ist:
 *
 *    "Lagerfeuer freigeschaltet!"
 *    "Kevin versucht, Marshmallows zu kompilieren."
 *
 * Andernfalls:
 *
 *    "Rast nicht möglich!"
 *    "Schlafen ist momentan ein kostenpflichtiges DLC."
 *
 * Teste mindestens fünf unterschiedliche Kombinationen.
 *
 * ------------------------------------------------------------
 * 8. DAS MONSTER-LEXIKON – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Dein Expeditionscomputer benötigt ein digitales Lexikon
 * für sämtliche Kreaturen des Dschungels.
 *
 * Die bisherige Software hat einen Drachen als
 * besonders warmen Goldhamster identifiziert.
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * kreatur = "Drache"
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Goblin":
 *
 *    "Kreatur: Goblin"
 *    "Besitzt 4 MB RAM und erstaunlich viel Selbstvertrauen."
 *
 * Bei "Troll":
 *
 *    "Kreatur: Troll"
 *    "Blockiert Brücken und Kommentarspalten."
 *
 * Bei "Drache":
 *
 *    "Kreatur: Drache"
 *    "Integrierte Heizung mit 9000 Watt."
 *    "Nicht für den Einsatz im Serverraum geeignet."
 *
 * Bei "Skelett":
 *
 *    "Kreatur: Skelett"
 *    "Hat sämtliche unnötige Hardware entfernt."
 *    "Extrem minimalistisches Design."
 *
 * Bei "Mumie":
 *
 *    "Kreatur: Mumie"
 *    "Legacy-System aus dem Jahr 2500 vor Christus."
 *    "Letztes Sicherheitsupdate: Unbekannt."
 *
 * Bei "Riesenspinne":
 *
 *    "Kreatur: Riesenspinne"
 *    "Spezialgebiet: Webentwicklung."
 *    "Besitzt acht Beine und trotzdem keinen Schreibtisch."
 *
 * Bei "Schleim":
 *
 *    "Kreatur: Schleim"
 *    "Besitzt keine feste Form und keinen festen Datentyp."
 *
 * Bei "Einhorn":
 *
 *    "Kreatur: Einhorn"
 *    "Legendäre Seltenheit."
 *    "Ähnlich selten wie fehlerfreier Quellcode."
 *
 * Bei "Mimik":
 *
 *    "Kreatur: Mimik"
 *    "Tarnt sich als Schatztruhe."
 *    "Überraschung! Das ist kein Loot, sondern ein Bug."
 *
 * Bei "Kevin":
 *
 *    "Kreatur: Praktikant"
 *    "Gefahrenstufe: Situationsabhängig."
 *    "Darf nicht unbeaufsichtigt deployen."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Kreatur not found!"
 *    "Bitte aktualisieren Sie Ihre Monster-Datenbank."
 *
 * EXPERIMENT:
 *
 * Teste alle Kreaturen sowie folgende Werte:
 *
 * "drache"
 * "DRACHE"
 * "Drache "
 * "Pikachu"
 * "Steuerberater"
 * "Windows Update"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Drache " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER TAG IM DSCHUNGEL
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Es ist Montagmorgen.
 *
 * Du hast dich verlaufen.
 * Dein Rucksack ist zu schwer.
 * Die Taschenlampe funktioniert nicht.
 * Dein Laptop hat fast keinen Akku mehr.
 * Kevin hat die Schatzkarte als Toilettenpapier benutzt.
 *
 * Laut Expeditionsleitung befindet sich das Projekt
 * weiterhin vollständig im Zeitplan.
 *
 * Setze folgende Werte:
 *
 * lebensPunkte    = 10
 * ausdauer        = 5
 * wasserFlaschen  = 0
 * fackeln         = 0
 * akkuProzent     = 2
 * hatSchatzkarte  = false
 * rucksackGewicht = 35.5
 * wlanVerfuegbar  = false
 *
 * Programmiere acht unabhängige if-Anweisungen.
 *
 * Wenn die Lebenspunkte kleiner als 20 sind:
 *
 *    "Abenteurer benötigt dringend Heilung."
 *
 * Wenn die Ausdauer kleiner als 10 ist:
 *
 *    "Abenteurer befindet sich im Energiesparmodus."
 *
 * Wenn keine Wasserflaschen vorhanden sind:
 *
 *    "Getränkeversorgung.exe reagiert nicht."
 *
 * Wenn keine Fackeln vorhanden sind:
 *
 *    "Dark Mode wurde unfreiwillig aktiviert."
 *
 * Wenn der Akku weniger als 5 Prozent besitzt:
 *
 *    "Bitte speichern, bevor die Zivilisation endet."
 *
 * Wenn keine Schatzkarte vorhanden ist:
 *
 *    "Navigation fehlgeschlagen!"
 *    "Kevin empfiehlt, einfach immer geradeaus zu laufen."
 *
 * Wenn der Rucksack mehr als 20 Kilogramm wiegt:
 *
 *    "Inventar überladen!"
 *    "Du kannst nicht sämtliche Steine mitnehmen."
 *
 * Wenn kein WLAN verfügbar ist:
 *
 *    "Stack Overflow nicht erreichbar."
 *    "Der wahre Überlebenskampf beginnt."
 *
 * Starte das Programm.
 *
 * Baue anschließend dieselben Bedingungen zusätzlich
 * als if-else-if-Kette auf.
 *
 * Vergleiche die Ausgaben beider Varianten.
 *
 * - Warum erscheinen bei der ersten Variante acht Meldungen?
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
 * 10. LEVEL UP – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Du hast eine Nebenquest abgeschlossen.
 *
 * Die Aufgabe bestand darin, Kevin aus einem
 * leeren Fass zu befreien.
 *
 * Dafür erhältst du Erfahrungspunkte.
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
 *     System.out.println("LEVEL UP!");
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
 * Setze fackeln auf 0 und untersuche:
 *
 * if (fackeln-- > 0) {
 *     System.out.println("Fackel entzündet!");
 * } else {
 *     System.out.println("Keine Fackeln vorhanden!");
 * }
 *
 * Gib anschließend fackeln aus.
 *
 * - Warum besitzt der Abenteurer plötzlich -1 Fackeln?
 * - Warum wird der Wert verändert, obwohl die
 *   Bedingung false ergibt?
 *
 * Programmiere eine bessere Variante, bei der eine
 * Fackel nur dann abgezogen wird, wenn eine vorhanden ist.
 *
 * Negative Fackeln erzeugen leider kein negatives Licht.
 *
 * ------------------------------------------------------------
 * 11. BONUS – DER GEHEIMNISVOLLE HÄNDLER
 * ------------------------------------------------------------
 *
 * Mitten im Dschungel steht ein Händler.
 *
 * Niemand weiß, wie er dorthin gekommen ist.
 *
 * Er besitzt weder ein Fahrzeug noch eine Schatzkarte.
 * Trotzdem verkauft er WLAN-Router.
 *
 * Sein Sortiment:
 *
 * Wasserflasche:          10 Goldmünzen
 * Fackel:                 20 Goldmünzen
 * Heiltrank:              50 Goldmünzen
 * Seil:                   80 Goldmünzen
 * Kompass:               100 Goldmünzen
 * Legendärer USB-Stick:  999 Goldmünzen
 * Kevin-Handbuch:       5000 Goldmünzen
 *
 * Das Kevin-Handbuch besitzt 800 Seiten.
 * Auf jeder Seite steht lediglich: "Nicht anfassen!"
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt           = "Heiltrank"
 * preis             = 0
 * hatUsbStick       = false
 * hatKevinHandbuch  = false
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
 *   "Nein, wir verkaufen keine funktionierenden Zeitmaschinen."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Goldmünzen vorhanden sind:
 *
 * - Ziehe den Preis von goldMuenzen ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn eine Wasserflasche gekauft wurde,
 *   erhöhe wasserFlaschen um 1.
 *
 * - Wenn eine Fackel gekauft wurde,
 *   erhöhe fackeln um 1.
 *
 * - Wenn ein Heiltrank gekauft wurde,
 *   erhöhe heilTraenke um 1.
 *
 * - Wenn ein Seil gekauft wurde,
 *   setze hatSeil auf true.
 *
 * - Wenn ein Kompass gekauft wurde,
 *   setze hatKompass auf true.
 *
 * - Wenn der legendäre USB-Stick gekauft wurde,
 *   setze hatUsbStick auf true.
 *
 * - Wenn das Kevin-Handbuch gekauft wurde,
 *   setze hatKevinHandbuch auf true.
 *
 * Andernfalls:
 *
 *   "Kauf nicht möglich!"
 *   "Der Händler akzeptiert keine Erfahrungspunkte."
 *   "Auch Kevin wird nicht als Zahlungsmittel akzeptiert."
 *
 * Gib anschließend den verbleibenden Kontostand
 * und den aktuellen Inventarbestand aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Heiltrank kaufen mit 250 Goldmünzen.
 *
 * b) Fackel kaufen mit genau 20 Goldmünzen.
 *
 * c) USB-Stick kaufen mit 998 Goldmünzen.
 *
 * d) Kompass kaufen mit genau 100 Goldmünzen.
 *
 * e) Unbekanntes Produkt kaufen mit 99999 Goldmünzen.
 *
 * f) Wasserflasche kaufen mit 0 Goldmünzen.
 *
 * g) Kevin-Handbuch kaufen mit genau 5000 Goldmünzen.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DAS GEHEIMNIS DES VERLORENEN TEMPELS
 * ------------------------------------------------------------
 *
 * Du erreichst eine riesige steinerne Tür.
 *
 * Auf ihr befinden sich geheimnisvolle Schriftzeichen.
 *
 * Nach stundenlanger Übersetzung stellst du fest:
 *
 * "Bitte geben Sie Ihr Passwort ein."
 *
 * Selbst antike Hochkulturen hatten offenbar
 * Probleme mit der Benutzerverwaltung.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * passwort          = "JavaIstMagie"
 * fehlVersuche      = 2
 * tempelAktiv       = true
 * raetselGeloest    = false
 * hatGeheimCode     = true
 * kontoGesperrt     = false
 *
 * Der Tempel darf in unserer Simulation betreten werden,
 * wenn:
 *
 * - Der Tempel aktiv ist
 * - UND das Benutzerkonto NICHT gesperrt ist
 * - UND der Abenteurer mindestens 30 Lebenspunkte besitzt
 * - UND keine Falle aktiv ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Abenteurer besitzt einen Schlüssel
 *     UND hat das Rätsel gelöst.
 *
 *   - Das Passwort lautet "JavaIstMagie"
 *     UND es gab weniger als 3 Fehlversuche.
 *
 *   - Der Abenteurer besitzt den Geheimcode.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren,
 * equals() und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "TEMPEL GEÖFFNET!"
 *    "Die antike Firewall wurde erfolgreich passiert."
 *    "Achievement unlocked: Indiana Boolean."
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Bitte wenden Sie sich an den Tempel-Administrator."
 *    "Letzte Anmeldung: vor 3000 Jahren."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Der Tempel wird erfolgreich geöffnet.
 *
 * b) Der Abenteurer besitzt einen Schlüssel,
 *    hat aber das Rätsel nicht gelöst und keine Alternative.
 *
 * c) Der Abenteurer besitzt keinen Schlüssel,
 *    kennt aber das korrekte Passwort.
 *
 * d) Das Passwort ist falsch, aber der Geheimcode
 *    ist vorhanden und alle Grundvoraussetzungen stimmen.
 *
 * e) Der Tempel ist nicht aktiv.
 *
 * f) Das Passwort ist korrekt, aber es gab genau
 *    3 Fehlversuche und keine alternative Berechtigung.
 *
 * g) Der Abenteurer besitzt genau 30 Lebenspunkte.
 *
 * h) Der Abenteurer besitzt genau 29 Lebenspunkte.
 *
 * i) Alle Zugangsberechtigungen sind vorhanden,
 *    aber das Benutzerkonto ist gesperrt.
 *
 * Entferne anschließend testweise die äußeren Klammern,
 * welche die drei Zugangsmöglichkeiten zusammenfassen.
 *
 * Setze tempelAktiv auf false und
 * hatGeheimCode auf true.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Kann der Geheimcode plötzlich sämtliche
 *   anderen Voraussetzungen umgehen?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – DER WÄCHTER DES ARTEFAKTS
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Abenteurer!
 *
 * Nach zahlreichen Fallen, gefährlichen Kreaturen
 * und ungefähr 47 schlechten Entscheidungen von Kevin
 * erreichst du endlich die Schatzkammer.
 *
 * Dort wartet ein riesiger steinerner Golem.
 *
 * Sein Name:
 *
 *                  NULLPOINTER, DER ZERSTÖRER
 *
 * Er wurde vor 3000 Jahren programmiert.
 *
 * Seitdem hat niemand seinen Quellcode dokumentiert.
 *
 * Seine Spezialfähigkeiten:
 *
 * - Unverständliche Fehlermeldungen
 * - Endlose Ladebildschirme
 * - Fehlende Dokumentation
 * - Automatische Updates während des Bosskampfes
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * hatMagischesSchwert = true
 * hatZauberStab       = false
 * mana                = 50
 * bossLebensPunkte    = 200
 * bossBesiegt         = false
 * artefaktGefunden    = false
 * hatSchutzSchild     = true
 *
 * Der finale Bosskampf darf in unserer Simulation
 * begonnen werden, wenn:
 *
 * - Der Boss noch NICHT besiegt wurde
 * - UND der Boss mehr als 0 Lebenspunkte besitzt
 * - UND der Abenteurer mindestens 50 Lebenspunkte besitzt
 * - UND der Abenteurer mindestens 30 Ausdauer besitzt
 * - UND der Abenteurer NICHT vergiftet ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Abenteurer besitzt ein magisches Schwert
 *     UND einen Schutzschild.
 *
 *   - Der Abenteurer besitzt einen Zauberstab
 *     UND mindestens 50 Mana.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "FINAL BOSS FREIGESCHALTET!"
 *    "Epische Bossmusik wird geladen..."
 *    "NullPointer.exe wurde gestartet."
 *    "Kevin versteckt sich hinter einem Blumentopf."
 *
 * Andernfalls:
 *
 *    "BOSSKAMPF NICHT MÖGLICH!"
 *    "Bitte absolviere weitere Nebenquests."
 *    "Der Boss hat seinen Termin bereits verschoben."
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Alle Voraussetzungen erfüllt,
 *    Schwert und Schutzschild vorhanden.
 *
 * b) Kein Schwert, aber Zauberstab und genau 50 Mana.
 *
 * c) Zauberstab vorhanden, aber nur 49 Mana
 *    und keine alternative Ausrüstung.
 *
 * d) Perfekte Ausrüstung, aber nur 49 Lebenspunkte.
 *
 * e) Perfekte Ausrüstung, aber nur 29 Ausdauer.
 *
 * f) Der Boss wurde bereits besiegt.
 *
 * g) Der Boss besitzt 0 Lebenspunkte.
 *
 * h) Der Abenteurer ist vergiftet.
 *
 * i) Der Abenteurer besitzt genau 50 Lebenspunkte,
 *    genau 30 Ausdauer und die passende Ausrüstung.
 *
 * Setze die veränderten Variablen vor jedem Test zurück.
 *
 * ------------------------------------------------------------
 * 14. BONUS-BONUS – DIE FLUCHT AUS DEM TEMPEL
 * ------------------------------------------------------------
 *
 * Du hast den Golem besiegt.
 *
 * Der goldene USB-Stick gehört dir.
 *
 * Kevin hat allerdings einen weiteren Knopf gedrückt.
 *
 * Der Tempel beginnt einzustürzen.
 *
 * Kevin:
 *
 * "Ich wollte nur gucken, was passiert."
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * verbleibendeSekunden = 60
 * ausgangEntfernung    = 40
 * geheimerAusgang      = true
 * hauptAusgangFrei     = false
 * tempelStuerztEin     = true
 * hatArtefakt          = true
 * kevinGerettet        = false
 *
 * Die Flucht ist in unserer vereinfachten Simulation möglich,
 * wenn:
 *
 * - Der Abenteurer das Artefakt besitzt
 * - UND mehr als 0 Lebenspunkte besitzt
 * - UND mindestens 20 Ausdauer besitzt
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Hauptausgang ist frei
 *     UND die verbleibenden Sekunden sind mindestens
 *     so groß wie die Entfernung zum Ausgang.
 *
 *   - Ein geheimer Ausgang ist vorhanden
 *     UND mindestens 10 Sekunden verbleiben.
 *
 * Wenn die Flucht möglich ist:
 *
 * - Wenn Kevin dabei ist, setze kevinGerettet auf true.
 * - Setze artefaktGefunden auf true.
 *
 * Gib folgende Meldungen aus:
 *
 *    "MISSION COMPLETE!"
 *    "Der goldene USB-Stick wurde erfolgreich geborgen!"
 *    "Das Abenteuer wurde erfolgreich abgeschlossen."
 *
 * Andernfalls:
 *
 *    "MISSION FAILED!"
 *    "Der Tempel wurde unerwartet heruntergefahren."
 *    "Bitte laden Sie Ihren letzten Speicherstand."
 *
 * Gib anschließend die Werte von artefaktGefunden
 * und kevinGerettet aus.
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass:
 *
 * a) Die Flucht über den Hauptausgang gelingt.
 *
 * b) Die Flucht über den geheimen Ausgang gelingt.
 *
 * c) Die Flucht wegen fehlender Zeit scheitert.
 *
 * d) Die Flucht trotz genügend Zeit scheitert,
 *    weil beide Ausgänge nicht verfügbar sind.
 *
 * e) Die Flucht wegen fehlender Ausdauer scheitert.
 *
 * f) Die Flucht gelingt, aber Kevin ist nicht dabei.
 *
 * g) Die Flucht gelingt mit genau 10 Sekunden
 *    über den geheimen Ausgang.
 *
 * h) Die Flucht scheitert mit 9 Sekunden,
 *    obwohl der geheime Ausgang vorhanden ist
 *    und der Hauptausgang blockiert ist.
 *
 * ZUSATZAUFGABE:
 *
 * Wenn der Tempel einstürzt UND Kevin dabei ist,
 * soll unabhängig vom Ergebnis der Flucht zusätzlich
 * folgende Meldung erscheinen:
 *
 *    "URSACHE DES PROBLEMS IDENTIFIZIERT!"
 *    "Kevin hat wieder etwas angefasst."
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
 * - Schreibe deine Beobachtungen als Kommentare in den Code.
 * - Fehlermeldungen dürfen gerne noch lustiger sein.
 * - Drachen dürfen nicht im Serverraum übernachten.
 * - Schatztruhen sind keine gültigen USB-Anschlüsse.
 * - Mumien benötigen regelmäßige Sicherheitsupdates.
 * - Riesenspinnen dürfen ausschließlich Webentwicklung machen.
 * - Ein Kompass benötigt normalerweise kein WLAN.
 * - Kevin bekommt keine Administratorrechte.
 * - Kevin darf keine roten Knöpfe drücken.
 * - Kevin darf grundsätzlich keine Knöpfe drücken.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 50 Heiltränke
 * + 10000 Goldmünzen
 * + 1 legendärer USB-Stick
 * + 1 funktionierender Kompass
 * + 1 Drache mit Wasserkühlung
 * + 1 Riesenspinne mit Webentwickler-Zertifikat
 * + 1 Laptop mit unendlicher Akkulaufzeit
 * + 0 NullPointerExceptions
 * - 1 zerstörter Tempel
 *
 * Dein neuer legendärer Titel:
 *
 *              "Indiana Java – Master of Logic"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "Raiders of the Lost Else"
 * Den fehlenden else-Block erfolgreich gefunden.
 *
 * "Indiana Java and the Temple of Bugs"
 * Sämtliche eigenen Programmierfehler gefunden.
 *
 * "The Last Boolean"
 * Logische Operatoren erfolgreich kombiniert.
 *
 * "Uncharted Variables"
 * Alle Variablen mit passenden Datentypen erstellt.
 *
 * "Tomb Raider: Syntax Edition"
 * Sämtliche Syntaxfehler erfolgreich behoben.
 *
 * "The Legend of the Missing Semicolon"
 * Ein fehlendes Semikolon nach 20 Minuten gefunden.
 *
 * "Dark Souls of Debugging"
 * Trotz zahlreicher Fehlermeldungen nicht aufgegeben.
 *
 * "The Elder Strings"
 * Strings erfolgreich mit equals() verglichen.
 *
 * "Skyrim: Return of the Else If"
 * Die Reihenfolge von Bedingungen verstanden.
 *
 * "Baldur's Gate 403"
 * Eine komplexe Zugangsbedingung programmiert.
 *
 * "The Witcher: Wild Bug Hunt"
 * Sämtliche Grenzwerte erfolgreich getestet.
 *
 * "Assassin's Code"
 * Einen besonders gut versteckten Fehler entdeckt.
 *
 * "Critical Hit: Boolean"
 * Eine komplexe Bedingung beim ersten Versuch gelöst.
 *
 * "Achievement Unlocked: Common Sense"
 * Kevin keine Administratorrechte gegeben.
 *
 * "It Belongs in a Repository!"
 * Das gesamte Abenteuer erfolgreich programmiert.
 *
 * "New Game Plus"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - Einen Drachen mit einem USB-Ventilator kühlen.
 * - Einer Mumie Git erklären.
 * - 500 Schatztruhen alphabetisch sortieren.
 * - Einer Riesenspinne HTML und CSS beibringen.
 * - Den gesamten Tempel in Minecraft nachbauen.
 * - Einen Golem in COBOL programmieren.
 * - Kevin den Unterschied zwischen = und == erklären.
 * - Den Dschungel ohne Google Maps verlassen.
 * - Windows auf einer antiken Steintafel installieren.
 * - Die Tempelsoftware vollständig dokumentieren.
 *
 * ============================================================
 *
 * Indiana Java:
 *
 * "Das gehört in ein Repository!"
 *
 * Kevin:
 *
 * "Was passiert, wenn ich hier draufdrücke?"
 *
 * Indiana Java:
 *
 * "KEVIN, NEIN!"
 *
 * Tempel:
 *
 * "SYSTEM FAILURE!"
 *
 * Golem:
 *
 * "Auf meinem Rechner funktioniert es!"
 *
 * Compiler:
 *
 * "BUILD SUCCESSFUL!"
 *
 * Kevin:
 *
 * "Können wir jetzt Minecraft spielen?"
 *
 * ============================================================
 * ABENTEUER ABGESCHLOSSEN!
 * MÖGE DIE JVM MIT EUCH SEIN!
 * ============================================================
 */
}
