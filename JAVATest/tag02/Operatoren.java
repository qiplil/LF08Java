package tag02;

public class Operatoren {
    public static void main(String[] args){
        // 1. EVA Prinzip

        /*
        E = Eingabe
        V = Verarbeitung
        A = Ausgabe
    
        */

        // E = Eingabe

        int hunde = 12;
        int portionGramm = 400;

        final int TAGE_PRO_WOCHE = 7;

        final double GRAMM_PRO_KILO = 1000.0;

        // V = Verarbeitet

        // Wir multiplizieren die Anzahl der Hunde mit der täglichen Futtermenge pro Hund ( 12 * 400 = 4800 Gramm)

        int tagesBedarf = hunde * portionGramm; 

        // Bedarf für eine Woche (4800 * 7 = 33600 Gramm)

        int wochenBedarf = tagesBedarf * TAGE_PRO_WOCHE;

        // Gramm in Kilogramm umrechen
        // 1000 Gramm = 1kg
        // 33600 / 1000.0 = 33.6

        double wochenBedarfKG = wochenBedarf / GRAMM_PRO_KILO;

        double tagesBedarfKG = tagesBedarf / GRAMM_PRO_KILO;

        // A = Ausgabe

        System.out.println("=== FUTTERRECHNER ===");
        System.out.println();

        System.out.println("Anzahl Hunde: " + hunde);

        System.out.println("Portion pro Hund: " + portionGramm + " g");

        System.out.println("Tagesbedarf: " + tagesBedarf + " g");

        System.out.println("Tagesbedarf: " + tagesBedarfKG + " kg");

        System.out.println("Wochenbedarf: " + wochenBedarf + " g");

        System.out.println("Wochenbedarf: " + wochenBedarfKG + " kg");

        // 2. Arithmetischen Operatoren

        System.out.println();
        System.out.println("=== RECHENOPERATOREN ===");

        int a = 7;
        int b= 2;
        

        // Addition (+)
        int summe = a + b;
        System.out.println("Addition: " + summe);

        // Subtraktion (-)
        int differenz = a - b;
        System.out.println("Subtraktion: " + differenz);

        // Mutliplikation (*)
        int produkt = a * b;
        System.out.println("Multiplikation: " + produkt);

        // Division (/)
        // Ganzzahlendivision
        int quotient = a / b;
        System.out.println("Ganzzahlendivision: " + quotient);

        // Gleitkommadivision
        double c = 2.0;
        double genauesErgebnis = a / c;
        double ungenauesErgebnis = a / b;
        System.out.println("Gleitkommadivision: " + genauesErgebnis);   // 
        System.out.println("Gleitkommadivision: " + ungenauesErgebnis);

        // int 7 -> double = 7.0

        // Modulo (%)
        int rest = a % b;
        System.out.println("Rest der Division: " + rest);

        // 3. Operatorenreihenfolge

        // Java folgt den mathematischen Regeln:
        // 1. Klammern
        // 2. Mulitplikation, Division und Modulo
        // 3. Addition und Subtraktion

        // Operatoren derselben Rangstufe werden bei diesen Rechenoperationen von links nach rechts gruppiert

        System.out.println();
        System.out.println("=== Operatorenfolge ===");

        int rechnung1 = 2 + 3 * 4;
        // Java rechnet: 3 * 4 = 12 + 2 = 14
        System.out.println("Ohne Klammern: " + rechnung1);

        int rechnung2 = (2 + 3) * 4;
        // Java rechnet: 2 + 3 = 5 * 4 = 20
        System.out.println("Mit Klammern: " + rechnung2);

        int rechnung3 = 20 / 5 * 2;
        // Java rechnet: 20 / 5 = 4 * 2 = 8
        System.out.println("Gleicher Rang: " + rechnung3);

        // 4. Zuweisungsoperatoren

        System.out.println();
        System.out.println("=== Zuweisungsoperatoren ===");

        // Einfache Zuweisung (=)
        int futterVorrat = 10000;
        System.out.println("Anfangsvorrat: " + futterVorrat + " g");

        // Addieren und Zuweisen (+=)
        // lange Schreibweise-> futterVorrat = futterVorrat + 5000;

        futterVorrat += 5000;
        System.out.println("Nach der Lieferung: " + futterVorrat + " g");

        // Subtraktion und Zuweisung (-=)
        // lange Schreibweise-> futterVorrat = futterVorrat - tagesBedarf;

        futterVorrat -= tagesBedarf;
        System.out.println("Nach Fütterung: " + futterVorrat + " g");

        // Multiplikation und Zuweisung
        int bestellMenge = 5000;
        bestellMenge *= 2;

        System.out.println("Verdoppelte Bestellung: " + bestellMenge + " g");

        // selbe für Division, Exponenten und Modulo!!!

        // 5. Inkrement und Dekrement

        // Inkrement bedeutet um 1 erhöhen
        // Dekrement bedeutet um 1 verringern

        System.out.println();
        System.out.println("=== Inkrement und Dekrement ===");

        int anzahlHunde = 12;

        // Inkrement(++)
        /*
        anzahlHunde = anzahlHunde + 1;
        anzahlHunde += 1;
        anzahlHunde++;
        */

        anzahlHunde++;
        System.out.println("Nach Neuaufnahme: " + anzahlHunde);

        // Dekrement(--)
        /*
        anzahlHunde = anzahlHunde - 1;
        anzahlHunde -= 1;
        anzahlHunde--;
        */

        anzahlHunde--;
        System.out.println("Nach Vermittlung: " + anzahlHunde);
    }
}