package tag04;

import java.util.Scanner;

public class Schleifen {
    public static void main(String[] args) {
        // 1. НАХУЯ НАМ НУЖНЫ ЦИКЛЫ?

        // System.out.println("Gunther");
        // System.out.println("Gunther");
        // System.out.println("Gunther");
        // System.out.println("Gunther");
        // System.out.println("Gunther");

        // // 2. While-Schleife

        // // while = SOLANGE (ПОКА)

        // // Syntax
        // // while (Bedingung) {
        // //    Anweisungen;
        // // }

        // System.out.println("\n === While Schleife ===");

        // int thunfischDosen = 0;

        // while (thunfischDosen < 5) {

        //     thunfischDosen++;
        //     System.out.println("Gunter erhalt Dose " + thunfischDosen);
        // }

        // System.out.println("Gunter wurde gefuttert!");
        // System.out.println("Gunter ist trotzdem unyufrieden.");

        // 3. While Schleife mit Coundown

        // System.out.println("\n=== Server Neustarten ===");

        // int countdown = 5;
        // while (countdown > 0) {
        //     System.out.println("Neustart in: " + countdown);

        //     countdown--;
        // }

        // System.out.println("SERVER REBOOT!");
        // System.out.println("ERROR: Gunter sitzt nocj auf dem Server!");



        // // 4. Do-While Schleife

        // // System.out.println("\n=== Do While Schleife ===");
        // // int mousseHunger = 1;

        // // do {
        // //     System.out.println("Mousse erhalt einen Snack");
        // // } while (mousseHunger > 0);

        // // 5. Do-While Schleife mit Scanner
        // Scanner scanner = new Scanner(System.in);

        // System.out.println("\n=== Eingabevalidierung ===");

        // int anzalTiere;

        // do {
        //     System.out.println("Wie viele Tiere werden gefuttert? ");
        //     anzalTiere = scanner.nextInt();

        //     if (anzalTiere < 0) {
        //         System.out.println("Error: 123");
        //     }
        // } while (anzalTiere < 0);

        // System.out.println("Anzahl der Tiere: " + anzalTiere);

        // 6. For Schleife 
        // Syntax:
        // for (Startwer; Bedingung; Aktualisierung) {
        //        Anweisung
        // }

        // Startwert
        // int i = 0

        // Bedingung
        // i < 5

        // Aktualiserung
        // i++

        System.out.println("\n=== For() Schleifen ===");
        for (int i = 1; i < 6; i++) {
            System.out.println("Schleifendurchlauf: " + i);
        }
    }
}
