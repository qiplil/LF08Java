package tag07.methoden;

public class Katze {
    // Attribute
    // String name;
    // int alter;

    private String name;
    private int alter;

    // Konstruktor
    // public Katze(String name, int alter) {
    //     this.name = name;
    //     this.alter = alter;
    // }

    public Katze(String name, int alter) {

        // Standatwerte festlegen
        this.name = "Unbekant";
        this.alter = 0;

        // Setter mit Validierung verweden
        setName(name);
        setAlter(alter);
    }

        
    public void miauen() {
        System.out.println(name + "macht Miu!");
    }

    public void vorstellen() {
        System.out.println("Hallo ich bin " + name + " und bin " + alter + " Jahre alt!");
    }

    public void fuettern(String futter, int menge) {
        System.out.println(name + " bekommt " + menge + " Gramm " + futter);
    }

    public void betreuen(String futterSklave, int  minuten, boolean streicheln) {

        System.out.println(futterSklave + " bretreut " + name);

        System.out.println("Dauer: " + minuten + " Minuten");
        if (streicheln) {
            System.out.println(name + " wird gestreichelt");
        } else {
            System.out.println(name + " hat keine Lust auf dich!");
        }
    }

    // Getter erstellen -> git uns den Namen unseres Hundes zuruck
    public String getName() {
    // public -> von ausen aufrufbar
    // String -> Datentyp des Ruckgabewertes
    // getName -> Name unsere Methode
    // () -> keine parameter notwendig


        return name;
        // return name; -> gibt den Namen zuruck
    }

    // Getter - gibt das Alter unseres Hundes zuruck
    public int getAlter() {


        return alter;
    }

    // Setter Validierung des Namens
    public void setName(String name) {

        // Uberprufen ob ein Name vorhanden ist
        if (name != null && !name.isBlank()) {
        // null -> keine Objectrefernz vorhanden (leer)
        // isBlank() -> pruft ob leere Text oder nur Leerraum

            //Name gespeichert
            this.name = name;
        } else {
            
            System.out.println("Der Name darf nicht leer sein!");
            System.out.println("Auch ein Katze braucht einen Namen");
        } 

    }

    // Setter mit validirung
    // Validierung
    // ... bedeutet, wir uberrufen, ob ein Wert unseren
    // Auforderungen entspricht
    public void setAlter(int alter) {

        // Uberprufen ob es ein gultiges Alter ist
        if (alter >= 0 && alter <= 39) {
            // Gultiger Wert wird gespeichert
            this.alter = alter;
        
        } else {

            // Ungultiger wert wird nicht gespeichert
            System.out.println("Ungultiges Alter!");
            System.out.println("Zietreisen sind verboten!");
        }

    }

}
