package aufgaben;

public class ArrayHerrDerRinge {
    public static void main(String[] args) {
        // int[] vorrat = {3, 5, 2, 7, 4};
        // int summ = 0;
        // for (int i = 0; i < vorrat.length; i++) {
        //     System.out.println(vorrat[i]);
        //     summ += vorrat[i];
        // }
        // System.out.println(summ);


        // int[] gold = new int[6];
        // gold[0] = 13;
        // gold[1] = 1;
        // gold[2] = 56;
        // gold[3] = 67;
        // gold[4] = 138;
        // gold[5] = 6;

        // int summ = 0;
        // int max = gold[0];

        // for (int i = 0; i < gold.length; i++) {
        //     System.out.println(gold[i]);
        //     summ += gold[i];
        //     if (gold[i] > max) {
        //         max = gold[i];
        //     } 
        // }
        // System.out.println(summ);
        // System.out.println(max);


        // int[] schritte = {120, 85, 140, 95, 160, 110, 130};
        // int summschritte = 0;
        // int longWay = schritte[0];
        // for (int i = 0; i < schritte.length; i++) {
        //     System.out.println(schritte[i]);
        //     summschritte += schritte[i];
        //     if (schritte[i] > longWay) {
        //         longWay = schritte[i];
        //     }
        // }
        // System.out.println(summschritte);
        // System.out.println(longWay);


        // int[] powerfull = {10, 25, 50, 100, 200, 300, 500, 1000};
        // int summpower = 0;
        // int minPower = powerfull[0];
        // int maxPower = powerfull[0];
        // for (int i = 0; i < powerfull.length; i++) {
        //     System.out.println(powerfull[i]);
        //     summpower += powerfull[i];
        //     if (powerfull[i] < minPower) {
        //         minPower = powerfull[i];
        //     }
        //     if (powerfull[i] > maxPower) {
        //         maxPower = powerfull[i];
        //     }            
        // }
        // double midPower = powerfull[0];
        // midPower = summpower / powerfull.length;
        // System.out.println(summpower);
        // System.out.println(midPower);
        // System.out.println(maxPower);
        // System.out.println(minPower);


        int[] orks = {12, 8, 15, 4, 19, 6, 10, 14};
        int summOrks = orks[0];
        int lands = 0;

        for (int i = 0; i < orks.length; i++) {
            summOrks += orks[i];
            if (orks[i] >= 10) {
                System.out.println("Land with 10+ Orks: " + orks[i]);
                lands += 1;
            }
        }
        int midOrks = orks[0];
        midOrks = summOrks / orks.length;
        System.out.println("Total Orks around: " + summOrks);
        System.out.println("Middle of Orks: " + midOrks);
        System.out.println("Total Lands with 10+ Orks: " + lands);
    }
}
