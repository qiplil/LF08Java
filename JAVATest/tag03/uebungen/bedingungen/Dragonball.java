package tag03.uebungen.bedingungen;

public class Dragonball {
    /*
 * ============================================================
 * AUFGABE: DRAGON BALL Z – IT'S OVER 9000 EXCEPTIONS!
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
 * Willkommen bei der Capsule Corporation!
 *
 * Bulma hat beschlossen, sämtliche Kampfscanner,
 * Trainingsgeräte und Dragonball-Radare auf Java umzustellen.
 *
 * Leider wurde Vegeta mit der Softwareentwicklung beauftragt.
 *
 * Seitdem gibt es einige kleinere Probleme:
 *
 * - Jeder Kampfscanner zeigt grundsätzlich 9001 an.
 * - Son Goku hat sämtliche Vorräte der Kantine gegessen.
 * - Krillin besitzt eine automatische Game-Over-Funktion.
 * - Piccolo meditiert während der Scrum-Meetings.
 * - Freezer hat die Personalabteilung übernommen.
 * - Majin Boo hat den Server in Schokolade verwandelt.
 * - Vegeta weigert sich, die Java-Dokumentation zu lesen.
 *
 * Vegeta:
 *
 * "ICH BIN DER PRINZ ALLER SAIYAJINS!
 *  ICH BRAUCHE KEINE UNIT-TESTS!"
 *
 * Bulma:
 *
 * "Du hast ein Semikolon vergessen."
 *
 * Deine Aufgabe ist es, die Software der Capsule Corporation
 * zu reparieren und ein eigenes Dragonball-Abenteuer
 * zu programmieren.
 *
 * Alle Regeln sind frei erfundene Spielregeln.
 *
 * ------------------------------------------------------------
 * 1. ERSTELLE DEINEN Z-KÄMPFER
 * ------------------------------------------------------------
 *
 * Erstelle eine Klasse namens DragonballAbenteuer
 * mit einer main-Methode.
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * kaempferName        = "Son Goku"
 * rasse               = "Saiyajin"
 * transformation      = "Normal"
 * lebensPunkte        = 100
 * kiEnergie           = 80
 * kampfKraft          = 9000
 * gegnerKampfKraft    = 8500
 * trainingsLevel      = 15
 * erfahrungsPunkte    = 950
 * hunger              = 95
 * magischeBohnen      = 3
 * ramenSchuesseln     = 10
 * dragonballs         = 4
 * zeni                = 5000
 * schwerkraft         = 10.5
 *
 * istSaiyajin         = true
 * istVerletzt         = false
 * istBewusstlos       = false
 * istWu etend         = false
 * kannFliegen         = true
 * hatSchwanz          = false
 * vollmond            = false
 * vegetaDabei         = true
 * krillinDabei        = true
 * bulmaDabei          = true
 * freezaInSicht       = false
 * wlanVerfuegbar      = false
 *
 * ACHTUNG:
 *
 * Die Variable "istWu etend" enthält absichtlich
 * einen Fehler im Variablennamen.
 *
 * Finde und korrigiere ihn, bevor du weitermachst.
 *
 * Verwende anschließend den Namen istWuetend.
 *
 * Gib den Namen, die Rasse, die Kampfkraft,
 * die Lebenspunkte und die Ki-Energie aus.
 *
 * ZUSATZFRAGEN:
 *
 * - Welche Datentypen benötigst du?
 * - Warum eignet sich boolean für kannFliegen?
 * - Warum benötigt schwerkraft einen anderen Datentyp
 *   als dragonballs?
 *
 * ------------------------------------------------------------
 * 2. DER KAMPFKRAFT-SCANNER – EINFACHES IF
 * ------------------------------------------------------------
 *
 * Bulma hat einen neuen Kampfscanner entwickelt.
 *
 * Vegeta möchte unbedingt wissen, ob Son Goku
 * stärker geworden ist.
 *
 * Programmiere vier unabhängige if-Anweisungen.
 *
 * a) Wenn die Kampfkraft größer als 9000 ist:
 *
 *    "IT'S OVER 9000!"
 *    "Vegeta zerstört einen weiteren Kampfscanner."
 *
 * b) Wenn die Ki-Energie kleiner als 20 ist:
 *
 *    "WARNUNG: Ki-Akku fast leer!"
 *    "Bitte schließen Sie Ihren Saiyajin an USB-C an."
 *
 * c) Wenn der Hunger größer als 80 ist:
 *
 *    "Son Goku benötigt dringend Nahrung!"
 *    "Die Kantine bereitet ihre Insolvenz vor."
 *
 * d) Wenn Freezer in Sicht ist:
 *
 *    "FREEZER ERKANNT!"
 *    "Bitte keine spontanen Planeten-Updates durchführen."
 *
 * Gib anschließend außerhalb der if-Blöcke aus:
 *
 *    "Kampfscan abgeschlossen."
 *
 * EXPERIMENT:
 *
 * Setze folgende Werte:
 *
 * kampfKraft    = 9001
 * kiEnergie     = 10
 * hunger        = 100
 * freezaInSicht = true
 *
 * Überlege vor dem Programmstart:
 *
 * - Welche Meldungen erscheinen?
 * - Können alle vier if-Blöcke ausgeführt werden?
 * - Welche Meldung erscheint immer?
 *
 * Teste anschließend folgende Grenzwerte:
 *
 * kampfKraft = 8999, 9000, 9001
 * kiEnergie  = 19, 20, 21
 * hunger     = 79, 80, 81
 *
 * Verändere die Werte selbstständig so,
 * dass keine Warnung ausgegeben wird.
 *
 * ------------------------------------------------------------
 * 3. SON GOKU UND DIE KANTINE – IF-ELSE
 * ------------------------------------------------------------
 *
 * Son Goku betritt die Kantine der Capsule Corporation.
 *
 * Der Koch beginnt sofort zu weinen.
 *
 * Programmiere eine if-else-Verzweigung.
 *
 * Wenn mindestens eine Schüssel Ramen vorhanden ist:
 *
 * - Verringere ramenSchuesseln um 1.
 * - Gib die verbleibende Anzahl aus.
 *
 *    "Ramen erfolgreich gegessen!"
 *    "Son Goku: Das war eine gute Vorspeise."
 *
 * Andernfalls:
 *
 *    "ERROR 404: Ramen not found!"
 *    "Son Goku betrachtet bereits die Speisekarte als Nahrung."
 *
 * EXPERIMENT:
 *
 * Teste folgende Startwerte:
 *
 * ramenSchuesseln = 100
 * ramenSchuesseln = 10
 * ramenSchuesseln = 1
 * ramenSchuesseln = 0
 *
 * Beantworte folgende Fragen:
 *
 * - Warum sollte ramenSchuesseln-- innerhalb
 *   des if-Blocks stehen?
 *
 * - Was passiert bei genau einer Schüssel?
 *
 * - Wird der else-Block ausgeführt, nachdem
 *   die letzte Schüssel gegessen wurde?
 *
 * - Warum isst Son Goku nicht automatisch alle Schüsseln?
 *
 * - Was passiert, wenn du ramenSchuesseln--
 *   außerhalb der Verzweigung platzierst?
 *
 * Teste deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 4. DER KÄMPFER-STATUS – IF-ELSE-IF
 * ------------------------------------------------------------
 *
 * Bulma möchte automatisch feststellen,
 * in welchem Zustand sich ein Kämpfer befindet.
 *
 * Vegetas bisherige Bewertung:
 *
 * "Alle außer mir sind schwach."
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Lebenspunkte kleiner als 0 oder größer als 100:
 *
 *    "Ungültiger Lebenspunktestand!"
 *    "Hat Bulma wieder Cheat-Codes aktiviert?"
 *
 * Lebenspunkte genau 0:
 *
 *    "GAME OVER!"
 *    "Bitte kontaktieren Sie die Dragonball-Abteilung."
 *
 * Lebenspunkte kleiner als 25:
 *
 *    "Kritischer Zustand!"
 *    "Selbst Yamchu macht sich Sorgen."
 *
 * Lebenspunkte kleiner als 50:
 *
 *    "Kämpfer stark angeschlagen."
 *    "Eine magische Bohne wäre jetzt praktisch."
 *
 * Lebenspunkte kleiner als 80:
 *
 *    "Kämpfer leicht verletzt."
 *    "Vegeta bezeichnet das als Aufwärmtraining."
 *
 * Lebenspunkte kleiner als 100:
 *
 *    "Kämpfer ist einsatzbereit!"
 *    "Son Goku sucht bereits einen stärkeren Gegner."
 *
 * Andernfalls:
 *
 *    "PERFEKTER ZUSTAND!"
 *    "Der nächste Trainingskampf kann beginnen."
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
 * 5. SUPER-SAIYAJIN – LOGISCHES UND (&&)
 * ------------------------------------------------------------
 *
 * Son Goku möchte sich in einen Super-Saiyajin verwandeln.
 *
 * Vegeta behauptet, dass er es schneller kann.
 *
 * Beide schreien seit drei Folgen.
 *
 * Die Transformation ist in unserer Spielsimulation
 * möglich, wenn:
 *
 * - Der Kämpfer ein Saiyajin ist.
 * - UND mindestens 50 Ki-Energie besitzt.
 * - UND mindestens 9000 Kampfkraft besitzt.
 * - UND wütend ist.
 * - UND nicht bewusstlos ist.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze transformation auf "Super-Saiyajin".
 * - Ziehe 50 Ki-Energie ab.
 * - Multipliziere kampfKraft mit 50.
 *
 *    "SUPER-SAIYAJIN FREIGESCHALTET!"
 *    "Haare.exe wurde erfolgreich aktualisiert."
 *    "Vegeta hat die Chatgruppe verlassen."
 *
 * Andernfalls:
 *
 *    "Transformation fehlgeschlagen!"
 *    "Deine Haare bleiben in der Standardkonfiguration."
 *
 * Gib anschließend die Transformation, die Ki-Energie
 * und die aktuelle Kampfkraft aus.
 *
 * EXPERIMENT:
 *
 * Teste folgende Situationen:
 *
 * a) Alle Voraussetzungen sind erfüllt.
 * b) Der Kämpfer ist kein Saiyajin.
 * c) Der Kämpfer besitzt genau 49 Ki-Energie.
 * d) Der Kämpfer besitzt genau 50 Ki-Energie.
 * e) Die Kampfkraft beträgt 8999.
 * f) Die Kampfkraft beträgt genau 9000.
 * g) Der Kämpfer ist nicht wütend.
 * h) Der Kämpfer ist bewusstlos.
 *
 * Setze vor jedem Experiment die benötigten Werte neu.
 *
 * - Warum reicht eine einzige wahre Bedingung nicht aus?
 * - Wann wird die Ki-Energie abgezogen?
 * - Was passiert mit der Kampfkraft?
 *
 * ------------------------------------------------------------
 * 6. DER Z-KÄMPFER-ALARM – LOGISCHES ODER (||)
 * ------------------------------------------------------------
 *
 * Bulma benötigt ein automatisches Warnsystem.
 *
 * Das bisherige Warnsystem bestand aus Krillin,
 * der regelmäßig "OH NEIN!" gerufen hat.
 *
 * Ein Alarm soll ausgelöst werden, wenn:
 *
 * - Freezer in Sicht ist
 * - ODER der Gegner mehr als 10000 Kampfkraft besitzt
 * - ODER der Kämpfer weniger als 20 Lebenspunkte besitzt
 * - ODER der Kämpfer bewusstlos ist.
 *
 * Wenn mindestens eine Bedingung erfüllt ist:
 *
 *    "Z-KÄMPFER-ALARM!"
 *    "Bitte bewahren Sie professionelle Saiyajin-Panik."
 *    "Krillin sucht bereits die Dragonballs."
 *
 * Andernfalls:
 *
 *    "Keine unmittelbare Gefahr erkannt."
 *    "Das ist für Dragon Ball äußerst verdächtig."
 *
 * EXPERIMENT:
 *
 * Freezer | Gegner-Kraft | Lebenspunkte | Bewusstlos
 * ------------------------------------------------------------
 * false   |     1000     |     100      | false
 * true    |     1000     |     100      | false
 * false   |    10001     |     100      | false
 * false   |     1000     |      19      | false
 * false   |     1000     |     100      | true
 * true    |    50000     |       5      | true
 * false   |    10000     |      20      | false
 *
 * Sage jeweils voraus, ob ein Alarm ausgelöst wird.
 *
 * Tausche anschließend alle ODER-Operatoren gegen
 * UND-Operatoren aus.
 *
 * - Welche Ergebnisse ändern sich?
 * - Warum löst Freezer allein plötzlich keinen Alarm aus?
 * - Warum wäre dieses Warnsystem im Spiel ungeeignet?
 *
 * Stelle anschließend die ursprünglichen Operatoren wieder her.
 *
 * ------------------------------------------------------------
 * 7. KRILLIN UND DIE MAGISCHE BOHNE – LOGISCHES NICHT (!)
 * ------------------------------------------------------------
 *
 * Krillin möchte am nächsten Trainingskampf teilnehmen.
 *
 * Seine Krankenversicherung hat bereits gekündigt.
 *
 * Wenn Krillin NICHT bewusstlos ist:
 *
 *    "Krillin ist einsatzbereit!"
 *    "Achievement unlocked: Noch am Leben."
 *
 * Andernfalls:
 *
 *    "Krillin.exe reagiert nicht."
 *    "Bitte warten Sie auf Shenlong."
 *
 * Verwende den logischen NICHT-Operator.
 *
 * Gib anschließend istBewusstlos aus.
 *
 * EXPERIMENT:
 *
 * Teste istBewusstlos mit true und false.
 *
 * - Welche Meldung erscheint jeweils?
 * - Verändert das Ausrufezeichen den gespeicherten Wert?
 * - Was passiert, wenn du das Ausrufezeichen entfernst?
 *
 * ZUSATZAUFGABE:
 *
 * Eine magische Bohne darf in unserer Simulation
 * verwendet werden, wenn:
 *
 * - Der Kämpfer NICHT bewusstlos ist
 * - UND mindestens eine magische Bohne vorhanden ist
 * - UND die Lebenspunkte kleiner als 100 sind.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Verringere magischeBohnen um 1.
 * - Setze lebensPunkte auf 100.
 * - Setze kiEnergie auf 100.
 * - Setze istVerletzt auf false.
 *
 *    "MAGISCHE BOHNE VERWENDET!"
 *    "Kämpfer wurde auf Werkseinstellungen zurückgesetzt."
 *
 * Andernfalls:
 *
 *    "Magische Bohne kann nicht verwendet werden."
 *    "Bitte lesen Sie die Packungsbeilage."
 *
 * Teste mindestens fünf unterschiedliche Kombinationen.
 *
 * Stelle sicher, dass keine negative Anzahl
 * magischer Bohnen entstehen kann.
 *
 * ------------------------------------------------------------
 * 8. DAS DRAGONBALL-LEXIKON – STRINGS MIT EQUALS()
 * ------------------------------------------------------------
 *
 * Bulma möchte eine Datenbank aller Z-Kämpfer erstellen.
 *
 * Die bisherige Software hat Piccolo als Brokkoli erkannt.
 *
 * Erstelle folgende zusätzliche Variable:
 *
 * charakter = "Vegeta"
 *
 * Verwende eine if-else-if-else-Verzweigung.
 *
 * Vergleiche den Inhalt der Variable mit equals().
 *
 * Bei "Son Goku":
 *
 *    "Rasse: Saiyajin"
 *    "Spezialfähigkeit: Unendlicher Hunger."
 *    "Betrachtet jeden Endboss als Trainingspartner."
 *
 * Bei "Vegeta":
 *
 *    "Rasse: Saiyajin"
 *    "Beruf: Prinz aller Saiyajins."
 *    "Akzeptiert keine Code Reviews von Son Goku."
 *
 * Bei "Krillin":
 *
 *    "Rasse: Mensch"
 *    "Spezialfähigkeit: Dragonball-Kundentreueprogramm."
 *    "Besitzt ein lebenslanges Wiederbelebungs-Abonnement."
 *
 * Bei "Piccolo":
 *
 *    "Rasse: Namekianer"
 *    "Spezialfähigkeit: Meditation."
 *    "Hat seit 47 Meetings kein einziges Wort gesagt."
 *
 * Bei "Bulma":
 *
 *    "Rasse: Mensch"
 *    "Beruf: Senior Software Engineer."
 *    "Einzige Person, die tatsächlich die Dokumentation liest."
 *
 * Bei "Freezer":
 *
 *    "Rasse: Außerirdischer"
 *    "Beruf: Geschäftsführer von Freezer Enterprise."
 *    "Besitzt eine sehr aggressive Expansionsstrategie."
 *
 * Bei "Cell":
 *
 *    "Rasse: Bio-Android"
 *    "Spezialfähigkeit: Perfektion."
 *    "Behauptet, sein Quellcode benötige keine Tests."
 *
 * Bei "Majin Boo":
 *
 *    "Rasse: Magisches Wesen"
 *    "Spezialfähigkeit: Schokolade."
 *    "Hat bereits drei Tastaturen gegessen."
 *
 * Bei "Beerus":
 *
 *    "Beruf: Gott der Zerstörung."
 *    "Bewertet Restaurants mit sehr endgültigen Konsequenzen."
 *
 * Bei "Whis":
 *
 *    "Beruf: Engel und Senior-Trainer."
 *    "Kann Fehler rückgängig machen, ohne Git zu verwenden."
 *
 * Bei "Yamchu":
 *
 *    "Rasse: Mensch"
 *    "Status: Respawn wird vorbereitet."
 *
 * Bei "Shenlong":
 *
 *    "Kategorie: Legendärer Drache."
 *    "Bearbeitet Support-Tickets in Form von Wünschen."
 *
 * Bei allen anderen Eingaben:
 *
 *    "ERROR 404: Kämpfer not found!"
 *    "Bitte aktualisieren Sie Ihre Dragonball-Datenbank."
 *
 * EXPERIMENT:
 *
 * Teste alle Charaktere sowie folgende Werte:
 *
 * "vegeta"
 * "VEGETA"
 * "Vegeta "
 * "Pikachu"
 * "Harry Potter"
 * "Godzilla"
 * "Kartoffel"
 * ""
 *
 * - Warum werden manche Eingaben nicht erkannt?
 * - Welche Rolle spielt die Groß- und Kleinschreibung?
 * - Warum wird "Vegeta " nicht erkannt?
 * - Was passiert bei equalsIgnoreCase()?
 * - Warum sollten Strings nicht mit == verglichen werden?
 *
 * ------------------------------------------------------------
 * 9. EIN GANZ NORMALER MONTAG BEI CAPSULE CORP
 *    MEHRERE UNABHÄNGIGE IF-ANWEISUNGEN
 * ------------------------------------------------------------
 *
 * Es ist Montagmorgen, 08:01 Uhr.
 *
 * Son Goku hat sämtliche Ramen gegessen.
 * Vegeta hat die Trainingskammer beschädigt.
 * Krillin liegt bewusstlos auf dem Boden.
 * Freezer steht vor dem Gebäude.
 * Das WLAN funktioniert nicht.
 *
 * Bulma überlegt, die Capsule Corporation zu verkaufen.
 *
 * Setze folgende Werte:
 *
 * lebensPunkte    = 10
 * kiEnergie       = 5
 * hunger          = 100
 * ramenSchuesseln = 0
 * magischeBohnen  = 0
 * istBewusstlos   = true
 * freezaInSicht   = true
 * wlanVerfuegbar  = false
 * gegnerKampfKraft = 100000
 *
 * Programmiere neun unabhängige if-Anweisungen.
 *
 * Wenn weniger als 20 Lebenspunkte vorhanden sind:
 *
 *    "Kämpfer benötigt dringend Heilung."
 *
 * Wenn weniger als 10 Ki-Energie vorhanden ist:
 *
 *    "Saiyajin befindet sich im Energiesparmodus."
 *
 * Wenn der Hunger größer als 90 ist:
 *
 *    "Son Goku betrachtet den Kühlschrank als Endgegner."
 *
 * Wenn keine Ramen vorhanden sind:
 *
 *    "Kantine.exe wurde unerwartet beendet."
 *
 * Wenn keine magischen Bohnen vorhanden sind:
 *
 *    "Heilungs-DLC nicht verfügbar."
 *
 * Wenn der Kämpfer bewusstlos ist:
 *
 *    "Kämpfer benötigt einen Neustart."
 *
 * Wenn Freezer in Sicht ist:
 *
 *    "Unangekündigter Endboss erkannt."
 *
 * Wenn kein WLAN verfügbar ist:
 *
 *    "Stack Overflow nicht erreichbar!"
 *    "Selbst Ultra Instinct kann dieses Problem nicht lösen."
 *
 * Wenn der Gegner mehr als 9000 Kampfkraft besitzt:
 *
 *    "Vegeta benötigt einen neuen Kampfscanner."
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
 * 10. IT'S OVER 9000 – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Son Goku und Vegeta trainieren gemeinsam.
 *
 * Beide erhalten einen zusätzlichen Kampfkraftpunkt.
 *
 * Allerdings verwenden sie unterschiedliche Operatoren.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * gokuKampfKraft   = 9000
 * vegetaKampfKraft = 9000
 *
 * Untersuche folgende Anweisungen:
 *
 * System.out.println(gokuKampfKraft++);
 * System.out.println(++vegetaKampfKraft);
 *
 * System.out.println(gokuKampfKraft);
 * System.out.println(vegetaKampfKraft);
 *
 * Schreibe deine erwarteten Ausgaben zuerst als Kommentare
 * neben die jeweiligen Anweisungen.
 *
 * Starte erst danach das Programm.
 *
 * - Warum unterscheiden sich die ersten Ausgaben?
 * - Warum ist die endgültige Kampfkraft identisch?
 * - Hat Vegeta tatsächlich besser trainiert?
 *
 * EXPERIMENT:
 *
 * Setze kampfKraft auf 9000 und untersuche:
 *
 * if (kampfKraft++ > 9000) {
 *     System.out.println("IT'S OVER 9000!");
 * } else {
 *     System.out.println("Vegeta bleibt entspannt.");
 * }
 *
 * Gib anschließend kampfKraft aus.
 *
 * Setze kampfKraft erneut auf 9000 und ersetze
 * kampfKraft++ durch ++kampfKraft.
 *
 * - Welcher Block wird jeweils ausgeführt?
 * - Warum unterscheiden sich die Meldungen?
 * - Ist die endgültige Kampfkraft gleich?
 *
 * Teste anschließend beide Varianten mit:
 *
 * kampfKraft = 8999
 * kampfKraft = 9000
 * kampfKraft = 9001
 *
 * ZUSATZEXPERIMENT:
 *
 * Setze magischeBohnen auf 0 und untersuche:
 *
 * if (magischeBohnen-- > 0) {
 *     System.out.println("Magische Bohne verwendet!");
 * } else {
 *     System.out.println("Keine magischen Bohnen vorhanden!");
 * }
 *
 * Gib anschließend magischeBohnen aus.
 *
 * - Warum besitzt Son Goku plötzlich -1 magische Bohnen?
 * - Warum wird der Wert verändert, obwohl die
 *   Bedingung false ergibt?
 *
 * Programmiere eine bessere Variante, bei der eine
 * magische Bohne nur abgezogen wird, wenn eine vorhanden ist.
 *
 * Selbst Shenlong kann keine negativen Bohnen essen.
 *
 * ------------------------------------------------------------
 * 11. BONUS – DER CAPSULE-CORP-SHOP
 * ------------------------------------------------------------
 *
 * Bulma hat einen Online-Shop eröffnet.
 *
 * Vegeta hat das Frontend entwickelt.
 *
 * Jeder Button trägt die Beschriftung:
 *
 * "ICH BIN DER PRINZ ALLER SAIYAJINS!"
 *
 * Das Sortiment:
 *
 * Ramen:                     100 Zeni
 * Magische Bohne:            500 Zeni
 * Kampfscanner:             1000 Zeni
 * Saiyajin-Rüstung:          2500 Zeni
 * Dragonball-Radar:          3000 Zeni
 * Trainingsanzug:            1500 Zeni
 * Schwerkraftkammer:        10000 Zeni
 * Zeitmaschine:            999999 Zeni
 * Vegetas Stolz:         Unbezahlbar
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * produkt                = "Magische Bohne"
 * preis                  = 0
 * hatKampfScanner        = false
 * hatRuestung            = false
 * hatDragonballRadar     = false
 * hatTrainingsanzug      = false
 * hatSchwerkraftkammer   = false
 * hatZeitmaschine        = false
 *
 * Verwende eine if-else-if-else-Verzweigung, um anhand
 * des Produktnamens den passenden Preis zu ermitteln.
 *
 * Bei "Vegetas Stolz":
 *
 * - Setze preis auf 0.
 *
 *    "Dieses Produkt ist unverkäuflich!"
 *    "Vegeta hat bereits eine Beschwerde eingereicht."
 *
 * Bei einem unbekannten Produkt:
 *
 * - Setze preis auf 0.
 *
 *    "ERROR 404: Produkt not found!"
 *
 * Programmiere anschließend eine weitere Verzweigung.
 *
 * Wenn das Produkt einen Preis größer als 0 besitzt
 * UND genügend Zeni vorhanden sind:
 *
 * - Ziehe den Preis von zeni ab.
 * - Gib eine Kaufbestätigung aus.
 *
 * - Wenn Ramen gekauft wurde,
 *   erhöhe ramenSchuesseln um 1.
 *
 * - Wenn eine magische Bohne gekauft wurde,
 *   erhöhe magischeBohnen um 1.
 *
 * - Wenn ein Kampfscanner gekauft wurde,
 *   setze hatKampfScanner auf true.
 *
 * - Wenn eine Saiyajin-Rüstung gekauft wurde,
 *   setze hatRuestung auf true.
 *
 * - Wenn ein Dragonball-Radar gekauft wurde,
 *   setze hatDragonballRadar auf true.
 *
 * - Wenn ein Trainingsanzug gekauft wurde,
 *   setze hatTrainingsanzug auf true.
 *
 * - Wenn eine Schwerkraftkammer gekauft wurde,
 *   setze hatSchwerkraftkammer auf true.
 *
 * - Wenn eine Zeitmaschine gekauft wurde,
 *   setze hatZeitmaschine auf true.
 *
 * Andernfalls:
 *
 *    "KAUF NICHT MÖGLICH!"
 *    "Bulma akzeptiert keine Kampfkraft als Zahlungsmittel."
 *    "Auch Vegetas Stolz kann nicht in Zahlung gegeben werden."
 *
 * Gib anschließend die verbleibenden Zeni
 * und den aktuellen Inventarbestand aus.
 *
 * EXPERIMENT:
 *
 * a) Magische Bohne kaufen mit 5000 Zeni.
 * b) Ramen kaufen mit genau 100 Zeni.
 * c) Kampfscanner kaufen mit 999 Zeni.
 * d) Dragonball-Radar kaufen mit genau 3000 Zeni.
 * e) Unbekanntes Produkt kaufen mit 99999 Zeni.
 * f) Ramen kaufen mit 0 Zeni.
 * g) Vegetas Stolz kaufen mit 1000000 Zeni.
 * h) Zeitmaschine kaufen mit genau 999999 Zeni.
 *
 * Setze die Startwerte vor jedem Test entsprechend neu.
 *
 * Stelle sicher, dass der Kontostand bei einem
 * gültigen Anfangswert niemals negativ wird.
 *
 * ------------------------------------------------------------
 * 12. BONUS – DIE SCHWERKRAFTKAMMER
 * ------------------------------------------------------------
 *
 * Vegeta möchte in Bulmas Schwerkraftkammer trainieren.
 *
 * Die letzte Trainingssitzung endete mit:
 *
 * - Drei kaputten Trainingsrobotern.
 * - Einer beschädigten Tür.
 * - 47 offenen Support-Tickets.
 * - Einer Rechnung, die Vegeta ignoriert.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * kammerAktiv          = true
 * trainingsRoboter    = 5
 * hatTrainingsTicket  = true
 * trainerDabei        = false
 * trainingsPunkte     = 500
 *
 * Das Training darf in unserer Simulation beginnen, wenn:
 *
 * - Die Kammer aktiv ist
 * - UND der Kämpfer nicht bewusstlos ist
 * - UND mindestens 50 Lebenspunkte besitzt
 * - UND mindestens 30 Ki-Energie besitzt
 * - UND die Schwerkraft zwischen 1 und 100 liegt
 *   (beide Grenzen eingeschlossen)
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Kämpfer besitzt ein Trainings-Ticket
 *     UND mindestens Level 10.
 *
 *   - Ein Trainer ist dabei
 *     UND mindestens ein Trainingsroboter ist vorhanden.
 *
 *   - Der Kämpfer besitzt mindestens 1000 Trainingspunkte.
 *
 * Verwende eine einzige if-else-Verzweigung.
 *
 * Nutze Vergleichsoperatoren, logische Operatoren
 * und passende Klammern.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Erhöhe kampfKraft um 1000.
 * - Erhöhe trainingsLevel um 1.
 * - Ziehe 30 Ki-Energie ab.
 *
 *    "TRAINING GESTARTET!"
 *    "Vegeta schreit bereits seit 20 Minuten."
 *    "Achievement unlocked: Prince of Boolean."
 *
 * Andernfalls:
 *
 *    "TRAINING NICHT MÖGLICH!"
 *    "Bitte kontaktieren Sie Bulmas technischen Support."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass:
 *
 * a) Das Training über das Trainings-Ticket möglich ist.
 *
 * b) Das Training mit einem Trainer möglich ist.
 *
 * c) Das Training über die Trainingspunkte möglich ist.
 *
 * d) Die Schwerkraft genau 100 beträgt.
 *
 * e) Die Schwerkraft 100.1 beträgt.
 *
 * f) Der Kämpfer genau 30 Ki-Energie besitzt.
 *
 * g) Der Kämpfer nur 29 Ki-Energie besitzt.
 *
 * h) Die Kammer deaktiviert ist.
 *
 * i) Alle Voraussetzungen außer der Zugangsberechtigung
 *    erfüllt sind.
 *
 * ZUSATZEXPERIMENT:
 *
 * Entferne testweise die äußeren Klammern,
 * welche die drei Zugangsmöglichkeiten zusammenfassen.
 *
 * Setze kammerAktiv auf false und
 * trainingsPunkte auf 1000.
 *
 * - Was passiert jetzt?
 * - Warum sind die Klammern wichtig?
 * - Warum kann eine falsche Gruppierung von && und ||
 *   zu unerwarteten Ergebnissen führen?
 *
 * Stelle anschließend die korrekte Bedingung wieder her.
 *
 * ------------------------------------------------------------
 * 13. BONUS – DIE DRAGONBALLS UND SHENLONG
 * ------------------------------------------------------------
 *
 * Son Goku möchte Shenlong beschwören.
 *
 * Krillin hat vorsorglich bereits einen Wunsch vorbereitet.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * shenlongAktiv       = false
 * wunschVerfuegbar    = true
 * wunsch              = "Krillin wiederbeleben"
 * krillinLebt         = false
 * beschwoerungMoeglich = false
 *
 * Shenlong kann in unserer Simulation beschworen werden,
 * wenn:
 *
 * - Genau sieben Dragonballs vorhanden sind
 * - UND Shenlong noch NICHT aktiv ist
 * - UND ein Wunsch verfügbar ist.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze shenlongAktiv auf true.
 * - Setze beschwoerungMoeglich auf true.
 *
 *    "SHENLONG WURDE BESCHWOREN!"
 *    "Bitte formulieren Sie Ihr Support-Ticket."
 *
 * Andernfalls:
 *
 * - Setze beschwoerungMoeglich auf false.
 *
 *    "Beschwörung fehlgeschlagen!"
 *    "ERROR 404: Dragonball not found."
 *
 * Programmiere anschließend die Wunschverwaltung.
 *
 * Ein Wunsch darf nur ausgeführt werden, wenn
 * Shenlong aktiv ist UND ein Wunsch verfügbar ist.
 *
 * Prüfe innerhalb dieser Verzweigung den Wunschtext
 * mithilfe von equals().
 *
 * Bei "Krillin wiederbeleben":
 *
 * - Setze krillinLebt auf true.
 *
 *    "Krillin.exe wurde erfolgreich wiederhergestellt."
 *
 * Bei "Unendlich Ramen":
 *
 * - Erhöhe ramenSchuesseln um 1000000.
 *
 *    "Son Goku hat das Spiel gewonnen."
 *
 * Bei "Mehr Kampfkraft":
 *
 * - Erhöhe kampfKraft um 100000.
 *
 *    "Vegeta reicht eine Beschwerde ein."
 *
 * Bei "Funktionierendes WLAN":
 *
 * - Setze wlanVerfuegbar auf true.
 *
 *    "Das mächtigste Wunder der Menschheitsgeschichte."
 *
 * Bei "Fehlerfreier Java-Code":
 *
 *    "Shenlong: Selbst meine Macht hat Grenzen."
 *
 * Bei allen anderen Wünschen:
 *
 *    "Unbekannter Wunsch!"
 *    "Bitte eröffnen Sie ein neues Support-Ticket."
 *
 * Nur wenn einer der ersten vier Wünsche erfolgreich
 * erfüllt wurde:
 *
 * - Setze wunschVerfuegbar auf false.
 * - Setze shenlongAktiv auf false.
 * - Setze dragonballs auf 0.
 *
 * Bei abgelehnten oder unbekannten Wünschen bleiben
 * der Wunsch und die Dragonballs erhalten.
 *
 * EXPERIMENT:
 *
 * Teste folgende Dragonball-Anzahlen:
 *
 * -1, 0, 1, 6, 7, 8, 9000
 *
 * Teste anschließend alle Wünsche.
 *
 * - Was passiert bei genau sieben Dragonballs?
 * - Was passiert bei acht Dragonballs?
 * - Warum ist == hier sinnvoller als >=?
 * - Warum darf ein Wunsch nicht mehrfach erfüllt werden?
 *
 * ZUSATZAUFGABE:
 *
 * Gib bei einer Dragonball-Anzahl kleiner als 0
 * oder größer als 7 eine zusätzliche Fehlermeldung aus.
 *
 * ------------------------------------------------------------
 * 14. GEHEIMER ENDBOSS – FREEZER ENTERPRISE
 * ------------------------------------------------------------
 *
 * Nur für besonders schnelle Z-Kämpfer!
 *
 * Freezer hat inzwischen ein IT-Unternehmen gegründet.
 *
 * FREEZER ENTERPRISE SOLUTIONS GMBH
 *
 * Geschäftsführer: Freezer
 * Personalabteilung: Zarbon
 * IT-Support: Dodoria
 * Scrum Master: Captain Ginyu
 *
 * Das Geschäftsmodell:
 *
 * - Planeten als Cloud-Abonnement vermieten.
 * - Kampfscanner ohne Garantie verkaufen.
 * - Meetings ohne Agenda veranstalten.
 * - Mitarbeiter nach ihrer Kampfkraft bewerten.
 * - Sämtliche Projekte in JavaScript umschreiben.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * freezaLebensPunkte   = 200
 * freezaBesiegt        = false
 * beherrschtKamehameha = true
 * beherrschtGenkidama  = false
 * genkidamaEnergie     = 80
 * bossKampfAktiv       = false
 *
 * Der finale Bosskampf darf in unserer Simulation
 * begonnen werden, wenn:
 *
 * - Freezer noch NICHT besiegt wurde
 * - UND Freezer mehr als 0 Lebenspunkte besitzt
 * - UND der Kämpfer mindestens 50 Lebenspunkte besitzt
 * - UND der Kämpfer mindestens 40 Ki-Energie besitzt
 * - UND der Kämpfer nicht bewusstlos ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Die Transformation lautet "Super-Saiyajin"
 *     UND die Kampfkraft ist größer als gegnerKampfKraft.
 *
 *   - Der Kämpfer beherrscht das Kamehameha
 *     UND besitzt mindestens 80 Ki-Energie.
 *
 *   - Der Kämpfer beherrscht die Genkidama
 *     UND besitzt mindestens 100 Genkidama-Energie.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze bossKampfAktiv auf true.
 *
 *    "FINAL BOSS FREIGESCHALTET!"
 *    "Epische Bossmusik wird geladen..."
 *    "Freezer.exe wurde gestartet."
 *    "Die nächsten fünf Folgen bestehen aus Schreien."
 *
 * Andernfalls:
 *
 * - Setze bossKampfAktiv auf false.
 *
 *    "BOSSKAMPF NICHT MÖGLICH!"
 *    "Bitte absolviere weitere Trainings-Nebenquests."
 *    "Freezer verschiebt das Duell auf nächste Woche."
 *
 * Gib anschließend bossKampfAktiv aus.
 *
 * EXPERIMENT:
 *
 * Teste insbesondere folgende Situationen:
 *
 * a) Alle Grundvoraussetzungen erfüllt,
 *    Super-Saiyajin und höhere Kampfkraft.
 *
 * b) Keine Transformation, aber Kamehameha
 *    und genau 80 Ki-Energie.
 *
 * c) Keine Transformation, kein Kamehameha,
 *    aber Genkidama mit genau 100 Energie.
 *
 * d) Genkidama mit nur 99 Energie und keine Alternative.
 *
 * e) Der Kämpfer besitzt nur 49 Lebenspunkte.
 *
 * f) Der Kämpfer besitzt nur 39 Ki-Energie.
 *
 * g) Freezer wurde bereits besiegt.
 *
 * h) Freezer besitzt 0 Lebenspunkte.
 *
 * i) Der Kämpfer ist bewusstlos.
 *
 * j) Der Kämpfer und Freezer besitzen dieselbe Kampfkraft
 *    und es gibt keine alternative Angriffsmöglichkeit.
 *
 * Setze die veränderten Variablen vor jedem Test zurück.
 *
 * ------------------------------------------------------------
 * 15. BONUS-BONUS – DIE FUSION
 * ------------------------------------------------------------
 *
 * Son Goku und Vegeta möchten sich zu Gogeta fusionieren.
 *
 * Vegeta findet den Fusionstanz allerdings peinlich.
 *
 * Son Goku hat ihn bereits auf TikTok hochgeladen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * gokuBereit          = true
 * vegetaBereit        = false
 * fusionstanzKorrekt  = true
 * potaraVorhanden     = false
 * gokuKi              = 80
 * vegetaKi            = 80
 * fusionAktiv         = false
 * fusionName          = "Keine Fusion"
 *
 * Eine Fusion ist in unserer Spielsimulation möglich,
 * wenn:
 *
 * - Son Goku bereit ist
 * - UND Vegeta bereit ist
 * - UND beide mindestens 50 Ki-Energie besitzen
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Der Fusionstanz wurde korrekt ausgeführt
 *     UND beide besitzen dieselbe Ki-Energie.
 *
 *   - Potara-Ohrringe sind vorhanden.
 *
 * Wenn die Fusion möglich ist:
 *
 * - Setze fusionAktiv auf true.
 *
 * Prüfe innerhalb des if-Blocks:
 *
 * Wenn Potara-Ohrringe vorhanden sind:
 *
 * - Setze fusionName auf "Vegetto".
 *
 *    "POTARA-FUSION ERFOLGREICH!"
 *    "Zwei Saiyajins, ein Ego."
 *
 * Andernfalls:
 *
 * - Setze fusionName auf "Gogeta".
 *
 *    "FUSIONSTANZ ERFOLGREICH!"
 *    "Vegeta möchte, dass niemand darüber spricht."
 *
 * Wenn die Fusion nicht möglich ist:
 *
 * - Setze fusionAktiv auf false.
 * - Setze fusionName auf "Keine Fusion".
 *
 *    "FUSION FEHLGESCHLAGEN!"
 *    "Bitte überprüfen Sie Ihre Tanztreiber."
 *
 * Gib anschließend fusionAktiv und fusionName aus.
 *
 * EXPERIMENT:
 *
 * a) Beide sind bereit, der Tanz ist korrekt
 *    und beide besitzen dieselbe Ki-Energie.
 *
 * b) Beide sind bereit, aber Vegeta besitzt mehr Ki-Energie.
 *    Potara-Ohrringe sind nicht vorhanden.
 *
 * c) Der Tanz ist falsch, aber Potara-Ohrringe sind vorhanden
 *    und alle Grundvoraussetzungen sind erfüllt.
 *
 * d) Vegeta weigert sich, obwohl alles andere stimmt.
 *
 * e) Son Goku besitzt nur 49 Ki-Energie.
 *
 * f) Beide besitzen genau 50 Ki-Energie.
 *
 * g) Sowohl der Fusionstanz als auch die Potara-Ohrringe
 *    stehen zur Verfügung.
 *
 * - Warum wird bei g) Vegetto ausgewählt?
 * - Wie könntest du stattdessen Gogeta bevorzugen?
 * - Warum ist eine verschachtelte Bedingung hier sinnvoll?
 *
 * ------------------------------------------------------------
 * 16. GEHEIME NEBENQUEST – DER WER-AFFE
 * ------------------------------------------------------------
 *
 * Vegeta hat vergessen, dass heute Vollmond ist.
 *
 * Bulma möchte verhindern, dass die Capsule Corporation
 * erneut eine neue Gebäudeversicherung benötigt.
 *
 * Die Wer-Affen-Transformation wird in unserer
 * Spielsimulation ausgelöst, wenn:
 *
 * - Der Kämpfer ein Saiyajin ist
 * - UND einen Schwanz besitzt
 * - UND Vollmond ist
 * - UND nicht bewusstlos ist.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze transformation auf "Wer-Affe".
 * - Multipliziere kampfKraft mit 10.
 *
 *    "OZARU-MODUS AKTIVIERT!"
 *    "Die Gebäudeversicherung wurde automatisch gekündigt."
 *
 * Andernfalls:
 *
 *    "Keine Wer-Affen-Transformation."
 *    "Die Capsule Corporation bleibt vorerst bestehen."
 *
 * EXPERIMENT:
 *
 * Verändere die Werte selbstständig so, dass:
 *
 * a) Die Transformation erfolgreich ist.
 * b) Der Kämpfer keinen Schwanz besitzt.
 * c) Kein Vollmond ist.
 * d) Der Kämpfer kein Saiyajin ist.
 * e) Der Kämpfer bewusstlos ist.
 *
 * ZUSATZFRAGE:
 *
 * Was passiert, wenn du den Code zur Transformation
 * mehrfach hintereinander ausführst, ohne die
 * Kampfkraft zurückzusetzen?
 *
 * Erweitere die Bedingung so, dass die Transformation
 * nur möglich ist, wenn transformation noch NICHT
 * den Inhalt "Wer-Affe" besitzt.
 *
 * Verwende dafür equals() und den NICHT-Operator.
 *
 * ------------------------------------------------------------
 * 17. DER ULTIMATIVE ENDBOSS – ULTRA INSTINCT
 * ------------------------------------------------------------
 *
 * Son Goku hat endlich Ultra Instinct erreicht.
 *
 * Laut Bulma handelt es sich dabei um einen Zustand,
 * in dem ein Programmierer sämtliche Fehlermeldungen
 * versteht, ohne Stack Overflow öffnen zu müssen.
 *
 * Erstelle folgende zusätzliche Variablen:
 *
 * konzentration       = 100
 * egoLevel            = 0
 * trainingAbgeschlossen = true
 * whisDabei           = true
 * beerusDabei         = false
 * innereRuhe          = true
 * ultraInstinctAktiv  = false
 *
 * Ultra Instinct kann in unserer Spielsimulation
 * aktiviert werden, wenn:
 *
 * - Der Kämpfer mindestens 100000 Kampfkraft besitzt
 * - UND mindestens 90 Ki-Energie besitzt
 * - UND mindestens 50 Lebenspunkte besitzt
 * - UND die Konzentration genau 100 beträgt
 * - UND das Ego-Level höchstens 10 beträgt
 * - UND innere Ruhe vorhanden ist
 * - UND der Kämpfer nicht bewusstlos ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Das Training wurde abgeschlossen
 *     UND Whis ist dabei.
 *
 *   - Beerus ist dabei
 *     UND das Trainingslevel beträgt mindestens 50.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * - Setze ultraInstinctAktiv auf true.
 * - Setze transformation auf "Ultra Instinct".
 * - Ziehe 90 Ki-Energie ab.
 *
 *    "ULTRA INSTINCT FREIGESCHALTET!"
 *    "Automatisches Debugging aktiviert."
 *    "Sämtliche Semikolons befinden sich am richtigen Ort."
 *    "Vegeta hat vor Wut seine Tastatur zerstört."
 *
 * Andernfalls:
 *
 * - Setze ultraInstinctAktiv auf false.
 *
 *    "ULTRA INSTINCT NICHT MÖGLICH!"
 *    "Bitte lies zunächst die Java-Dokumentation."
 *
 * EXPERIMENT:
 *
 * Erzeuge selbstständig mindestens zehn unterschiedliche
 * Testfälle.
 *
 * Teste insbesondere sämtliche Grenzwerte.
 *
 * Erzeuge außerdem folgende Situationen:
 *
 * - Alles ist erfüllt, aber das Ego-Level beträgt 11.
 * - Alles ist erfüllt, aber die Konzentration beträgt 99.
 * - Alles ist erfüllt, aber die Ki-Energie beträgt 89.
 * - Alles ist erfüllt, aber keine innere Ruhe ist vorhanden.
 * - Der Zugang gelingt über Whis.
 * - Der Zugang gelingt über Beerus.
 * - Beide Trainingsmöglichkeiten sind nicht verfügbar.
 *
 * Schreibe zu jedem Testfall die erwartete Ausgabe
 * als Kommentar auf und überprüfe deine Vermutung.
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
 * - Vegeta darf keine Code Reviews ablehnen.
 * - Son Goku darf keine Tastaturen essen.
 * - Majin Boo darf keine Server in Schokolade verwandeln.
 * - Freezer bekommt keine Administratorrechte.
 * - Cell muss trotz seiner Perfektion Unit-Tests schreiben.
 * - Krillin bekommt regelmäßig Backups.
 * - Piccolo darf während des Daily Scrums meditieren.
 * - Shenlong ersetzt keinen Debugger.
 * - Ein Kamehameha behebt keine Syntaxfehler.
 * - Eine magische Bohne ersetzt keinen Arbeitsspeicher.
 * - Super-Saiyajin ist kein gültiger Java-Datentyp.
 * - Schreien erhöht nicht die Compiler-Geschwindigkeit.
 * - Drei Folgen Aufladen ersetzen keine if-Anweisung.
 *
 * ============================================================
 * BELOHNUNGEN
 * ============================================================
 *
 * + 1000000 Erfahrungspunkte
 * + 9001 Kampfkraft
 * + 500 Logik
 * + 200 Debugging
 * + 100 Programmierfähigkeit
 * + 100 magische Bohnen
 * + 100000 Schüsseln Ramen
 * + 1000000 Zeni
 * + 7 Dragonballs
 * + 1 legendärer Kampfscanner
 * + 1 Schwerkraftkammer mit USB-C
 * + 1 Shenlong mit Java-Zertifikat
 * + 1 Zeitmaschine mit Git-Unterstützung
 * + 1 funktionierender WLAN-Router
 * + 0 NullPointerExceptions
 * - 47 zerstörte Kampfscanner
 * - 9000 offene Support-Tickets
 *
 * Dein neuer legendärer Titel:
 *
 *              "SUPER-SAIYAJIN JAVA DEVELOPER"
 *
 * ============================================================
 * ACHIEVEMENTS
 * ============================================================
 *
 * "Dragon Ball Java"
 * Alle Variablen mit passenden Datentypen erstellt.
 *
 * "Dragon Ball Z: Return of the Else"
 * Erste if-else-Verzweigung erfolgreich programmiert.
 *
 * "It's Over 9000!"
 * Den Unterschied zwischen > und >= verstanden.
 *
 * "Super-Saiyajin Boolean"
 * Logische Operatoren erfolgreich kombiniert.
 *
 * "KamehameJAVA"
 * Eine Aufgabe beim ersten Versuch gelöst.
 *
 * "Final Flash Debugging"
 * Einen besonders hartnäckigen Programmierfehler gefunden.
 *
 * "Big Bang Exception"
 * Eine unerwartete Fehlermeldung erfolgreich untersucht.
 *
 * "Ultra Instinct Debugger"
 * Einen Fehler ohne fremde Hilfe gefunden.
 *
 * "Krillin.exe Restored"
 * Einen fehlerhaften Codeabschnitt repariert.
 *
 * "The Legendary Else If"
 * Die Reihenfolge von Bedingungen verstanden.
 *
 * "Perfect Cell, Imperfect Code"
 * Einen eigenen Programmierfehler entdeckt.
 *
 * "Majin Boolean"
 * Eine komplexe Bedingung erfolgreich programmiert.
 *
 * "Freezer 403"
 * Eine Zugangsbedingung korrekt umgesetzt.
 *
 * "Shenlong of Stack Overflow"
 * Eine Aufgabe vollständig selbstständig gelöst.
 *
 * "Fusion Ha!"
 * Mehrere logische Bedingungen erfolgreich kombiniert.
 *
 * "Vegeta's Missing Semicolon"
 * Ein fehlendes Semikolon erfolgreich gefunden.
 *
 * "Capsule Corporation Senior Developer"
 * Den virtuellen Shop erfolgreich programmiert.
 *
 * "The Seven Dragonbugs"
 * Sieben eigene Programmierfehler behoben.
 *
 * "Postfix Saiyajin"
 * Präfix und Postfix erfolgreich unterschieden.
 *
 * "God of Compilation"
 * Das gesamte Programm ohne Compilerfehler gestartet.
 *
 * "Mastered Ultra Instinct"
 * Alle Bonusaufgaben erfolgreich abgeschlossen.
 *
 * ============================================================
 *
 * Wer scheitert, muss:
 *
 * - Son Goku beim All-you-can-eat begleiten.
 * - Vegeta den Unterschied zwischen = und == erklären.
 * - 9001 Kampfscanner manuell reparieren.
 * - Krillin eine Backup-Strategie entwickeln.
 * - Majin Boo eine Tastatur aus Schokolade bauen.
 * - Piccolo objektorientierte Programmierung erklären.
 * - Freezers Unternehmen vollständig dokumentieren.
 * - Cell davon überzeugen, Unit-Tests zu schreiben.
 * - Shenlong Java und JavaScript erklären.
 * - Beerus einen fehlerfreien Online-Shop programmieren.
 * - Die Schwerkraftkammer in COBOL neu entwickeln.
 * - Vegetas Ego in einem passenden Datentyp speichern.
 * - Sämtliche Dragonballs alphabetisch sortieren.
 * - Drei Folgen lang auf ein Compiler-Ergebnis warten.
 *
 * ============================================================
 *
 * Son Goku:
 *
 * "Vegeta, wie hoch ist seine Kampfkraft?"
 *
 * Vegeta:
 *
 * "IT'S OVER 9000!"
 *
 * Bulma:
 *
 * "Nein, du hast ++kampfKraft statt kampfKraft++ verwendet."
 *
 * Vegeta:
 *
 * "ICH BIN DER PRINZ ALLER SAIYAJINS!"
 *
 * Piccolo:
 *
 * "..."
 *
 * Krillin:
 *
 * "Kann jemand vorsichtshalber die Dragonballs sammeln?"
 *
 * Freezer:
 *
 * "Auf meinem Planeten funktioniert es!"
 *
 * Cell:
 *
 * "Mein Quellcode ist perfekt."
 *
 * Compiler:
 *
 * "47 errors."
 *
 * Majin Boo:
 *
 * "Boo isst Computer!"
 *
 * Shenlong:
 *
 * "Du hast einen Wunsch frei."
 *
 * Son Goku:
 *
 * "Fehlerfreien Java-Code!"
 *
 * Shenlong:
 *
 * "Wünsche dir lieber etwas Realistisches."
 *
 * Bulma:
 *
 * "Habt ihr überhaupt eure Bedingungen getestet?"
 *
 * Compiler:
 *
 * "BUILD SUCCESSFUL!"
 *
 * Vegeta:
 *
 * "UNMÖGLICH!"
 *
 * Son Goku:
 *
 * "Können wir jetzt endlich etwas essen?"
 *
 * ============================================================
 *
 *                 KAMEHAMEJAAAAAVAAAA!
 *
 *              MÖGE DIE JVM MIT EUCH SEIN!
 *
 * ============================================================
 */
}
