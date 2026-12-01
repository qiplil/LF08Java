package tag02;

public class Variablen {
    public static void main(String[] args) {
        System.out.println("Root");

        String tierName =  "Root";
        System.out.println(tierName);
        System.out.println("tierName");
        System.out.println("Name: " + tierName);

        tierName = "Java";
        System.out.println("Neuer Name: " + tierName);

        int alter = 4;
        System.out.println("Gester wae er " + alter + " Jahre alt.");

        alter = alter + 1;
        System.out.println("Heute ist Java " + alter + " Jahre alt.");
    }
}