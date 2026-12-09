package tag08.methoden;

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
        
        int futtermenge = Tierheim.berechneFuttermenge(5, 200); 
        
        System.out.println("Benotigtes Futter: " + futtermenge + " Gramm");
        

        // Eigenschaften direjt verandern
        // hund.name = "Kartoffelsalat";
        // hund.alter = -500;

        hund.vorstellen();

        // Getter uafrufen und ruckgabewert speicher 
        String hundename = hund.getName();

        int hundealter = hund.getAlter();
        String katzenname = katze.getName();
        int katzealter = katze.getAlter();

        // Werte ausgeben
        System.out.println(hundename);
        System.out.println(hundealter);

        System.out.println(katzenname);
        System.out.println(katzealter);

        //Alten Namen ausgeben
        System.out.println(hund.getName());

        System.out.println(katze.getName());

        // Neuen Namen setzen
        hund.setName("Sir Wuffington");

        katze.setName("Thunfisch Lord");

        // Neuen Name jetzt ausgeben
        System.out.println(hund.getName());
        System.out.println(katze.getName());

        // Alter verandern
        hund.setAlter(6);

        // Alter verander fur Katze
        katze.setAlter(1);

        // Hund vorstellen lassen
        hund.vorstellen();

        // Katze vorstelen lasen
        katze.vorstellen();

        Hund komischerHund = new Hund("Zombie", -500);

        komischerHund.vorstellen();

        // Test fur die Katze
        katze.setName("Lord Thunfisch");

        System.out.println(katze.getName());

        Katze komischenKatze = new Katze("", -10);

        komischenKatze.vorstellen();

        // Information im Tierheim anzeigen
        Tierheim.hundInformation(hund);
        Tierheim.katzeInformation(katze);
    

        // Test
        // hund.fressenOhneFutter();

        // hund.fressenMitFuter("Kase");

        // hund.fressenMitFutterUndMenge("Hanchen", 200);

        // Methodenuberladung testen
        hund.fressen();

        hund.fressen("Kase");

        hund.fressen("Hanchen", 200);

        // Methoden anhand Signatur unterscheiden
        hund.fressen("Kase");
        hund.fressen(-25);

        // // Reigenfolge der Argumente
        // hund.fressen("Kaseablauf", -150);
        // //hund.fressen(200, "Lachc");


        // Aufrufen der Methode, wo mehrere Methoden enthalten sind
        hund.tagesablauf();
    }
}
