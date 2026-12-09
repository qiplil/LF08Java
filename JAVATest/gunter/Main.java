package gunter;

public class Main {
    public static void main(String[] args) {

        Kater kater = new Kater("Gunter", 4);
        Futtersklave futtersklave = new Futtersklave("Kevin", 50);
    
        // если метод - Static. Вызовите метод в Main, не создавая объект класса Katzenhaushalt.
        Katzenhaushalt.tagesablaufStarten();

        // если метод - Pablic. Вызов через [имя переменной]
        // Kater [kater] = new Kater(name: "Gunter", alter: 4); 
        kater.statusAnzeigen();
        futtersklave.statusAnzeigen();

        kater.fressen("Premium-Thunfisch", 2);
    
        int restGeld1 = futtersklave.futterKaufen(5, 3);
        System.out.println("Rückgabewert (Restgeld): " + restGeld1);
        
        int restGeld2 = futtersklave.futterKaufen(100, 2);
        System.out.println("Rückgabewert (Restgeld): " + restGeld2);
    }
}
