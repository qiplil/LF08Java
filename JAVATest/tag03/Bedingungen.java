package tag03;

public class Bedingungen {
    public static void main(String[] args) {
        
        // 1. Was ist eine Bedingung?

        System.out.println("=== 1. Bedingungen ===");

        int hunger = 95;

        boolean hatHunger = hunger > 50;

        System.out.println("Hunger: " + hunger + "%");
        System.out.println("Günther hat Hunger: " + hatHunger );

        // 2. IF - Wenn Günther Hunger hat

        // Allgemeinen Aufbau:
        // if (Bedingung){
        //      Anweisung;
        // }

        System.out.println();
        System.out.println("=== 2. If ===");

        int dose = 3;

        if (dose > 0){
            System.out.println("Günther bekommt Futter!");
            System.out.println("Günther hört auf den Hund anzuknabbern!");
        }

        System.out.println("Root besitzt weiterhin das Passwort des Tierheims!");

        // 3. If-Else - Günther bekommt eine Antwort

        // if = wenn
        // else = andernfalls

        // Allgemeine Aufbau:
        // if (Bedingung) {
        //      Anweisung bei true;
        // } else {
        //      Anweisung bei false;
        // }

        System.out.println();
        System.out.println("=== 3. If-Else ===");

        int dosen = 1;

        if (dosen > 0){

            dosen--;

            System.out.println("Günther wurde gefüttert");
            System.out.println("Günther bewertet den Dosensklaven mit 5 Sternen");
            System.out.println("Verbleibenden Dosen: " + dosen);
        
        } else {

            System.out.println("ERROR 404: Futter not found!");
            System.out.println("Günther öffnet ein Support Ticket!");
        }

        // 3. If-Else if-Else - Wie alt ist Mousse?

        // else if = andernfalls, wenn

        System.out.println();
        System.out.println("=== 4. If-Else if-Else ===");

        int alter = 6;

        if (alter < 0) {

            System.out.println("Ungültiges Alter!");
            System.out.println("Ist Mousse ein Zeitreisender?");
        
        } else if (alter == 0) {

            System.out.println("Mousse ist jünger als ein Jahr!");
            System.out.println("Tutorial-Level freigeschalten!");

        } else if (alter >= 10){

            System.out.println("Mousse ist ein Senior Hund!");
            System.out.println("Senior Developer Status erreich!");
        } else {

            System.out.println("Mousse ist " + alter + " Jahre alt.");
            System.out.println("Mousse befindet sich im normalen Spielemodus!");
        }

        // 5. Reihenfolge - Wenn Günther die Weltherrschaft plant

        System.out.println();
        System.out.println("=== 5. Reihenfolge ===");

        int chaosLevel = 65;

        if (chaosLevel >= 90){
            
            System.out.println("Günther hat die Weltherrschaft übernommen!");
            
        } else if (chaosLevel >= 60){
            
            System.out.println("Günther hat den Server runtergefahren!");
        
        } else if (chaosLevel >= 30){
            
            System.out.println("Günther hat alle Tassen runter geworfen!");
        
        } else {
            
            System.out.println("Günther schläft.... vermutlich.");
        
        }

        // 6. Mehrere if oder else if?

        System.out.println();
        System.out.println("=== 6. Mehrere if-Anweisungen ===");

        boolean hungerVorhanden = true;
        boolean mussGassi = true;
        boolean schuhGefressen = true;

        if (hungerVorhanden){
            System.out.println("Mousse braucht Futter!");
        }

        if (mussGassi){
            System.out.println("Mousse muss Gassi gehen!");
        }

        if (schuhGefressen){
            System.out.println("Ich brauche neue Schuhe!");
        }

        // Vergleich mit if-else if- else Kette

        System.out.println("--- Variante mit else if ---");

        if (hungerVorhanden){

            System.out.println("Mousse braucht Futter.");
        
        } else if (mussGassi) {

            System.out.println("Mousse muss Gassi gehen!");
        
        } else if (schuhGefressen){

            System.out.println("Ich brauche neue Schuhe");
        }

        // 7. Logische UND (&&)

        System.out.println();
        System.out.println("=== 7. Logische UND ===");

        boolean istAdmin = true;
        boolean passwortKorrekt = false;

        if (istAdmin && passwortKorrekt) {

            System.out.println("Zugriff erlaubt!");
            System.out.println("Loop startet sein Laufrad mit sudo");
        
        } else {

            System.out.println("Access denied!");
            System.out.println("Loop fragt den Papagei (Echo) nach dem Passwort!");

        }

        // 8. Logische ODER (||)

        System.out.println();
        System.out.println("=== 8. Logische ODER ===");

        boolean katzeAufServer = false;
        boolean kabelAngeknabbert = true;

        if (katzeAufServer || kabelAngeknabbert) {

            System.out.println("IT-ALARM!");
            System.out.println("Der Admin weint leise in der Ecke!");

        } else {

            System.out.println("Die Systeme funktionieren!");
            System.out.println("Das ist sehr verdächtig.");

        }

        // 9. Logische NICHT (!)

        System.out.println();
        System.out.println("=== 9. Logische NICHT ===");

        boolean istDreckig = false;

        if (!istDreckig){

            System.out.println("Mousse darf auf das Sofa!");
        
        } else {

            System.out.println("Zugriff aufs Sofa wurde verweigert!");
            System.out.println("Bitte zuerst Mousse.exe reinigen!");

        }

        // 10. Strings vergleichen

        // equals() = ist gleich

        System.out.println();
        System.out.println("=== 10. Strings vergleichen ===");

        String art = "Hamster";

        if (art.equals("Katze")){

            System.out.println("Miau! Fütter mich!");
        
        } else if (art.equals("Hund")){

            System.out.println("Wuff! Ball! Ball! Ball!");

        } else if (art.equalsIgnoreCase("HAmster")){

            System.out.println("sudo install Sonnenblumenkerne");
        
        } else {

            System.out.println("ERROR 404: Tierart not found!");
        }
    }
}
