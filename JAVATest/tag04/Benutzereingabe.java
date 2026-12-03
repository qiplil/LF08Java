package tag04;

// 1. Schritt um den Scanner zu benutzen
import java.util.Scanner;

public class Benutzereingabe {
    public static void main(String[] args) {
    // 1. Was ist ein Scanner?
    Scanner scanner = new Scanner (System.in);
    // Scanner           = Der Datentyp unserer Variablen
    // scanner           = Der Name unserer Variablen (Dürften da auch einen anderen nutzen)
    // =                 = Wiest der Variablen den Ewert zu
    // new Scanner (...) = Estellt ein Scanner Objekt
    // System.in         = Die Standardeingabe unseres Programmes
    
    // 2. Unsere erste Benutzereingabe
    /*
    System.out.println("==== 2. Erste Benutzereingabe ====");

    System.out.println("Your Name?");

    String benutzer = scanner.nextLine();

    System.out.println("Hello " + benutzer + "!");
    */

    // 3. Texte Einlesen -> nextLine()

    // System.out.println();
    // System.out.println("=== 3. Texte Einlesen (Tieraufname) ===");

    // System.out.print("Name your Tier? ");
    // String name = scanner.nextLine();

    // System.out.print("Welche Tierart? ");
    // String art = scanner.nextLine();

    // System.out.println("Name: " + name);
    // System.out.println("Tierart: " + art);

    // nextLine() = Text mit Trennzeichen akzeptiert
    // next() = nur ein Wort/ Zeichen bis zum Trennzeichen (Bsp.: Leerzeichen)
    
    // 4. Zahlen einlesen -> nextInt

    // System.out.println();
    // System.out.println(" === 4. Zahlen einlese ===");

    // System.out.print("Wie alt bist du? ");
    // int alter = scanner.nextInt();

    // scanner.nextLine();

    // System.out.println("Ich bin " + alter + " Jahre alt");

    // 5. Die nextLine() Falle

    // System.out.println();
    // System.out.println(" === 5. Die nextLine() Falle ===");

    // System.out.print("Wie viele Tiere werden aufgenommen? ");
    // int anzahl = scanner.nextInt();

    // scanner.nextLine();

    // System.out.print("Wie viele Futter wird benotigt? ");
    // String futter = scanner.nextLine();

    // System.out.println("Anzahl der Tiere: " + anzahl);
    // System.out.println("Futtermenge: " + futter);

    // 6. Eingabe Prufen

    System.out.println();
    System.out.println(" === 6. Eingabe Prufen ===");

    System.out.print("Wie alt ist dein Hund? ");
    int hund = scanner.nextInt();

    scanner.nextLine();

    if (hund < 0) {
        System.out.println("Ungultigest Alter!");
        System.out.println("Dein Hund ist noch auf Zeitreise!");
    } else if (hund == 0) {
        System.out.println("Dein Hund ist ein Welpe im kampfmodus!");
    } else if (hund >= 10) {
        System.out.println("Senior Developer Status erreicht!");
    } else {
        System.out.println("Dein Hund lebt sien bestes Leben gerade!");
    }
    }
}
