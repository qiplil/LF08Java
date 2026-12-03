package aufgaben;
import java.util.Scanner;

public class Hackert4 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner (System.in);

    // Chart 1
    System.out.println("Your HackerName?");
    String hackerName = scanner.nextLine();
    
    System.out.println("Your age?");
    int age = scanner.nextInt();
    scanner.nextLine();
    
    System.out.println("Your Hacker lvl?");
    int hacklvl = scanner.nextInt();
    scanner.nextLine();

    System.out.println("How much money u have?");
    double money = scanner.nextDouble();
    scanner.nextLine();

    System.out.println("What about energie?");
    int energie = scanner.nextInt();
    scanner.nextLine();

    System.out.println("Are u admin?");
    boolean adminstatus = scanner.nextBoolean();
    scanner.nextLine();

    System.out.println();
    System.out.println("INITIALIZING TERMINAL ...");
    System.out.println("LOADING JAVA.EXE ...");
    System.out.println("DOWNLOADING MORE RAM ...");
    System.out.println("Hacker name: " + hackerName);
    System.out.println("Alter: " + age);
    System.out.println("Hacker lvl: " + hacklvl);
    System.out.println("Money: " + money);
    System.out.println("Energy-Drinks: " + energie);
    System.out.println("Admin? " + adminstatus);
    System.out.println();
    System.out.println("Welcome, " + hackerName);
    System.out.println("Deine IP-Adresse wurde von einer Gummiente verschlüsselt.");

    // Chart 2
    System.out.println("What your secret pass?");
    String truepass = "NullPointer1337";
    String enterpass = scanner.nextLine();

    if (enterpass.equals(truepass) && age >= 18 && hacklvl >= 1 && hacklvl <= 10) {
        System.out.println("ACCESS GRANTED!");
        System.out.println("Willkommen im geheimen Netzwerk.");
    } else {
        System.out.println("ACCESS DENIED!");
        System.out.println("Bitte versuche es mit einer Karriere im Drucker-Support.");
        return;
    }

    // Chart 3
    System.out.println("-------------------------------------------------------------");
    System.out.println("Nr.  Mission                  Min. Level    Belohnung        ");
    System.out.println("-------------------------------------------------------------");
    System.out.println("1    Passwort-Rätsel               1         100 Credits     ");
    System.out.println("2    Bug-Jagd                      3         250 Credits     ");
    System.out.println("3    Firewall-Labyrinth            5         500 Credits     ");
    System.out.println("4    Operation Gummiente           8        1000 Credits     ");
    System.out.println("-------------------------------------------------------------");
    System.out.println();
    System.out.println("What mission you choice?");
    int missionNum = scanner.nextInt();
    scanner.nextLine();

    String missionName = "";
    int requiredLevel = 0;
    int reward = 0;

    if (missionNum == 1) {
        missionName = "Miss 1";
        requiredLevel = 1;
        reward = 100;
    } else if (missionNum == 2) {
        missionName = "Miss 2";
        requiredLevel = 3;
        reward = 250;
    } else if (missionNum == 3) {
        missionName = "Miss 3";
        requiredLevel = 5;
        reward = 500;
    } else if (missionNum == 4) {
        missionName = "Miss 4";
        requiredLevel = 8;
        reward = 1000;
    }

    if (reward == 0) {
        System.out.println("ERROR 404");
        return;
    } else if (hacklvl < requiredLevel) {
        System.out.println("ACCESS DENIED: Dein Hacker-Level ist zu niedrig.");
        System.out.println("Bitte absolviere zuerst das YouTube-Tutorial.");
        return;
    } else {
        System.out.println("[OK]");
    }

    // Chart 4

    if (energie < 0) {
        System.out.println("ERROR");
        return;
    } if (money < 0) {
        System.out.println("ERROR");
        return;
    } 
    int getraenkeKosten = energie * 3;
    int gesamtKosten = getraenkeKosten + 50;

    if (money < gesamtKosten) {
        System.out.println("ERROR 402: Nicht genügend Credits.");
        System.out.println("Dein Hacker-Abo wurde gekündigt.");
        return;
    }
    int gewinn = reward - gesamtKosten;
    double neuesGuthaben = money + gewinn;
    System.out.println("New Balance: " + neuesGuthaben);

    }
}
