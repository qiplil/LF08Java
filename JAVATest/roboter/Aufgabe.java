package roboter;

public class Aufgabe {
    public static void main(String[] args) {
        // int bohnen = 17;
        // int crew = 5;
        // System.out.println(bohnen / crew);
        // System.out.println(bohnen % crew);
        // System.out.println((double) bohnen / crew);
        // System.out.println("Tassen: " + 2 + 3);
        // System.out.println("Tassen: " + (2 + 3));
        // System.out.println((bohnen > 10) && !(crew == 5));

        // String funk = "funk";
        // System.out.println("Erste buchstabe: " + funk.charAt(0) + ". Und die Lange: " + funk.length());

        // int temp = 101;

        // if (temp > 100) {
        //     System.out.println("ROT");
        // } else if (temp >= 90) {
        //     System.out.println("GELB");
        // } else {
        //     System.out.println("BLAU");
        // }
        int level = 3;
        switch (level) {
            case 1:
                System.out.println("Bzzzt");
                break;
            case 2: 
                System.out.println("Wuuut");
                break;
            default:
                System.out.println("Freaky?");
                break;
        }
    }
}
