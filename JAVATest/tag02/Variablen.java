package tag02;

public class Variablen {
    public static void main(String[] args){
        System.out.println("Root");

        // String bedeutet Zeichenkette, tierName ist ein selbst gewählter Name
        // = weist den Wert rechts der Variable links zu
        // Deklaration: Typ und Name festgelegt
        // Initialisierung: erste Wert
        String tierName = "Root";
        System.out.println(tierName);   // Wert der Variable aus = Root
        System.out.println("tierName"); // fester Text durch "" wird als tierName zurückgegeben
        System.out.println("Name: " + tierName);    // Name: Root | + verbindet hier Texte

        // Wir ersetzen den bisherigen Wert. !!! Der Typ schreiben wir nicht erneut!!!
        tierName = "Java";
        System.out.println("Neuer Name: " + tierName);

        // int steht für ganze Zahlen
        int alter = 4;
        System.out.println("Gestern war er " + alter + " Jahre alt.");
        // Geburtstag kann einen Wert verändern
        alter = alter + 1;  // erst wird rechts gerechnet und dann in links gespeichert (4 + 1 = 5)
        System.out.println("Heute ist " + tierName  + " " + alter + " Jahre alt.");

        // Deklaration und Zuweisung können auch getrennt erfolgen
        int anzahlTiere;
        anzahlTiere = 12;
        System.out.println(anzahlTiere);
    }
}