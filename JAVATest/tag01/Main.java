package tag01;

// public bedeutet öffentlich zugänglich
// class leitet eine Klassendekleration ein
// MAIN ist unser selbstgewählter Klassenname
public class Main{

    // public -> öffentlich zugänglich
    // static -> ohne Objekt der Klasse aufrufbar
    // void -> kein Rückgabewert an den Aufrufer
    // main -> Name unserer klassischen Einstiegsmethode
    // String[]args -> kann Startargument als Texte aufnehmen
    public static void main(String[] args) {

        // System -> ist eine vorhandene Java Klasse
        // out -> ist der Standart Ausgabestrom
        // println -> gibt Wert/Text us und beendet die Zeile
        System.out.println("Hallo Welt!");
        
        // Mehrere Anweisungen = SEQUENZ
        System.out.println("Java ist ein Hund!");
        System.out.println("Root ist eine Katze!");
        System.out.println("Loop ist ein Hamster!");

        // PRINT und PRINTLN
        // print beendet die Zeile NICHT automatisch
        System.out.print("Name: ");
        //println beendet die Zeile nach der Ausgabe
        System.out.println("Root");

        // LEERZEILEN und LESBARKEIT
        // Ein leere println Anweisung beendet die aktuelle Zeile und es entsteht eine Leerzeile
        System.out.println();
        System.out.println("==========================");
        System.out.println("     TIERHEIM - NEWS      ");
        System.out.println("==========================");
        System.out.println("Root wurde vom Server entfernt");

        // KOMMENTARE
        // das ist ein einzeiliger Kommentar
        /*
        Das ist ein
        Mehrzeiliger
        Kommentar
        */
        // Auskommentieren = STRG + #

        // Speichern = STRG + S

        // Rückgängig machen = STRG + Z

        // Kopieren = STRG + C

        // Einfügen = STRG + V

    }
}