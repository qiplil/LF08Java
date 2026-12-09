package tag05;
import java.util.Scanner;


public class VerlorenTempel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean artefact = false;
        String teamate = "Gunter"; // Nado li mne zapisivat ego harakteristiki? (0 motivation and 100 samouverenost)
        String[] backpack = {"Notebook", "Rusty Sword", "Freaky Treasure Map", "Book: Java Basic", "Gunter"};
        

        // Level 1

        int sec = 5;
        while (sec > 0) {
            System.out.println("Steinkugel erreicht dich in: " + sec);
            sec--;
            continue;
        }
        System.out.println("DU BIST ENTKOMMEN!");

        // Level 2

        System.out.println("Please enter Password:");
        int versuh = 0;
        int password = 0;
        do {
            password = scanner.nextInt();
            versuh += 1;
            System.out.println("Deine Antwort: " + password);
            
            if (password != 42) {
                System.out.println("Try one more:");
                System.out.println("Falsch! Die Tür bleibt geschlossen.");
            }

        } while (password != 42);
        if (password == 42 && versuh >= 3) {
            System.out.println("YOU FINALY DO IT!!!");
            System.out.println("Oh, bloody hell, you are really getting on my nerves!");
            System.out.println("Is it really that hard to remember just two digits: 42?");
            System.out.println("Is it that difficult?");
            System.out.println("***You walked through the door ages ago, and yet you can still hear grumbling about the number 42 from somewhere far off.***");
            System.out.println("Benötigte Versuche: " + versuh);
        } else if (password == 42) {
            System.out.println("Die antike Tür öffnet sich.");
            System.out.println("Benötigte Versuche: " + versuh);
        }
        
        // Level 3
        

    }

    
}
