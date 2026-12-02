package tag03.uebungen.operatoren;

public class Zombies {
    /*
 * ============================================================
 * AUFGABE: ZOMBIE-APOKALYPSE – JAVA ODER STERBEN!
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
 * Die Zombie-Apokalypse ist ausgebrochen!
 * Das Internet ist ausgefallen, Stack Overflow ist offline
 * und ChatGPT wurde von Zombies gefressen.
 *
 * Jetzt musst du selbst programmieren, um zu überleben!
 *
 * ------------------------------------------------------------
 * 1. DEIN INVENTAR
 * ------------------------------------------------------------
 *
 * Erstelle folgende Variablen mit passenden Datentypen:
 *
 * lebensPunkte     = 80
 * munition         = 5
 * zombies          = 3
 * energyDrinks     = 2
 * tuerVerriegelt   = true
 * hatWaffe         = true
 * wurdeGebissen    = false
 *
 * ------------------------------------------------------------
 * 2. GEFAHRENANALYSE – VERGLEICHSOPERATOREN
 * ------------------------------------------------------------
 *
 * Überprüfe folgende Bedingungen und gib die Ergebnisse
 * mit System.out.println() aus.
 *
 * a) Hast du mehr als 50 Lebenspunkte?
 * b) Hast du mindestens so viel Munition wie Zombies?
 * c) Sind genau 3 Zombies vor deiner Tür?
 * d) Ist die Anzahl deiner Energy-Drinks ungleich 0?
 * e) Hast du höchstens 100 Lebenspunkte?
 *
 * Speichere die Ergebnisse jeweils in boolean-Variablen.
 *
 * EXPERIMENT:
 *
 * Verändere die ursprünglichen Werte:
 *
 * lebensPunkte = 15
 * munition     = 2
 * zombies      = 12
 * energyDrinks = 0
 *
 * Überlege VOR dem erneuten Programmstart:
 *
 * - Welche Ausgaben werden jetzt true sein?
 * - Welche Ausgaben werden jetzt false sein?
 *
 * Starte das Programm und überprüfe deine Vermutungen.
 *
 * ------------------------------------------------------------
 * 3. ÜBERLEBENSCHECK – LOGISCHE OPERATOREN
 * ------------------------------------------------------------
 *
 * Erstelle weitere boolean-Variablen für diese Bedingungen:
 *
 * a) kampfbereit:
 *    Du hast eine Waffe UND mindestens eine Patrone.
 *
 * b) inSicherheit:
 *    Deine Tür ist verriegelt UND du wurdest NICHT gebissen.
 *
 * c) fluchtNotwendig:
 *    Du hast weniger als 20 Lebenspunkte ODER es stehen
 *    mehr als 10 Zombies vor deiner Tür.
 *
 * d) gamerModus:
 *    Du hast mindestens einen Energy-Drink UND
 *    mehr als 50 Lebenspunkte.
 *
 * Gib alle Ergebnisse aus.
 *
 * EXPERIMENT:
 *
 * Ein Zombie hat es geschafft, deine Tür zu öffnen.
 * Außerdem hat er dich gebissen. Blöd gelaufen.
 *
 * Ändere folgende Werte:
 *
 * tuerVerriegelt = false
 * wurdeGebissen  = true
 * hatWaffe       = false
 * energyDrinks   = 99
 *
 * Sage die neuen Ausgaben voraus und überprüfe sie.
 *
 * Kann der Gamer-Modus trotz 99 Energy-Drinks false sein?
 * Begründe deine Antwort.
 *
 * ------------------------------------------------------------
 * 4. DER ZOMBIEANGRIFF – PRÄFIX UND POSTFIX
 * ------------------------------------------------------------
 *
 * Du hast eine geheime Munitionskiste gefunden!
 *
 * Setze munition wieder auf 5 und zombies auf 3.
 *
 * Führe folgende Anweisungen in genau dieser Reihenfolge aus:
 *
 * System.out.println(munition--);
 * System.out.println(--munition);
 * System.out.println(munition);
 *
 * System.out.println(zombies++);
 * System.out.println(++zombies);
 * System.out.println(zombies);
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
 * - Verändert sich der jeweilige Endwert?
 * - Warum ist das so?
 *
 * Teste das Ganze anschließend mit anderen Startwerten.
 *
 * ------------------------------------------------------------
 * BONUS: SENIOR ZOMBIE DEVELOPER
 * ------------------------------------------------------------
 *
 * Erstelle eine einzige boolean-Variable namens ueberlebt.
 *
 * Du überlebst, wenn:
 *
 * - Du mehr als 0 Lebenspunkte hast
 * - UND du NICHT gebissen wurdest
 * - UND mindestens eine der folgenden Bedingungen zutrifft:
 *
 *   - Deine Tür ist verriegelt
 *   - Du hast eine Waffe UND mindestens so viel Munition
 *     wie Zombies vor deiner Tür stehen.
 *
 * Verwende Vergleichsoperatoren, logische Operatoren
 * und Klammern.
 *
 * Verändere deine Ausgangswerte so, dass du einmal
 * überlebst und einmal nicht überlebst.
 *
 * Teste außerdem, ob du mit 0 Lebenspunkten, aber einer
 * verriegelten Tür überleben kannst.
 *
 * ------------------------------------------------------------
 *
 * REGELN:
 *
 * - Kein if-else
 * - Keine Schleifen
 * - Keine fest eingetragenen true/false-Ergebnisse
 * - Die Ergebnisse müssen durch Operatoren berechnet werden.
 * - Erst nachdenken, dann ausführen!
 *
 * Wer alles schafft, erhält den inoffiziellen Titel:
 *
 *          "Certified Java Apocalypse Engineer"
 *
 * Wer scheitert, wird zum Junior Zombie Developer.
 *
 * Viel Erfolg! Möge die JVM mit euch sein.
 * ============================================================
 */
}
