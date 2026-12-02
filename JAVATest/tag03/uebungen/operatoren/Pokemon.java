package tag03.uebungen.operatoren;

public class Pokemon {
    /*
 * ============================================================
 * AUFGABE: POKÉMON – GOTTA CATCH 'EM ALL EXCEPT BUGS!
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
 * Du bist ein Pokémon-Trainer aus Alabastia und möchtest
 * der beste Trainer aller Zeiten werden.
 *
 * Professor Eich hat dir ein Pikachu geschenkt.
 * Leider hat Pikachu deinen Laptop als Ladestation benutzt.
 *
 * Dein Pokédex zeigt nur noch NullPointerExceptions an,
 * Team Rocket hat dein WLAN-Passwort geklaut und Relaxo
 * blockiert mal wieder den einzigen Weg zur nächsten Stadt.
 *
 * Entwickle deinen eigenen Java-Pokédex, um dein Abenteuer
 * erfolgreich fortsetzen zu können!
 *
 * ------------------------------------------------------------
 * 1. DEIN TRAINER-INVENTAR
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * pokemonName      = "Pikachu"
 * lebensPunkte     = 80
 * maximaleKP       = 100
 * level            = 15
 * pokeBaelle       = 10
 * heilTraenke      = 3
 * orden            = 2
 *
 * istVergiftet     = false
 * istParalysiert   = false
 * hatPokedex       = true
 * gegnerGeschwaecht = true
 *
 * ------------------------------------------------------------
 * 2. POKÉDEX-SCAN – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Hat dein Pokémon mehr als 50 Lebenspunkte?
 * b) Hat dein Pokémon mindestens Level 10 erreicht?
 * c) Besitzt du genau 10 Pokébälle?
 * d) Ist die Anzahl deiner Heiltränke ungleich 0?
 * e) Hat dein Pokémon weniger als seine maximalen KP?
 * f) Besitzt du höchstens 4 Orden?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Du hast versucht, ein Garados mit einem Karpador
 * zu besiegen. Deine Strategie bestand aus Platscher.
 *
 * Überraschenderweise war das nicht besonders effektiv.
 *
 * Verändere die ursprünglichen Werte:
 *
 * lebensPunkte = 15
 * level        = 8
 * pokeBaelle   = 0
 * heilTraenke  = 0
 * orden        = 5
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ergebnisse ändern sich?
 * - Welche Ausgaben sind jetzt true oder false?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. TRAINERCHECK – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) kampfbereit:
 *    Dein Pokémon hat mehr als 0 Lebenspunkte UND
 *    ist NICHT paralysiert.
 *
 * b) fangVersuchMoeglich:
 *    Du besitzt mindestens einen Pokéball UND
 *    das gegnerische Pokémon ist geschwächt.
 *
 * c) pokemonCenterNoetig:
 *    Dein Pokémon hat weniger als 20 Lebenspunkte ODER
 *    es ist vergiftet.
 *
 * d) arenaBetreten:
 *    Dein Pokémon hat mindestens Level 15 erreicht UND
 *    du besitzt einen Pokédex.
 *
 * e) heilenMoeglich:
 *    Du besitzt mindestens einen Heiltrank UND
 *    dein Pokémon hat weniger als seine maximalen KP.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Team Rocket hat dich überfallen!
 *
 * Mauzi hat dein Pikachu paralysiert und James hat
 * versehentlich sämtliche Pokébälle zurückgegeben.
 *
 * Ändere folgende Werte:
 *
 * lebensPunkte      = 100
 * level             = 25
 * pokeBaelle        = 99
 * heilTraenke       = 5
 * istVergiftet      = true
 * istParalysiert    = true
 * gegnerGeschwaecht = false
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Beantworte anschließend folgende Fragen:
 *
 * - Warum ist dein Pokémon trotz voller KP nicht kampfbereit?
 *
 * - Warum ist laut deinem Kontrollsystem trotz 99 Pokébällen
 *   kein Fangversuch möglich?
 *
 * - Warum musst du trotz voller KP ins Pokémon-Center?
 *
 * - Warum ist heilenMoeglich trotz 5 Heiltränken false?
 *
 * Verändere die Werte selbstständig so, dass alle fünf
 * boolean-Variablen gleichzeitig true ergeben.
 *
 * ------------------------------------------------------------
 * 4. POKÉMON-CHAOS – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Du hast ein wildes Pokémon entdeckt!
 *
 * Natürlich ist es das 47. Taubsi, das dir heute begegnet.
 * Dein Pikachu möchte mittlerweile eine Gehaltserhöhung.
 *
 * Setze pokeBaelle wieder auf 10,
 * heilTraenke auf 3 und level auf 15.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(pokeBaelle--);
 * System.out.println(--pokeBaelle);
 * System.out.println(pokeBaelle);
 *
 * System.out.println(heilTraenke++);
 * System.out.println(++heilTraenke);
 * System.out.println(heilTraenke);
 *
 * System.out.println(++level);
 * System.out.println(level++);
 * System.out.println(level);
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
 * - Warum ist das so?
 *
 * Teste das Ganze anschließend mit selbst gewählten
 * Startwerten.
 *
 * EXTRA-EXPERIMENT:
 *
 * Setze level auf 15 und untersuche folgende Anweisung:
 *
 * boolean entwicklung = ++level >= 16;
 *
 * Setze level anschließend erneut auf 15 und untersuche:
 *
 * boolean entwicklung2 = level++ >= 16;
 *
 * Gib jeweils das boolean-Ergebnis und das Level aus.
 *
 * Warum unterscheiden sich die boolean-Ergebnisse,
 * obwohl das Pokémon anschließend dasselbe Level hat?
 *
 * ------------------------------------------------------------
 * BONUS: DER KAMPF GEGEN DIE TOP VIER
 * ------------------------------------------------------------
 *
 * Nach unzähligen Kämpfen, 500 gefangenen Taubsi und
 * einem emotionalen Zusammenbruch wegen eines Shinys,
 * das geflohen ist, erreichst du endlich die Pokémon-Liga.
 *
 * Erstelle eine einzige boolean-Variable namens
 * ligaBereit.
 *
 * Du bist bereit für die Pokémon-Liga, wenn:
 *
 * - Du mindestens 8 Orden besitzt
 * - UND dein Pokémon mindestens Level 50 erreicht hat
 * - UND dein Pokémon mindestens 70 Lebenspunkte besitzt
 * - UND dein Pokémon NICHT vergiftet ist
 * - UND dein Pokémon NICHT paralysiert ist
 * - UND mindestens eine dieser Bedingungen erfüllt ist:
 *
 *   - Du besitzt mindestens 5 Heiltränke.
 *   - Dein Pokémon besitzt seine maximalen Lebenspunkte.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Werte selbstständig so, dass folgende
 * Situationen entstehen:
 *
 * a) Du bist bereit für die Pokémon-Liga.
 *
 * b) Du bist trotz Level 100 nicht bereit.
 *
 * c) Du bist ohne Heiltränke bereit.
 *
 * d) Du bist trotz 999 Heiltränken nicht bereit.
 *
 * e) Du erfüllst alle Voraussetzungen, aber dein Pokémon
 *    ist vergiftet.
 *
 * f) Dein Pokémon hat volle KP und Level 100,
 *    aber du hast vergessen, Orden zu sammeln.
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
 * + 1000 Pokédollar
 * + 1 Meisterball
 * + 10 Intelligenz
 * + 50 Debugging-Fähigkeit
 *
 * Dein neuer legendärer Titel:
 *
 *              "Pokémon Java Master"
 *
 * Wer scheitert, muss ein Karpador auf Level 100 trainieren,
 * ausschließlich mit Platscher kämpfen und anschließend
 * Team Rockets Quellcode dokumentieren.
 *
 * ACHIEVEMENT UNLOCKED:
 *
 * "Ein wildes Boolean erscheint!"
 *
 * Vergleichsoperator eingesetzt!
 * Das war sehr effektiv!
 *
 * Pikachu entwickelt sich zu Pikajava!
 *
 * Möge die JVM mit euch sein!
 * ============================================================
 */
}
