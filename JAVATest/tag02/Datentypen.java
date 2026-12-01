package tag02;
import java.math.BigDecimal;

public class Datentypen {
    public static void main(String[] args) {
        String name = "Root";
        int alter = 7;
        double gewicht = 6.5;
        char gehege = 'A';
        boolean vermittelt = false;

        System.out.println("Name: " + name);
        System.out.println("Alter: " + alter);
        System.out.println("Gewicht: " + gewicht + " kg");
        System.out.println("Gehege: " + gehege);
        System.out.println("Vermittelt: " + vermittelt);

        // Andere Datentypen die verwendet werden können
        byte kleinZahl = 100; // -128 bis 127
        short mittelZahl = 30000; // -32.768 bis 32.767
        long grosseZahl = 30000000000L; // Sehr große Zahlen
        float messwert = 4.2f; // Gleitkommazahl mit einfacher Genauigkeit mit 7 deziimalstellen
        System.out.println(kleinZahl + ", " + mittelZahl + ", " + grosseZahl + ", " + messwert);

        // final: Nach der ersten Zuweisung nicht erneut yuweisen
        final int tageProWoche = 7;
        System.out.println(tageProWoche);

        // Für Geldbeträge ist es besser BigDecimal zu verwenden, da double und float Rundungsfehler haben können
        double zahl1 = 0.1;
        double zahl2 = 0.2;
        System.out.println(zahl1 + zahl2); // Ausgabe: 0.30000000000000004

        // Bessere Alternative: BigDecimal
        BigDecimal zahl3 = new BigDecimal("0.1");
        BigDecimal zahl4 = new BigDecimal("0.2");

        BigDecimal ergebnis = zahl3.add(zahl4); // Addieren (+)
        System.out.println(ergebnis); // Ausgabe: 0.3

        BigDecimal ergebnis2 = zahl3.subtract(zahl4); // Subtrahieren (-)
        System.out.println(ergebnis2); // Ausgabe: -0.1

        BigDecimal ergebnis3 = zahl3.multiply(zahl4); // Multiplizieren (*)
        System.out.println(ergebnis3); // Ausgabe: 0.02

        BigDecimal ergebnis4 = zahl3.divide(zahl4); // Dividieren (/)
        System.out.println(ergebnis4); // Ausgabe: 0.5  
    }
}
