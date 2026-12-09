package tag05;

import java.util.Scanner;

public class Schleifen {
    public static void main(String[] args) {
        
        System.out.println("=== Ruckwarts zahlen ===");

        for (int i = 5; i > 0; i--) {
            System.out.println(i);
        }

        // 2. 

        System.out.println("\n=== In zweierschritten zahlen ===");

        for (int i = 0; i <= 10; i += 2) {
            System.out.println(i);
        }

        // 3.  For Schleife mit Bennutzereingabe


        Scanner scanner = new Scanner(System.in);

        // System.out.println("\n=== Schleife mit benutzereingabe ===");

        // System.out.println("Wie viele Tiere werden gefuttert? ");

        // int tiere = scanner.nextInt();

        // for (int i = 1; i <= tiere; i++) {
        //     System.out.println("Tier Nummer " + i + " Wurde gefuutert");
        // }

        // System.out.println("Futterung ist abgeschlossen!");

        // // 4. Mit Shleifen rechnen

        System.out.println("\n=== Thunfisch Buchaltung ===");

        int gesamtDosen = 0;

        for (int tag = 1; tag <= 7; tag++) {
            gesamtDosen += 3;

            System.out.println("Tag " + tag + " | Verbraucht bisher: " + gesamtDosen);

        }

        System.out.println("Gesamtverbrauch: " + gesamtDosen);

        // 5. Schleifen und Arrays 

        System.out.println("\n=== Datenbank ausgeben ===");

        String[] tiernamen = {"Gunter", "Mousse", "Ben", "Joel", "Sigi"};

        for (int i = 0; i < tiernamen.length; i++) {
            System.out.println("Tier " + (i+1) + ": " + tiernamen[i]);
        }


        // 6. Arrays auch mit Schleifen befullen

        // System.out.println("\n=== Neues Tier Registrieren ===");

        // String[] neuesTier = new String[3];

        // for (int i = 0; i < neuesTier.length; i++) { 
        //     System.out.println("Name von Tier " + (i+1) + ": ");
        //     neuesTier[i] = scanner.nextLine();
        // }

        // System.out.println("\nRegestrirung abgeschlossen");

        // for (int i = 0; i < neuesTier.length; i++) {
        //     System.out.println(neuesTier[i]);
        // }

        // 7. For each Schleifen
        
        // Syntax
        // for (Datentyp variable : array) {
        //      Anweisung;
        // }

        // String[] tiernamen = {"Gunter", "Mousse", "Ben", "Joel", "Sigi"}; 
        for (String tiername : tiernamen) {             // for (Datentyp laufvariable in array)
            System.out.println(tiername + " ist anwesend");
        }


        // 8. Schlefen mit Bedingungen kombinieren 
        
        System.out.println("\n=== Individualle Tierbetreung ===");

        for(String tiername : tiernamen)
            if (tiername.equalsIgnoreCase("Gunther")){
                System.out.println("Gunter: Weltherrschaft wird vorbereitet!");
            } else if (tiername.equalsIgnoreCase("Mousse")) {
                System.out.println("Bitte keinen kase futtern!");
            } else if (tiername.equalsIgnoreCase("Ben")) {
                System.out.println("Vorsicht han hunger!!! Kann beisen!");
            } else if (tiername.equalsIgnoreCase("Joel")) {
                System.out.println("Abstand halten! kann bei zu niedriger Distanz zum Gitter mit Gegenstanden werfen!");
            } else if (tiername.equalsIgnoreCase("Sigi")) {
                System.out.println("Nach Mitternacht zu futter kann Lebensbedrohlich werden! VERBOTEN!!!");
            } else { 
                System.out.println(tiername + " ist unafallig");
            }


        // 9. Break -> Die Schleife wird vorzeitig beender

        System.out.println("\n=== Gunter Suche ===");
        
        String[] suchliste = {"Niklas", "Ralf", "Hozhabr", "Gunter", "Yana"};
        for (String name : suchliste) {
            System.out.println("Uberprufe: " + name);

            if (name.equalsIgnoreCase("Gunter")) {
                System.out.println("Gunter wurde gefunden");
                System.out.println("Bitte Thunfisch bereitstellen!");
                continue;
            }
        }
        System.out.println("Suche abgeschlosen!");


        // 10. Continue -> Einen Durchlauf uberspringen

        System.out.println("\n=== Badetag ===");

        for (String tiername : tiernamen) {
            if (tiername.equalsIgnoreCase("Gunter")) {
                System.out.println("Gunter wird ubersprubgen!");
                System.out.println("Lebensgefahr fur jeden Menshen!");
                continue;
            }
            System.out.println(tiername + " wird gebadet!");

            // break = die gesamte aktualle Schleifen wird beedet!

            // contineu = nur der aktuelle Durchlauf ubersprungen!
        }



        // 11. Vershachtelte for Schleifen 

        System.out.println("\n=== Futterplatzkonrolle ===");
        
        // Ausere Schleife
        for (int raum = 1; raum <= 2; raum++) {
            System.out.println("Betrete Raum: " + raum);
            // Innere Schleife 
            for (int platz = 1; platz <= 10; platz++) {
                System.out.println("Raum " + raum + " | futterplatz " + platz + " uberpruft!");
            }
        }



    }

}
