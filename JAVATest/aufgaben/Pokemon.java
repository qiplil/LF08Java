package aufgaben;

public class Pokemon {

    public static void chart1() {
        String pokemonName = "Pikachu";
        int hp = 80;
        int maximalKP = 100;
        int level = 15;
        int pokeBaell = 10;
        int heilTraenke = 3;
        int orden = 2;
    
        boolean istVergiftet = true;
        boolean istParalysiert = false;
        boolean hatPokedex = true;
        boolean gegnerGeschwaecht = true;

        boolean a = hp > 50;
        boolean b = level >= 10;
        boolean c = pokeBaell == 10;
        boolean d = heilTraenke != 0;
        boolean e = hp < maximalKP;
        boolean f = orden <= 4;
        boolean kampfbereit = hp > 0 && istParalysiert == false;
        boolean fangVersuchMoeglich = pokeBaell > 0 && gegnerGeschwaecht == true;
        boolean pokemonCenterNoetig = hp < 20 || istVergiftet == true;
        boolean arenaBetreten = level >= 15 && hatPokedex == true;
        boolean heilenMoeglich = heilTraenke > 0 && hp < maximalKP;

        System.out.println();
        System.out.println("*****AUFGABE 2*****");
        System.out.println("a) mehr als 50 KP: " + a);
        System.out.println("b) mind. Level 10: " + b);
        System.out.println("c) genau 10 Pokebälle: " + c);
        System.out.println("d) Heiltränke ungleich 0: " + d);
        System.out.println("e) weniger als max. KP: " + e);
        System.out.println("f) höchstens 4 Orden: " + f);
        System.out.println();
        System.out.println("*****AUFGABE 3*****");
        System.out.println("a)" + kampfbereit);
        System.out.println("b)" + fangVersuchMoeglich);
        System.out.println("c)" + pokemonCenterNoetig);
        System.out.println("d)" + arenaBetreten);
        System.out.println("e)" + heilenMoeglich);
        System.out.println();
        System.out.println("*****AUFGABE 4*****");
        System.out.println(pokeBaell--); 
        System.out.println(--pokeBaell); 
        System.out.println(pokeBaell);   
        
        System.out.println(heilTraenke++); 
        System.out.println(++heilTraenke); 
        System.out.println(heilTraenke);   
        
        System.out.println(++level); 
        System.out.println(level++);  
        System.out.println(level);
        

        System.out.println("*****AUFGABE 5*****");
        level = 15;
        boolean entwicklung = ++level >= 16;
        System.out.println(entwicklung);
        System.out.println(level);

        level = 15;
        boolean entwicklung2 = level++ >= 16;
        System.out.println(entwicklung2);
        System.out.println(level);

        System.out.println("*****AUFGABE BONUS*****");

        level = 50; 
        hp = 80;
        orden = 8;
        heilTraenke = 5;
        istVergiftet = false;
        istParalysiert = false;

        boolean ligabereit = orden >= 8 && level >= 50 && hp >= 70 && !istVergiftet && !istParalysiert && (heilTraenke >= 5 || hp == maximalKP);
        System.out.println("a) ligaBereit = " + ligabereit);
        System.out.println("b) ligaBereit = " + ligabereit);
        System.out.println("c) ligaBereit = " + ligabereit);
        System.out.println("d) ligaBereit = " + ligabereit);
        System.out.println("e) ligaBereit = " + ligabereit);
        System.out.println("f) ligaBereit = " + ligabereit);
    }
        public static void main(String[] args) {
        chart1();
    }
}




