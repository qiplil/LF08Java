package aufgaben;

public class Aufg2 {
    public static void main(String[] args) {
        String id = "0081";
        String name = "Indiana";
        String aktuellerStandort = "Verlorener Tempel";
        int alter = 35;
        int level = 12;
        int gold = 350;
        float rucksackgewicht = 8.5f;
        double lebensenergie = 92.75;
        char abenteuerrang = 'A';
        boolean schatzkarte = true;
        boolean schatzGefunden = false;
        boolean falleAusgelöst = false;

        System.out.println("========================================");
        System.out.println("       DIE SUCHE NACH DEM SCHATZ        ");
        System.out.println("========================================");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Aktueller Standort: " + aktuellerStandort);
        System.out.println("Alter: " + alter + " Jahre");
        System.out.println("Level: " + level);
        System.out.println("Gold: " + gold + " Münzen");
        System.out.println("Rucksackgewicht: " + rucksackgewicht + " kg");
        System.out.println("Lebensenergie: " + lebensenergie + "%");
        System.out.println("Abenteuerrang: " + abenteuerrang);
        System.out.println("Schatzkarte: " + schatzkarte);
        System.out.println("Schatz gefunden: " + schatzGefunden);
        System.out.println("Falle ausgelöst: " + falleAusgelöst);

        level = level + 2;
        gold = gold + 500;
        rucksackgewicht = rucksackgewicht + 3.5f;
        lebensenergie = lebensenergie - 25.0;
        aktuellerStandort = "Geheime Schatzkammer";
        schatzGefunden = true;
        falleAusgelöst = true;
        abenteuerrang = 'S';

        System.out.println("========================================");
        System.out.println("       DIE SUCHE NACH DEM SCHATZ        ");
        System.out.println("========================================");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Aktueller Standort: " + aktuellerStandort);
        System.out.println("Alter: " + alter + " Jahre");
        System.out.println("Level: " + level);
        System.out.println("Gold: " + gold + " Münzen");
        System.out.println("Rucksackgewicht: " + rucksackgewicht + " kg");
        System.out.println("Lebensenergie: " + lebensenergie + "%");
        System.out.println("Abenteuerrang: " + abenteuerrang);
        System.out.println("Schatzkarte: " + schatzkarte);
        System.out.println("Schatz gefunden: " + schatzGefunden);
        System.out.println("Falle ausgelöst: " + falleAusgelöst);
        System.out.println("========================================");
        System.out.println("             SCHATZ GEFUNDEN            ");
        System.out.println("           LEVEL AUFGESTIEGEN           ");
        System.out.println("          ABENTEUER BESTANDEN           ");
        System.out.println("========================================");
    }
}
