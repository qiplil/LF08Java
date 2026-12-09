package tag07.methoden;

public class Hund {
    
    // Attribute
    // String name;
    // int alter;

    // Datenkapselung mit private
    // ... beduetet, dass wir den direkten zugriff auf unsere daten einschranken und konrollieren konnen.
    private String name;
    private int alter;

    // Konstruktor
    // public Hund(String name, int alter) {
    //     this.name = name;
    //     this.alter = alter;
    // }

    // Konstrukrt verbesser
    public Hund(String name, int alter) {

        // Standatwerte festlegen
        this.name = "Unbekant";
        this.alter = 0;

        // Setter mit Validierung verweden
        setName(name);
        setAlter(alter);
    }

        
    public void bellen() {
        System.out.println(name + "macht Wuff!");
    }

    public void vorstellen() {
        System.out.println("Hallo ich bin " + name + " und bin " + alter + " Jahre alt!");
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

    // Setter - Verandert den Namen unseres Hundes
    // public void setName(String name) {
    // public -> von ausen aufrufbar
    // void -> kein Ruckgabewert
    // setName -> Name unserer Methode
    // String name -> Parameter fur den neuen Namen
    

    //     this.name = name;
    //     // this.name = name; -> Speichert den neuen Namen
    //     // this.name -> Attribute des Objects
    //     // name -> Ubergebener Parameter
    // }

    // Setter - Verandert des alter unseres Hundes
    // public void setAlter(int alter) {

    //     this.alter = alter;
    // }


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
            System.out.println("Auch ein Hund braucht einen Namen");
        } 

    }

    // Setter mit validirung
    // Validierung
    // ... bedeutet, wir uberrufen, ob ein Wert unseren
    // Auforderungen entspricht
    public void setAlter(int alter) {

        // Uberprufen ob es ein gultiges Alter ist
        if (alter >= 0 && alter <= 32) {
            // Gultiger Wert wird gespeichert
            this.alter = alter;
        
        } else {

            // Ungultiger wert wird nicht gespeichert
            System.out.println("Ungultiges Alter!");
            System.out.println("Zietreisen sind verboten!");
        }

    }
}
