package tag06.methoden;

public class Main {
    public static void main(String[] args) {
        
        Tierheim.oeffnungszeiten();
        Hund hund = new Hund("Mousse", 6);

        Katze katze = new Katze("Gunter", 1);


        hund.vorstellen();
        hund.bellen();

        katze.vorstellen();
        katze.miauen();

        katze.miauen();

        for (int i = 0; i < 5; i++) {
            hund.bellen();
        }

        // Methodenaufruf mit Argument
        // Argument
        // .... steht beim Methodenaufruf
        // hund.fressen("Hahnchen"); -> Hahnchen = das Argument
        hund.fressen("Hahnchen");
        hund.fressen("Kase");
        hund.fressen("Die ");

        katze.fuettern("Thunfisch", 30);
        // !!! Reihenfolge muss unebdingt beachten werden !!!

        katze.betreuen("Peter", 30, true);
        katze.betreuen("Ralf", 45, true);
        katze.betreuen("Ann", 15, false);

        // Methode aufrufen zum Eigenschaften verandern
        hund.geburstag();
        hund.geburstag();

        // 1. Methodenaufruf
        // int futtermenge = neu angelegte Variable
        // Klatze = Klasse / Datei
        // berechneFuttermenge = ist unsere Rechnung
        // 5 und 200 = Argumente
        
        int futtermenge = Katze.berechneFuttermenge(5, 200); 
        
        System.out.println("Benotigtes Futter: " + futtermenge + " Gramm");
        
    }
}
