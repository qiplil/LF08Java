package aufgaben;

public class Aufg3 {
// ==========================================================
// KAPITEL 1: DIE PRÜFUNGEN DER WHILE-SCHLEIFE
// ==========================================================
    public static void quest1() {                   // QUEST 1: DIE STUFEN ZUR GILDENHALLE
    int stufe = 1;
        while (stufe <= 10) {
            System.out.println("Stufe: " + stufe);
            stufe++;
        }
    }

    public static void quest2() {                   // QUEST 2: DER COUNTDOWN DES MAGIERS  
        int timer = 10;
        while (timer > 0) {
            System.out.println("Timer: " + timer + " Sekunden");
            timer--;
        }
        System.out.println("Der Zauber wurde entfesselt!");
    }

    public static void quest3() {                   // QUEST 3: DIE SAMMLUNG DER HEILTRÄNKE
        int flasks = 1;
        while (flasks <= 8) {
            System.out.println("Heiltrank Nr. " + flasks + " wurde eingesammelt.");
            flasks++;
        }
        System.out.println("Alle Heiltränke wurden eingesammelt!");
    }

    public static void quest4() {                   // QUEST 4: DIE RUNEN DES SCHICKSALS
        int runes = 1;
        while (runes <= 30) {
            if (runes % 2 == 0) {
                System.out.println("Runen: " + runes);
            }
            runes++;
        }
    }

    public static void quest5() {                   // QUEST 5: DIE SUMME DER ZAHLEN
        int summe = 0;
        int zahl = 1;
        while (zahl <= 100) {
            summe = summe + zahl;
            zahl++;
        }
        System.out.println("Die Gilde besitzt insgesamt: " + summe + " Goldmünzen.");
    }

    public static void quest6() {                   // QUEST 6: DAS TRAINING DES HEROES                        
        int hexp = 0;
        int round = 1;
        boolean Training = true;
        while (Training) {
            hexp = hexp + 35;
            System.out.println("Runde: " + round + " | Hero hat " + hexp);
            round++;
            if (hexp >= 500) {
                Training = false;
                System.out.println("Der Hero hat das maximale Level erreicht!");
            }
        }
    }

    public static void quest7() {                   // QUEST 7: DER WACHSENDE GOLDHÄUFEN
        int goldhaufen = 1;
        int nights = 0;
        while (goldhaufen < 10000) {
            goldhaufen = goldhaufen * 2;
            nights++;
            System.out.println("Nacht " + nights + ": " + goldhaufen + " Goldmünzen");
        }
    }

    public static void quest8() {                   // QUEST 8: DER KAMPF GEGEN DEN TROLL
        int hptroll = 180;
        int dmg = 23;
        int rounds = 1;
        while (hptroll > 0) {
            hptroll = hptroll - dmg;
            if (hptroll < 0) hptroll = 0;
            System.out.println("Runde " + rounds + ": Der Troll besitzt noch " + hptroll + " Lebenspunkte.");
            rounds++;      
        }    
        System.out.println("Der Troll wurde besiegt!");    
    }

    public static void quest9() {                   // QUEST 9: DIE MAGISCHEN ZAHLEN   
        int count = 1;
        int magischeZahlen = 0;
        while (count <= 200) {
            if (count % 4 == 0 && count % 7 == 0) {
                System.out.println(count + " MAGIC MAGIC MAGIC.");
                magischeZahlen = magischeZahlen + 1;
            }
            count++;
        }
        System.out.println("Die Anzahl der magischen Zahlen ist: " + magischeZahlen);
    }

    public static void quest10() {                  // QUEST 10: DIE QUERSUMME DER ZAHL 
        int zahl = 9876;
        int summe = 0;
        while (zahl > 0) {
            summe = summe + zahl % 10;
            zahl = zahl / 10;
        }
        System.out.println("Die Quersumme von 9876 ist: " + summe);
    }

// ==========================================================
// KAPITEL 2: DIE PRÜFUNGEN DER DO-WHILE-SCHLEIFE
// ==========================================================
    public static void quest11() {                  // QUEST 11: DAS ERSTE KLOPFEN
        int klopfen = 0;
        do {
            System.out.println("Der Abenteurer klopft an das Tor.");
            klopfen++;
        } while (klopfen < 3);
    }

    public static void quest12() {                  // QUEST 12: DIE UNTERSUCHUNG DER BODENPLATTEN
        int platefloor = 1;
        do {
            System.out.println("Bodenplatte " + platefloor + " wird untersucht.");
            platefloor++;
        } while (platefloor <= 5);
        System.out.println("Der Korridor ist sicher.");
    }

