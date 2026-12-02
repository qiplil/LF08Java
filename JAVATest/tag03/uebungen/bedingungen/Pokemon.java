package tag03.uebungen.bedingungen;

public class Pokemon {
    /*
 * ============================================================
 * AUFGABE: POKÉMON – GOTTA CATCH 'EM ALL EXCEPT BUGS!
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
 * Willkommen in der Region Javanto!
 *
 * Professor Eich hat beschlossen, den Pokédex zu modernisieren.
 * Leider wurde die neue Software von Team Rocket entwickelt.
 *
 * Seitdem wird jedes Pokémon als Enton erkannt,
 * Pikachu hat Administratorrechte und Relaxo blockiert
 * nicht nur die Straße, sondern auch den Hauptthread.
 *
 * Ash versucht seit 25 Jahren, Pokémon-Meister zu werden.
 * Hätte er Java gelernt, wäre er vermutlich schon fertig.
 *
 * Deine Aufgabe ist es, ein neues Kontrollsystem für
 * Pokémon-Trainer zu entwickeln.
 *
 * Professor Eich stellt dir dafür drei Starter-Pokémon
 * zur Verfügung:
 *
 * - Bisasam
 * - Glumanda
 * - Schiggy
 *
 * Ein viertes Starter-Pokémon namens NullPointer
 * wurde aus technischen Gründen entfernt.
 *
 * Alle Regeln sind vereinfachte Regeln unserer Spielsimulation.
 *
 * ------------------------------------------------------------
 * 1. DEIN TRAINERPROFIL
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens PokemonAbenteuer
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * trainerName       = "Ash Ketchum"
 * pokemonName       = "Pikachu"
 * lebensPunkte      = 80
 * maximaleKP        = 100
 * level             = 15
 * pokeBaelle        = 5
 * heilTraenke       = 3
 * orden             = 2
 * pokedollar        = 1500
 * gegnerLevel       = 12
 * hunger            = 40
 *
 * istVergiftet      = false
 * istParalysiert    = false
 * hatPokedex        = true
 * gegnerGeschwaecht = true
 * teamRocketInSicht = false
 * hatFahrrad        = false
 *
 * Gib den Trainernamen, den Namen des Pokémon,
 * dessen Level und Lebenspunkte aus.
 *
 * ------------------------------------------------------------
 * 2. DER POKÉDEX – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Professor Eich möchte, dass der Pokédex automatisch
 * wichtige Informationen ausgibt.
 *
 * Programmiere drei unabhängige if-Anweisungen.
 *
 * a) Wenn das Pokémon weniger als 30 Lebenspunkte besitzt:
 *
 *    "WARNUNG: Dein Pokémon braucht eine Pause!"
 *
 * b) Wenn das Pokémon mindestens Level 16 erreicht hat:
 *
 *    "Entwicklungsprüfung verfügbar!"
 *
 * c) Wenn Team Rocket in Sicht ist:
 *
 *    "Nicht schon wieder diese beiden!"
 *    "Bitte bereite dich auf einen 5-minütigen Monolog vor."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Pokédex-Scan abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Ändere folgende Werte:
 *
 * lebensPunkte      = 20
 * level             = 16
 * teamRocketInSicht = true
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
 * 3. GOTTA CATCH 'EM ALL – IF-ELSE
 * ------------------------------------------------------------
 *
 * Ein wildes Karpador erscheint!
 *
 * Es setzt Platscher ein.
 *
 * Nichts passiert.
 *
 * Karpador ist trotzdem sehr stolz auf sich.
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens ein Pokéball vorhanden ist:
 *
 * - Verringere die Anzahl der Pokébälle um 1.
 * - Gib die verbleibende Anzahl aus.
 * - Gib folgende Meldung aus:
 *
 *   "Pokéball geworfen!"
 *   "Karpador ist emotional beeindruckt."
 *
 * Andernfalls:
 *
 *   "ERROR 404: Pokéball not found!"
 *   "Du bewirfst Karpador stattdessen mit guten Ratschlägen."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte für pokeBaelle:
 *
 * 5, 1, 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte pokeBaelle-- innerhalb des if-Blocks stehen?
 *
 * - Was passiert, wenn genau ein Pokéball vorhanden ist?
 *
 * - Wird der else-Block ausgeführt, nachdem der letzte
 *   Pokéball geworfen wurde?
 *
 * - Warum werden nicht automatisch alle Pokébälle geworfen?
 *
 * - Was passiert, wenn du pokeBaelle-- außerhalb
 *   der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. SCHWESTER JOY – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Schwester Joy hat keine Lust mehr, jedes Pokémon
 * persönlich zu untersuchen.
 *
 * Deshalb soll dein Programm den Gesundheitszustand
 * eines Pokémon automatisch bewerten.
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Folgende Regeln gelten bei maximal 100 Lebenspunkten:
 *
 * Lebenspunkte kleiner als 0 oder größer als maximaleKP:
 *
 *    "Ungültige Lebenspunkte!"
 *    "Hat Team Rocket wieder Cheat-Codes benutzt?"
 *
 * Lebenspunkte genau 0:
 *
 *    "Dein Pokémon ist kampfunfähig."
 *    "Pikachu.exe reagiert nicht mehr."
 *
 * Lebenspunkte kleiner als 25:
 *
 *    "Kritischer Zustand! Ab ins Pokémon-Center!"
 *
 * Lebenspunkte kleiner als 50:
 *
 *    "Dein Pokémon sieht aus wie ein Entwickler ohne Kaffee."
 *
 * Lebenspunkte kleiner als 80:
 *
 *    "Leicht angeschlagen. Eine Pause wäre sinnvoll."
 *
 * Andernfalls:
 *
 *    "Dein Pokémon ist fit und bereit fürs Abenteuer!"
 *
 * EXPERIMENT:
 *
 * Teste folgende Werte für lebensPunkte:
 *
 * -10, 0, 1, 24, 25, 49, 50, 79, 80, 100, 101
 *
 * Sage vor jedem Programmstart die erwartete Ausgabe voraus.
 *
 * ZUSATZFRAGE:
 *
 * Was passiert, wenn du die Prüfung auf weniger als
 * 80 Lebenspunkte vor die Prüfung auf weniger als
 * 25 Lebenspunkte setzt?
 *
 * Teste es mit 10 Lebenspunkten.
 *
 * Warum ist die Reihenfolge der Bedingungen wichtig?
 *
 * Schwester Joy möchte keine falschen Diagnosen,
 * nur weil dein else if an der falschen Stelle steht.
 *
 * ------------------------------------------------------------
 * 5. POKÉMON FANGEN – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Ein wildes Relaxo erscheint!
 *
 * Es schläft mitten auf der Straße.
 *
 * Selbst ein Windows-Update ist schneller als dieses Pokémon.
 *
 * Ein Fangversuch ist in unserem Spiel erfolgreich, wenn:
 *
 * - Mindestens ein Pokéball vorhanden ist.
 * - UND das gegnerische Pokémon geschwächt ist.
 * - UND dein eigenes Pokémon mehr als 0 Lebenspunkte besitzt.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Verringere die Anzahl der Pokébälle um 1.
 *
 * - Gib folgende Meldungen aus:
 *
 *   "Relaxo wurde gefangen!"
 *   "Dein Inventar wiegt jetzt gefühlt 500 Kilogramm."
 *
 * Andernfalls:
 *
 *   "Fangversuch nicht möglich!"
 *   "Relaxo schläft einfach weiter."
 *
 * Gib anschließend die Anzahl der Pokébälle aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Pokébälle vorhanden, Gegner geschwächt,
 *    eigenes Pokémon kampffähig.
 *
 * b) Keine Pokébälle vorhanden, Gegner geschwächt,
 *    eigenes Pokémon kampffähig.
 *
 * c) Pokébälle vorhanden, Gegner nicht geschwächt,
 *    eigenes Pokémon kampffähig.
 *
 * d) Pokébälle vorhanden, Gegner geschwächt,
 *    eigenes Pokémon kampfunfähig.
 *
 * e) Keine der Voraussetzungen ist erfüllt.
 *
 * Setze die benötigten Startwerte vor jedem Test neu.
 *
 * Welche Bedingungen müssen gleichzeitig erfüllt sein?
 *
 * ------------------------------------------------------------
 * 6. POKÉMON-CENTER – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Pikachu hat sich mit einem wilden Enton angelegt.
 *
 * Enton weiß selbst nicht, warum es gewonnen hat.
 *
 * Ein Besuch im Pokémon-Center wird empfohlen, wenn:
 *
 * - Das Pokémon weniger als 20 Lebenspunkte besitzt
 * - ODER das Pokémon vergiftet ist
 * - ODER das Pokémon paralysiert ist.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "Bitte sofort zum Pokémon-Center!"
 *    "Schwester Joy hat bereits ein Support-Ticket erstellt."
 *
 * Andernfalls:
 *
 *    "Dein Pokémon benötigt aktuell keine Behandlung."
 *    "Die Reise kann weitergehen."
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * lebensPunkte | istVergiftet | istParalysiert
 * ------------------------------------------------------------
 *     100      |    false     |     false
 *      19      |    false     |     false
 *     100      |    true      |     false
 *     100      |    false     |     true
 *      10      |    true      |     true
 *      20      |    false     |     false
 *
 * Sage jeweils voraus, ob ein Besuch im Pokémon-Center
 * empfohlen wird.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum kann ein Pokémon trotz Vergiftung plötzlich
 *   als gesund eingestuft werden?
 * - Warum wäre diese Variante für unser Spiel ungeeignet?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. PIKACHU IST NICHT PARALYSIERT – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Pikachu möchte Donnerblitz einsetzen.
 *
 * Leider hat es gerade versucht, einen defekten
 * WLAN-Router mit Strom zu versorgen.
 *
 * Wenn Pikachu NICHT paralysiert ist:
 *
 *    "Pikachu setzt Donnerblitz ein!"
 *    "Das WLAN funktioniert wieder!"
 *
 * Andernfalls:
 *
 *    "Pikachu ist paralysiert."
 *    "Bitte starten Sie Ihr Pokémon neu."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend den Wert von istParalysiert aus.
 *
 * EXPERIMENT:
 *
 * Teste istParalysiert mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Pikachu soll Donnerblitz nur einsetzen können,
 * wenn es weder paralysiert noch vergiftet ist.
 *
 * Erweitere deine Bedingung entsprechend.
 *
 * Teste alle vier möglichen Kombinationen.
 *
 * ------------------------------------------------------------
 * 8. POKÉMON-ERKENNUNG – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Professor Eich benötigt einen funktionierenden Pokédex.
 *
 * Der bisherige Pokédex erkennt selbst einen Toaster
 * als legendäres Feuer-Pokémon.
 *
 * Verwende pokemonName und eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Pikachu":
 *
 *    "Typ: Elektro"
 *    "Eine gelbe Maus mit eingebauter Powerbank."
 *
 * Bei "Glumanda":
 *
 *    "Typ: Feuer"
 *    "Nicht für den Einsatz im Serverraum geeignet."
 *
 * Bei "Schiggy":
 *
 *    "Typ: Wasser"
 *    "Zertifizierter Gegner sämtlicher Elektronik."
 *
 * Bei "Bisasam":
 *
 *    "Typ: Pflanze/Gift"
 *    "Ein Blumentopf mit überraschend viel Persönlichkeit."
 *
 * Bei "Relaxo":
 *
 *    "Typ: Normal"
 *    "Befindet sich dauerhaft im Energiesparmodus."
 *
 * Bei "Enton":
 *
 *    "Typ: Wasser"
 *    "CPU-Auslastung: 100 Prozent. Ursache unbekannt."
 *
 * Bei "Karpador":
 *
 *    "Typ: Wasser"
 *    "Verfügbare Fähigkeiten: Platscher und Selbstvertrauen."
 *
 * Bei "Mewtu":
 *
 *    "Typ: Psycho"
 *    "Kann deinen Quellcode allein durch Gedanken kritisieren."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Pokémon not found!"
 *    "Professor Eich hat vergessen, die Datenbank zu aktualisieren."
 *
 * EXPERIMENT:
 *
 * Teste alle Pokémon sowie folgende Werte:
 *
 * "pikachu"
 * "PIKACHU"
 * "Pikachu "
 * "Godzilla"
 * "Toaster"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Pikachu " nicht erkannt?
 * - Was passiert, wenn du equalsIgnoreCase() verwendest?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER TAG MIT ASH
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Ash hat sich verlaufen.
 *
 * Team Rocket verfolgt ihn.
 * Pikachu ist erschöpft.
 * Sein Rucksack ist leer.
 *
 * Also eigentlich ein ganz normaler Dienstag.
 *
 * Setze folgende Werte:
 *
 * lebensPunkte      = 10
 * pokeBaelle        = 0
 * hunger            = 95
 * teamRocketInSicht = true
 * hatFahrrad        = false
 *
 * Programmiere fünf unabhängige if-Anweisungen.
 *
 * Wenn das Pokémon weniger als 20 Lebenspunkte besitzt:
 *
 *    "Pikachu benötigt dringend eine Pause."
 *
 * Wenn keine Pokébälle vorhanden sind:
 *
 *    "Bitte Pokéball-DLC herunterladen."
 *
 * Wenn der Hunger größer als 80 ist:
 *
 *    "Ash benötigt dringend ein belegtes Brötchen."
 *
 * Wenn Team Rocket in Sicht ist:
 *
 *    "Jessie und James haben das nächste Meeting angesetzt."
 *
 * Wenn kein Fahrrad vorhanden ist:
 *
 *    "Misty erinnert sich an ihr zerstörtes Fahrrad."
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
 *   Probleme angezeigt werden sollen?
 *
 * - Was passiert, wenn du die Reihenfolge veränderst?
 *
 * Teste anschließend eigene Kombinationen.
 *
 * ------------------------------------------------------------
 * 10. POKÉMON-ENTWICKLUNG – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Glumanda hat einen Kampf gewonnen und erhält
 * ein Level dazu.
 *
 * Professor Eich hat allerdings vergessen,
 * wie Präfix und Postfix funktionieren.
 *
 * Setze level auf 15.
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(level++);
 * System.out.println(++level);
 * System.out.println(level);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * EXPERIMENT:
 *
 * Setze level erneut auf 15 und untersuche:
 *
 * if (level++ >= 16) {
 *     System.out.println("Glumanda entwickelt sich!");
 * } else {
 *     System.out.println("Entwicklung noch nicht möglich.");
 * }
 *
 * Gib anschließend level aus.
 *
 * Setze level erneut auf 15 und ersetze level++
 * durch ++level.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist das endgültige Level unterschiedlich?
 *
 * Teste anschließend beide Varianten mit:
 *
 * level = 14
 * level = 15
 * level = 16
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
 * - Warum besitzt der Trainer plötzlich -1 Heiltränke?
 * - Warum wird der Wert verändert, obwohl die
 *   Bedingung false ergibt?
 *
 * Programmiere eine bessere Variante, bei der ein
 * Heiltrank nur dann abgezogen wird, wenn einer vorhanden ist.
 *
 * Professor Eich möchte keine negativen Gegenstände
 * mehr in seinem Inventarsystem.
 *
 * ------------------------------------------------------------
 * 11. BONUS – DER POKÉMON-SUPERMARKT
 * ------------------------------------------------------------
 *
 * Willkommen im Pokémon-Supermarkt!
 *
 * Das Sortiment:
 *
 * Pokéball:     200 Pokédollar
 * Heiltrank:    300 Pokédollar
 * Superball:    600 Pokédollar
 * Meisterball:  9999 Pokédollar
 *
 * Der Verkäufer akzeptiert leider keine Erfahrungspunkte,
 * keine Orden und auch keine selbst programmierten NFTs.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt = "Pokéball"
 * preis   = 0
 *
 * Verwende eine if-else-if-else-Verzweigung, um anhand
 * des Produktnamens den passenden Preis zu ermitteln.
 *
 * Bei einem unbekannten Produkt:
 *
 * - Setze preis auf 0.
 * - Gib folgende Meldung aus:
 *
 *   "Dieses Produkt existiert nicht."
 *   "Bitte versuchen Sie es nicht mit einem Laserschwert."
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Pokédollar vorhanden sind:
 *
 * - Ziehe den Preis von pokedollar ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn ein Pokéball gekauft wurde, erhöhe pokeBaelle um 1.
 *
 * - Wenn ein Heiltrank gekauft wurde, erhöhe heilTraenke um 1.
 *
 * Andernfalls:
 *
 *   "Kauf nicht möglich!"
 *   "Team Rocket bietet leider keine Ratenzahlung an."
 *
 * Gib anschließend das verbleibende Geld,
 * die Pokébälle und die Heiltränke aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Pokéball kaufen mit 1500 Pokédollar.
 *
 * b) Heiltrank kaufen mit genau 300 Pokédollar.
 *
 * c) Meisterball kaufen mit 500 Pokédollar.
 *
 * d) Superball kaufen mit 600 Pokédollar.
 *
 * e) Unbekanntes Produkt kaufen mit 99999 Pokédollar.
 *
 * f) Pokéball kaufen mit 0 Pokédollar.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DIE POKÉMON-LIGA
 * ------------------------------------------------------------
 *
 * Nach zahlreichen Kämpfen, 500 Begegnungen mit Team Rocket
 * und ungefähr 9000 besiegten Karpador steht Ash endlich
 * vor der Pokémon-Liga.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * pokemonImTeam      = 6
 * kampfBereit        = true
 * ligaTicket         = true
 * hatSonderEinladung = false
 *
 * Die Pokémon-Liga darf in unserer Simulation betreten
 * werden, wenn:
 *
 * - Das Pokémon mindestens Level 50 besitzt
 * - UND mindestens 3 Pokémon im Team sind
 * - UND der Trainer kampfbereit ist
 * - UND das Pokémon mehr als 0 Lebenspunkte besitzt
 * - UND das Pokémon NICHT vergiftet ist
 * - UND das Pokémon NICHT paralysiert ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Trainer besitzt mindestens 8 Orden
 *     UND ein Liga-Ticket.
 *
 *   - Der Trainer besitzt eine Sondereinladung.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren
 * und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 *    "ZUGRIFF ERLAUBT!"
 *    "Willkommen in der Pokémon-Liga!"
 *    "Der Endboss hat bereits seine Cutscene gestartet."
 *
 * Andernfalls:
 *
 *    "ACCESS DENIED!"
 *    "Bitte sammle weitere Erfahrungspunkte."
 *    "Professor Eich ist nicht sauer, nur enttäuscht."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Der Trainer darf die Pokémon-Liga betreten.
 *
 * b) Der Trainer darf trotz 8 Orden nicht teilnehmen.
 *
 * c) Der Trainer darf ohne Orden teilnehmen,
 *    weil er eine Sondereinladung besitzt.
 *
 * d) Der Trainer scheitert trotz Level 100.
 *
 * e) Der Trainer scheitert, weil nur zwei Pokémon
 *    im Team sind.
 *
 * f) Der Trainer scheitert wegen einer Vergiftung.
 *
 * g) Der Trainer darf mit genau Level 50,
 *    genau 3 Pokémon und genau 8 Orden teilnehmen.
 *
 * Entferne anschließend testweise die Klammern
 * um die Bedingung mit der Sondereinladung.
 *
 * Setze kampfBereit auf false und
 * hatSonderEinladung auf true.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Kann die Sondereinladung plötzlich alle anderen
 *   Voraussetzungen umgehen?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. GEHEIMER ENDBOSS – TEAM ROCKET HACKT DEN POKÉDEX
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Pokémon-Trainer!
 *
 * Team Rocket hat versucht, ein Software-Update
 * für sämtliche Pokédexe zu veröffentlichen.
 *
 * Mauzi ist inzwischen leitender Softwarearchitekt.
 * Jessie übernimmt das Projektmanagement.
 * James ist für die Qualitätssicherung verantwortlich.
 *
 * Das erklärt einiges.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * bugs              = 42
 * testsBestanden    = false
 * istFreitag        = true
 * uhrzeit           = 16
 * mauziHatAdmin     = true
 *
 * Ein Software-Update darf veröffentlicht werden, wenn:
 *
 * - Keine Bugs vorhanden sind
 * - UND alle Tests bestanden wurden
 * - UND Mauzi KEINE Administratorrechte besitzt
 * - UND es NICHT Freitag ab 16 Uhr ist.
 *
 * Wenn das Update veröffentlicht werden darf:
 *
 *    "Deployment erfolgreich!"
 *    "Der Pokédex funktioniert tatsächlich!"
 *    "Professor Eich vergibt 100 Erfahrungspunkte."
 *
 * Andernfalls:
 *
 *    "Deployment verweigert!"
 *    "Team Rocket schießt mal wieder in den Ofen!"
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Freitag, 15 Uhr, keine Bugs, Tests bestanden,
 *    Mauzi hat keine Administratorrechte.
 *
 * b) Freitag, 16 Uhr, keine Bugs, Tests bestanden,
 *    Mauzi hat keine Administratorrechte.
 *
 * c) Montag, 16 Uhr, keine Bugs, Tests bestanden,
 *    Mauzi hat keine Administratorrechte.
 *
 * d) Montag, 10 Uhr, ein Bug, Tests bestanden,
 *    Mauzi hat keine Administratorrechte.
 *
 * e) Montag, 10 Uhr, keine Bugs, Tests bestanden,
 *    Mauzi besitzt Administratorrechte.
 *
 * f) Montag, 10 Uhr, keine Bugs, Tests nicht bestanden,
 *    Mauzi hat keine Administratorrechte.
 *
 * Überlege, wie du das logische NICHT auf eine
 * zusammengesetzte Bedingung anwenden kannst.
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
 * - Relaxo darf nicht auf dem Server schlafen.
 * - Mauzi bekommt keine Administratorrechte.
 * - Enton darf nicht die Dokumentation schreiben.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 10000 Erfahrungspunkte
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 50 Pokébälle
 * + 20 Sonderbonbons
 * + 10000 Pokédollar
 * + 1 Meisterball
 * + 1 funktionierender Pokédex
 * + 0 NullPointerExceptions
 *
 * Dein neuer legendärer Titel:
 *
 *              "Pokémon Java Master"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "I Choose You, Boolean!"
 * Erste Bedingung erfolgreich programmiert.
 *
 * "Gotta Catch All Exceptions!"
 * Alle ungültigen Werte erkannt.
 *
 * "It's Super Effective!"
 * Logische Operatoren erfolgreich kombiniert.
 *
 * "Pikachu Used Debugging!"
 * Einen eigenen Programmierfehler gefunden.
 *
 * "The Legendary Else"
 * Sämtliche Verzweigungen korrekt programmiert.
 *
 * "Critical Hit: NullPointer"
 * Einen Fehler gefunden, bevor Professor Eich ihn bemerkt.
 *
 * "Masterball of Logic"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * "Team Rocket Used Git Push --force"
 * Das gesamte Projekt musste wiederhergestellt werden.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - 1000 Karpador trainieren.
 * - Relaxo aus dem Serverraum bewegen.
 * - Enton den Unterschied zwischen = und == erklären.
 * - Mauzis Legacy-Code dokumentieren.
 * - Professor Eich erklären, warum Java nicht JavaScript ist.
 *
 * Ash:
 * "Ich will der Allerbeste sein!"
 *
 * Professor Eich:
 * "Dann lern endlich Bedingungen!"
 *
 * Pikachu:
 * "Pika Pika!"
 *
 * Compiler:
 * "BUILD SUCCESSFUL!"
 *
 * ============================================================
 * MÖGE DIE JVM MIT EUCH SEIN!
 * ============================================================
 */
}
