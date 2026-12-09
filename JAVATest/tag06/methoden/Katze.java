package tag06.methoden;

public class Katze {
    // Attribute
    String name;
    int alter;

    // Konstruktor
    public Katze(String name, int alter) {
        this.name = name;
        this.alter = alter;
    }

        
    public void miauen() {
        System.out.println(name + "macht Miu!");
    }

    public void vorstellen() {
        System.out.println(" Hallo ich bin " + name + " und bin " + alter + " Jahre alt!");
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
}
