package tag06.methoden;

public class Hund {
    
    // Attribute
    String name;
    int alter;

    // Konstruktor
    public Hund(String name, int alter) {
        this.name = name;
        this.alter = alter;
    }

        
    public void bellen() {
        System.out.println(name + "macht Wuff!");
    }

    public void vorstellen() {
        System.out.println(" Hallo ich bin " + name + " und bin " + alter + " Jahre alt!");
    }

    public void schlafen() {
        System.out.println(name + " schlaft!");
        System.out.println("Bitte nicht storen!");
    }

    // Methoden mit Parametern
    // Parameter
    // ... steht in er tatsachlichen Methodendefintion drin
    public void fressen(String futter) {
        // String futter -> Parameter
        System.out.println(name + " frisst " + futter);
    }

    // Methoden konnen Attribute verandern
    public void geburstag() {
        alter++;
        System.out.println(name + " hat Geburstag!");

        System.out.println("Neues Alter: " + alter);
    }
}