    public static void quest13() {                  // QUEST 13: DER MAGIER UND DAS MANA
        int mana = 15;
        int manaincome = 20;
        do {
            mana = mana + manaincome;
            System.out.println("Der Magier hat " + mana + " Mana.");
        } while (mana < 100);
    }

    public static void quest14() {                  // QUEST 14: DAS ZAHLENSCHLOSS
        int richtigecode = 42;
        int[] versuche = {13, 27, 35, 42};
        int i = 0;
        do {
            System.out.println("Der Abenteurer versucht den Code: " + versuche[i]);
            i++;
        } while (versuche[i - 1] != richtigecode);
        System.out.println("Der Code ist korrekt!");
    }

    public static void quest15() {                  // QUEST 15: DER KRITISCHE TREFFER
        int dmg = 12;
        int superdmg = 30;
        int hpdemon = 150;
        int rounds = 1;
        do {
            int schaden;
            if (rounds % 3 == 0) {
                schaden = superdmg;
            } else {
                schaden = dmg;
            }
            hpdemon = hpdemon - schaden;
            if (hpdemon < 0) hpdemon = 0;
            System.out.println("Angriff " + rounds + ": verursacht " + schaden + " Schaden");
            System.out.println("Der Dämon besitzt noch " + hpdemon + " Lebenspunkte.");
            rounds++;            
        } while (hpdemon > 0);
        System.out.println("Der Dämon wurde besiegt!");
    }

    public static void quest16() {                  // QUEST 16: DIE MAGISCHE QUERSUMME
        int zahl = 24681357;
        int summe = 0;
        do {
            summe = summe + zahl % 10;
            zahl = zahl / 10;
        } while (zahl > 0);
        System.out.println("Die Quersumme von 24681357 ist: " + summe);
    }

    public static void quest17() {                  // QUEST 17: DIE UMGEKEHRTE RUNENZAHL
        int zahl = 12345;
        int summe = 0;
        do {
            int ziffer = zahl % 10;
            summe = summe * 10 + ziffer;
            zahl = zahl / 10;
        } while (zahl > 0);
        System.out.println("Die umgekehrte Zahl von 12345 ist: " + summe);
    }

    public static void quest18() {                  // QUEST 18: DIE PRÜFUNG DES PALADINS
        int hppaladin = 100;
        int dmg = 18;
        int reshp = 5;
        int bigreshp = 20;
        int rounds = 1;
        do {
            int restorehp;
            restorehp = reshp;
            if (rounds % 4 == 0) {
                restorehp = restorehp + bigreshp;
            }
            hppaladin = hppaladin - dmg + restorehp;
            if (hppaladin > 100) hppaladin = 100;
            if (hppaladin < 0) hppaladin = 0;
            System.out.println("Runde " + rounds + ": Der Paladin erhaltenen Schaden " + dmg + " und geheilt " + restorehp + " Lebenspunkte. Lebenspunkte: " + hppaladin);
            rounds++;
        } while (hppaladin > 0);
        System.out.println("THE END: dien Paladin wurde besiegt!");
    }

// ==========================================================
// KAPITEL 3: DIE PRÜFUNGEN DER FOR-SCHLEIFE
// ==========================================================
    public static void quest19() {                  // QUEST 19: DIE ZEHN REKRUTEN
        for (int recruts = 1; recruts <= 10; recruts++) {
            System.out.println("Rekrut Nr. " + recruts + " wurde aufgenommen.");
        }
    }

    public static void quest20() {                  // QUEST 20: DIE UNGERADEN FACKELN
        for (int torchs = 1; torchs <= 25; torchs++) {
            if (torchs % 2 != 0) {
                System.out.println("Fackel Nr. " + torchs + " wurde entzündet.");
            }
        }
    }

    public static void quest21() {                  // QUEST 21: DIE TAFEL DES RUNENMEISTERS
        int n = 7;
        for (int zahl = 1; zahl <= 10; zahl++) {
            System.out.println(zahl + " * " + n + " = " + (zahl * n));
        }
    }

    public static void quest22() {                  // QUEST 22: DIE TREPPE DES ZWERGEN
        int rows = 8;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }

    public static void quest23() {                  // QUEST 23: DIE BURG DER HUNDERT TÜREN
        int floors = 5;
        int rooms = 8;
        for (int floor = 1; floor <= floors; floor++) {
            for (int room = 1; room <= rooms; room++) {
                System.out.println("Stockwerk " + floor + ", Raum " + room);
            }
        }
    }

