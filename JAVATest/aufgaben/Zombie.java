package aufgaben;

public class Zombie {
    public static void main(String[] args) {
        String spielerName = "Captain NullPointer";
        int hp = 100;
        int hunger = 90;
        int energie = 80;
        int zombieAnzahl = 0;
        int konserven = 1;
        int kaffee = 5;
        int ueberlebende = 4;
        int batterie = 75;

        boolean istInfiziert      = false;
        boolean hatSchluessel     = true;
        boolean tuerVerriegelt    = true;
        boolean generatorAktiv    = true;
        boolean wlanVerfuegbar    = true;

        System.out.println();
        System.out.println("Player: " + spielerName + " | HP: " + hp + " |");


        // Aufgabe 2
        /*
        if (zombieAnzahl > 0) {
            System.out.println("ALARM! ZOMBIE COMING!");
        }
        if (hunger > 70) {
            System.out.println("YOU NEED FOOD!");
        }
        if (!wlanVerfuegbar) {
            System.out.println("We lost our civilization :(");
        }
        System.out.println("Survive Programm Working..."); 
        */

        // Aufgabe 3
        /*
        if (konserven > 0) {
            konserven--;
            System.out.println("Konserven left: " + konserven);
            System.out.println("The ravioli have been eaten. Humanity has been restored!");
        } else {
            System.out.println("ERROR 404: NO FOOD!");
            System.out.println("Practicant started nervous");
        }
        */

        // Aufgabe 4
        /* 
        if (hp < 0 || hp > 100) {
            System.out.println("Cheatcode DETECTED");
        } else if (hp == 0) {
            System.out.println("GAME OVER");
        } else if (hp < 25) {
            System.out.println("Critical condition!");
        } else if (hp < 50) {
            System.out.println("U need restore in Tavern");
        } else if (hp < 80) {
            System.out.println("67");
        } else {
            System.out.println("U looks good bruh!");
        }
        */
        
        // Aufgabe 5
        /* 
        if (!istInfiziert && hatSchluessel && zombieAnzahl == 0) {
            System.out.println("Access granted. Welcome to the bunker!");
            tuerVerriegelt = false;
        } else {
            System.out.println("NO ENTRY!");
            System.out.println("Please contact your zombie administrator.");
            tuerVerriegelt = true;
        } 
        System.out.println("Door in bunker: " + tuerVerriegelt);
        */

        // Aufgabe 6
        /* 
        if (zombieAnzahl > 10 || !generatorAktiv || batterie < 20) {
            System.out.println("ALARM ALARM ALARM");
            System.out.println("Please keep your panic professional.");
        } else {
            System.out.println("It’s very quiet. It’s a bit suspicious.");
        }
        */

        // Aufgabe 7
        /* 
        if (!istInfiziert) {
            System.out.println("Human detected...");
        } else {
            System.out.println("Zombie detected!");
        }
        */

        // Aufgabe 8
        /*
        String zombieTyp = "Programmierer";

        if (zombieTyp.equals("Standart")) {
            System.out.println("Usual Zombie find");
        } else if (zombieTyp.equals("Sprinter")) {
            System.out.println("Fast zombie");
        } else if (zombieTyp.equals("Programmierer")) {
            System.out.println("Zombie proger");
        } else if (zombieTyp.equals("Manager")) {
            System.out.println("Manager zombdie");
        } else if (zombieTyp.equals("Prartikant")) {
            System.out.println("Zobie delet server");
        } else if (zombieTyp.equals("Endboss")) {
            System.out.println("Old Zombie");
        } else {
            System.out.println("Unknowen zombie type");
        }
        */

        // Aufgabe 9

        // WORK IN PROGRESS
    } 
}
