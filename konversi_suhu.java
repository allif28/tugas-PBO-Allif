package praktikum_Allif;

public class konversi_suhu {
    public static void main(String[] args) {
        double C = 10, F = 15, R = 5;

        // a. Celcius <-> Fahrenheit
        double cToF = (C * 9/5) + 32;
        double fToC = (F - 32) * 5/9;

        // b. Celcius <-> Reamur
        double cToR = C * 4/5;
        double rToC = R * 5/4;

        // c. Fahrenheit <-> Reamur
        double fToR = (F - 32) * 4/9;
        double rToF = (R * 9/4) + 32;

        System.out.println("C ke F = " + cToF);
        System.out.println("F ke C = " + fToC);
        System.out.println("C ke R = " + cToR);
        System.out.println("R ke C = " + rToC);
        System.out.println("F ke R = " + fToR);
        System.out.println("R ke F = " + rToF);
    }
}

