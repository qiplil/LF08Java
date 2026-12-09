package tag08.methoden.uebungPap;

import java.util.Scanner;

public class ShelterOS {
    // Tierdaen (vorgegeben, ab Stufe 4 gebraucht)
    static String[] namen = {"Root", "Java", "Echo", "Loop", "Bug", "Lag"};
    static String[] arten = {"Katze", "Hund", "Papagei", "Hamster", "Kaninchen", "Schildkrote"};
    static int[] alter = {3, 5, 12, 1, 2, 40};
    static boolean[] vermittelbar = {true, true, false, true, true, false};

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Schritt 1
        System.out.println("=== Willkommen im Tierheim Zum wilden Byte ===");
        System.out.println("Bitte Namen eingeben");
        String nameBenutzer = sc.nextLine();
        System.out.println("Hallo " + nameBenutzer + ", willkommen im Dienst!");

        // Schritt 2 + 3
        String menuPunkt = "";
        do {
        System.out.println("=== Menu ===");
        System.out.println("[1] Ofnnungzeiten anzeigen");
        System.out.println("[2] Alle Tiere anzeigen");
        System.out.println("[3] Statistik anzeigen");
        System.out.println("[4] Tier suchen");
        System.out.println("[0] Programm beenden");
        System.out.println("=== Bitte whele menu punkt ===");
        menuPunkt = sc.nextLine();
            switch (menuPunkt) {
                case "1":
                    zeigeZeiten();
                    break;
                case "2":
                    zeigeTiere();
                    break;
                case "3":
                    statistik();
                    break;
                case "4":
                    sucheTier();
                    break;
                case "0":
                    System.out.println("Chao " + nameBenutzer + "!");
                    break;
                default:
                    System.out.println("Bitte schribe menu zahl");
                    break;
            }
        } while (!menuPunkt.equals("0"));
    }
    // Scritt 4
    static void zeigeZeiten() {
        System.out.println("=== Offnungzeit ===");
        System.out.println("Montag bis Freitag");
        System.out.println("08:00 bis 18:00 Uhr");
    }

    static void zeigeTiere() {
        System.out.println("=== Unsere Tieren ===");
        for (int i = 0; i < namen.length; i++) {
            System.out.println((i + 1) + ". " + namen[i] + " (" + arten[i] + ").");
        }
        System.out.println("=====================");
    }

    static void statistik() {
        int anzahlVermittelbar = 0;
        for (int i = 0; i < namen.length; i++) {
            if (vermittelbar[i]) {
                anzahlVermittelbar++;
            }
        }
        System.out.println("Wir haben: " + namen.length + " Tiere gesamt.");
        System.out.println("Jetzt davon vermittelbar: " + anzahlVermittelbar + ".");
    }

    static void sucheTier() {
        System.out.println("Bitte schribe name Tier: ");
        String tierName = sc.nextLine();
        boolean gefunden = false;
        for (int i = 0; i < namen.length; i++) {
            if (namen[i].equalsIgnoreCase(tierName)) {
                System.out.println("=== Tier Gefunden ===");
                System.out.println("Name: " + namen[i]);
                System.out.println("Art: " + arten[i]);
                System.out.println("Alter: " + alter[i]);
                System.out.println("Vermittelbar: " + (vermittelbar[i] ? "Ja" : "Nein"));
                System.out.println("=====================");
                gefunden = true;
            }
        }
        if (!gefunden) {
            System.out.println("Sorry :( Tier nicht gefunden");
        }
    }
}
