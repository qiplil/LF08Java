package tag08.methoden;

public class Tierheim {

    // Klassenmethode 
    public static void oeffnungszeiten() {

        System.out.println("=== Offnungzeit ===");
        System.out.println("Montag bis Freitag");
        System.out.println("08:00 bis 18:00 Uhr");
        System.out.println("Gunter arbeitet grundsatzlich nicht");
    }
    // Methode konnen auch Ruckgabenwerte haben - return
    public static int berechneFuttermenge(int tiere, int grammProTier) {
    // public = offentlich zuganglich
    // static = Klassenbethode
    // int = Ruckgabetyp
    // berechnefuttermenge = Methodename
    // int tiere = Erste Parameter
    // int grammProTier = Zweites Parameter

        // Berechnung die wir durchfuhren
        int gesamt = tiere * grammProTier;  // 5 * 200 = 1000

        return gesamt;
        // = gibt uns das Ergebnis zuruck

    }

    // Informationen uber einen Hund ausgeben
    public static void hundInformation(Hund hund) {
        System.out.println("=== Hundeakte ===");

        System.out.println("Name: " + hund.getName());

        System.out.println("Alter: " + hund.getAlter());
    }

    // Informaion uber eine Katze
    public static void katzeInformation(Katze katze) {
        System.out.println("=== Katzehakte ===");

        System.out.println("Name: " + katze.getName());
        
        System.out.println("Alter: " + katze.getAlter());
    }
}