    public static void quest24() {                  // QUEST 24: DAS KLEINE EINMALEINS DER GILDE
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + "*" + j + "=" + (i * j));
            }
            System.out.println();
        }
    }

    public static void quest25() {                  // QUEST 25: DIE MONSTER DES KERKERS
        int rooms = 30;
        for (int room = 1; room <= rooms; room++) {

            boolean schatz  = room % 2 == 0;
            boolean monster = room % 3 == 0;
            boolean falle   = room % 5 == 0;

            System.out.print("Raum " + room + ": ");

            if (schatz && monster && falle) {
                System.out.println("Schatz, Monster und Falle");
            } else if (schatz && monster) {
                System.out.println("Schatz und Monster");
            } else if (schatz && falle) {
                System.out.println("Schatz und Falle");
            } else if (monster && falle) {
                System.out.println("Monster und Falle");
            } else if (schatz) {
                System.out.println("Schatz");
            } else if (monster) {
                System.out.println("Monster");
            } else if (falle) {
                System.out.println("Falle");
            } else {
                System.out.println("leer");
            }
        }
    }

    public static void quest26() {                  //QUEST 26: DAS RUNENQUADRAT
        int rows = 7;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void quest27() {                  // QUEST 27: DAS HOHLE RUNENQUADRAT
        int rows = 8;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                if (i == 1 || i == rows || j == 1 || j == rows) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void quest28() {                  // QUEST 28: DIE PYRAMIDE DES ERZMAGIERS
        int rows = 7;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows + i - 1; j++) {
                if (j <= rows - i) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }

    public static void quest29() {                  // QUEST 29: DAS SCHACHBRETT DER CHAOSMAGIER
        int rows = 8;
        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < rows; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("#");
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }

    public static void quest30() {                  // QUEST 30: DAS TURNIER DER GILDE
        int heros = 6;
        int fights = 0;
    
        for (int i = 1; i <= heros; i++) {
            for (int j = i + 1; j <= heros; j++) {
                System.out.println("Hero: " + i + " versus Hero: " + j);
                fights++;
            }
        }
        System.out.println("Total fights: " + fights);
    }

    public static void quest31() {                  // QUEST 31: DIE PRIMZAHLEN DES ORAKELS
        int count = 0;
        for (int n = 2; n <= 100; n++) {
            boolean isPrime = true;

            for (int t = 2; t < n; t++) {
                if (n % t == 0) {
                    isPrime = false;
                    break;
                }
            }
            
            if (isPrime) {
                System.out.println(n);
                count++;
            }
        }

        System.out.println("Primzahlen gefunden: " + count);
    }

    public static void quest32() {                  // QUEST 32: DIE GROSSE DRACHENSCHLACHT
        int hp = 500;
        int rounds = 50;
        for (int i = 1; i <= rounds; i++) {
            int damage = 18;

            if (i % 3 == 0) damage += 12;
            if (i % 5 == 0) damage += 25;
            if (i % 10 == 0) damage *= 2;
            if (i % 1 == 0) hp += 21;
            hp = hp - damage;
            if (hp < 0) hp = 0;

            System.out.println("Rounds: " + i);
            System.out.println("Verursachter Schaden: " + damage);
            System.out.println("Verbleibende Drachen-Lebenspunkte: " + hp);

            if (hp == 0) {
                System.out.println("Drago dead");
                break;
            }
        }

        if (hp > 0) {
            System.out.println("Der Drache hat den Kampf überlebt.");
        }
    }

    public static void quest33() {                  // BONUSQUEST: DER ENDLOSE KERKER
        int hp = 100;
        int gold = 0;
        int xp = 0;
        int rooms = 20;

        for (int i = 1; i <= rooms; i++) {
            if (i % 2 == 0) gold += 10;
            if (i % 3 == 0) xp += 15;
            if (i % 5 == 0) hp -= 12;
            if (i % 7 == 0) hp += 20;
            if (hp > 100) hp = 100;
            if (hp < 0) hp = 0;

            System.out.println("Room: " + i);
            System.out.println("HP: " + hp);
            System.out.println("Gold: " + gold);
            System.out.println("XP: " + xp);

            if (hp <= 0) {
                System.out.println("YOU DEAD ITS THE END");
                break;
            }

        if (hp > 0 && xp >= 60) {
            System.out.println("Der Held verließ den Kerker");
        } else if (hp > 0) {
            System.out.println("Der Held überlebte den Kerker.");
        }
        }
    }

    public static void main(String[] args) {
        quest33();
    }
}