package gunter;

public class Kater {
    // atribute
    String name;
    int alter;
    int hunger;
    int laune;
    int energie;


    // Konstruktor
    public Kater(String name, int alter) {
        this.name = name;
        this.alter = alter;
        hunger = 80;
        laune = 30;
        energie = 100;
    }

    // объектный метод
    public void statusAnzeigen() {
        System.out.println("--- Status: Kater ---");
        System.out.println("Name: " + name);
        System.out.println("Alter: " + alter + " Jahre");
        System.out.println("Hunger: " + hunger);
        System.out.println("Laune: " + laune);
        System.out.println("Energie: " + energie);
    }

    public void fressen(String futter, int dosen) {
        for (int i = 0; i < dosen; i++) {
            this.hunger -= 20;
            this.laune += 10;
            
            if (this.hunger < 0) {
                this.hunger = 0;
            }
            if (this.laune > 100) {
                this.hunger = 100;
            }
        }

    // Выводим результат
    System.out.println("Günther vernichtet " + dosen + " Dosen " + futter + ".");
    System.out.println("Hunger: " + this.hunger);
    System.out.println("Laune: " + this.laune);
    }
}



