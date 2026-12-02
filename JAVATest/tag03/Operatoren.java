package tag03;

public class Operatoren {
    public static void main(String[] args){
        // 5. Präfix und Postfix

        // Präfix: ++zaehler
        // Postfix: zaehler++

        int zaehler = 5;

        // Postfix
        System.out.println("Postfix: " + zaehler++);    // Ausgabe = 5
        // Zuerst wird der bisherige Wert verwendet und DANACH wird er erst erhöht
        System.out.println("Danach: " + zaehler); // Ausgabe = 6

        zaehler = 5;
        // Präfix 
        System.out.println("Präfix: " + ++zaehler); // Ausgabe = 6
        // Der Wert wird erst erhöht und danach gleich verwendet
        System.out.println("Danach: " + zaehler);   // Ausgabe = 6

        // 6. Vergleichsoperatoren

        System.out.println();
        System.out.println("=== Vergleichsoperatoren ===");

        int vorrat = 10000;
        int bedarf = 4000;

        // Gleich (==)
        boolean genauPassend = vorrat == bedarf;

        System.out.println("Vorrat gleich Bedarf: " + genauPassend);

        // Ungleich (!=)
        boolean unterschiedlich = vorrat != bedarf;

        System.out.println("Vorrat ungleich Bedarf: " + unterschiedlich);

        // Größer als (>)
        boolean mehrFutter = vorrat > bedarf;

        System.out.println("Vorrat größer als Bedarf: " + mehrFutter);

        // Kleiner als (<)
        boolean wenigerFutter = vorrat < bedarf;

        System.out.println("Vorrat kleiner als Bedarf: " + wenigerFutter);

        // Größer oder gleich (>=)
        boolean genugFutter = vorrat >= bedarf;

        System.out.println("Genügen Futter vorhanden: " + genugFutter);

        // Kleiner oder gleich (<=)
        int mindestVorrat = 6000;

        boolean nachbestellen = vorrat <= mindestVorrat;

        System.out.println("Nachbestellen notwendig: " + nachbestellen);

        // 7. Logische Operatoren

        System.out.println();
        System.out.println("=== Logischen Operatoren ===");

        // Logischen UND (&&)

        // true && true = true
        // true && false = false
        // false && true = false
        // false && false = false

        boolean geimpft = true;
        boolean gesund = true;

        boolean darfVermitteltWerden = geimpft && gesund;

        System.out.println("Vermittlung möglich: " + darfVermitteltWerden);

        // Logischen ODER (||)

        // true || true = true
        // true || false = true
        // false || true = true
        // false || false = false

        boolean vorratZuNiedrig = false;
        boolean sonderBestellung = true;

        boolean futterBestellen = vorratZuNiedrig || sonderBestellung;

        System.out.println("Futter bestellen: " + futterBestellen);

        // Logische NICHT (!)

        // !true = false
        // !false = true

        boolean vermittelt = false;

        boolean suchtZuhause = !vermittelt;

        System.out.println("Sucht ein Zuhause: " + suchtZuhause);
    }
}
