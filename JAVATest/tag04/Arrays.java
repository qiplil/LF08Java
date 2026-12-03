package tag04;

public class Arrays {
    public static void main(String[] args) {
        // 1. Warum brauche wir Arrays

        System.out.println("=== 1. Ohne Arrays ===");

        String tier1 = "Root";
        String tier2 = "Java";
        String tier3 = "Loop";

        System.out.println(tier1);
        System.out.println(tier2);
        System.out.println(tier3);

        // 2. Was ist ein Array? 

        System.out.println();
        System.out.println("=== 2. Unser erstes Array ===");

        String[] namen = {"Root", "Loop", "java"};
        // String                   = Datentyp
        // []                       = ziegen uns an, das es sich um ein Array handelt
        // namen                    = Name unsere Array Variable
        // =                        = Zuweisung
        // {"Root", "java", "Loop"} = Die Werte, die im Array gespeichert werden
    
        // 3. Einzelne Arrayz auslesen

        // Allgemeiner Aufbau: 
        // arrayName[Index]
        
        System.out.println();
        System.out.println("=== 3. Elemente auslesen ===");

        System.out.println(namen[0]);
        System.out.println(namen[1]);
        System.out.println(namen[2]);

        // 4. Elemnee zu verandern
        System.out.println();
        System.out.println("=== 4. Elemente verandern ===");

        System.out.println("Vorher: " + namen[1]);

        namen[1] = "Echo";

        System.out.println("Danach: " + namen[1]);

        // 5. Platze festlegen

        // Jave legt jetzt fest das unser Array 10 Platze zur verfugung hat
        String[] tiere = new String[10];
        
        tiere[0] = "Hund";
        tiere[1] = "Katze";
        tiere[2] = "Hamster";
        tiere[3] = "Schlange";
        tiere[4] = "Kaninchen";

        String[] helden = {"Barbar", "Druiden", "Paladin"};

        String[] newhelden = new String[helden.length + 1];
        System.out.println(helden[2]);
        // Forschleife einbauen mussen -> Werte vom Array helden auf newHelden umgeschriben

        newhelden[3] = "Zauberin";
        System.out.println(newhelden[3]);

        // 6. Wie lang ist unser Array?

        System.out.println();
        System.out.println("=== 5. Lange eines Arrays ===");

        System.out.println("Anzahl der platze: " + namen.length);

        int letzterIndex = namen.length - 1;

        System.out.println("Letzter Index: " + letzterIndex);
        System.out.println("Letzte Tier: " + namen[letzterIndex]);


    }
}
