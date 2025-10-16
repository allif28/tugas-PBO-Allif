package praktikum_Allif;

public class waktu_tempuh_cahaya {
    public static void main(String[] args) {
        double jarakBulan = 384_400;        // km
        double jarakMatahari = 152_100_000; // km
        double c = 300_000;                 // kecepatan cahaya (km/s)

        double waktuBulan = jarakBulan / c;
        double waktuMatahari = jarakMatahari / c;

        System.out.println("Waktu ke Bulan = " + waktuBulan + " detik");
        System.out.println("Waktu ke Matahari = " + waktuMatahari + " detik");
    }
}

