package tag03;

public class File {
    public static void les1() {
        // 6. if or else if

        System.out.println();
        System.out.println("=== 6. Mehrere if-anweisungen ==");

        boolean hungerVorhanden = true;
        boolean mussGassi = true;
        boolean schuhGefressen = true;

        if (hungerVorhanden) {
            System.out.println("Musse braucht Futter!");
        }

        if (mussGassi) {
            System.out.println("Mousse muss Gassi gehen!");
        }

        if (schuhGefressen) {
            System.out.println("Ich brauche neue Schuhe!");
        }

        // Vergleich mit if-else if- else Kette

        System.out.println("--- Variantemit else if ----");

        if (hungerVorhanden) {
            System.out.println("Mousse braucht Futter.");
        } else if (mussGassi) {
            System.out.println("Mousse muss Gassi gehen!");
        } else if (schuhGefressen) {
            System.out.println("Ich brauche neue Schuhe");
        }

        // 7. Logische UND (&&)
        
        System.out.println();
        System.out.println("=== 7. Logische UND (&&) ===");

        boolean istAdmin = true;
        boolean passwortKorrekt = false;

        if (istAdmin && passwortKorrekt) {
            System.out.println("Zugriff erlaubt!");
            System.out.println("Loop startet sein Laufrad mit sudo");

        } else {
            
            System.out.println("Access deneid!");
            System.out.println("Loop fragt den Papagei (Echo) nach dem Passwort!");

        }

        // 8. Logische ODER (||)

        System.out.println();
        System.out.println(" === 8. Logische ODER (||) ===");

        boolean katzeAufServer = true;
        boolean kabelAngeknabbert = false;

        if (katzeAufServer || kabelAngeknabbert) {
            System.out.println("IT-ALARM!");
            System.out.println("Der Admin wient leise in der Ecke!");
        
        } else {

            System.out.println("Die Systeme funktionieren!");
            System.out.println("Das ist sehr verdachtig.");
        }

        // 9.


        // 10. Strings vergliechen

        // equals() = ist gleich

        System.out.println();
        System.out.println("==== 10 ====");

        String art = "Hamster";

        if (art.equals("Katze")) {
            System.out.println("Miau! Futter mich!");

        } else if (art.equals("Hund")){

            System.out.println("Wuff! Ball! Ball! Ball!");

        } else if (art.equalsIgnoreCase("HAmster")) {

            System.out.println("sudo install Sonnenblumenkerne");

        } else {

            System.out.println("ERROR 404: Tierart not found!");
        }

    }

    public static void main(String[] args) {
        les1();
    }
}
