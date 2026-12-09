package gunter;

public class Futtersklave {
    // Atribute
    String name;
    int geld;
    int nerven;
    int futterDosen;

    public Futtersklave(String name, int geld) {
        this.name = name;
        this.geld = geld;
        nerven = 100;
        futterDosen = 5;
    }

    public void statusAnzeigen() {
        System.out.println("--- Status: Futtersklave ---");
        System.out.println("Name: " + name);
        System.out.println("Geld: " + geld + " Euro");
        System.out.println("Nerven: " + nerven);
        System.out.println("Futterdosen: " + futterDosen);
    }

    public int futterKaufen(int anzahl, int preisProDose) {
        int gesamtpreis = anzahl * preisProDose;
        if (this.geld >= gesamtpreis) {
            this.geld -= gesamtpreis;
            this.futterDosen += anzahl;
            System.out.println(this.name + " kauft " + anzahl + " Dosen Katzenfutter.");
            System.out.println("Kosten: " + gesamtpreis + " Euro");
            System.out.println("Verbleibendes Geld: " + this.geld + " Euro");
        } else {
            System.out.println("ERROR 402: Futtersklave finanziell erschöpft.");
        }
        return this.geld;
    }

}
