import java.util.Scanner;

class NomorTiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jam masuk (0-23): ");
        int jamMasuk = input.nextInt();

        System.out.print("Masukkan jam keluar (0-23): ");
        int jamKeluar = input.nextInt();

        int lamaParkir = jamKeluar - jamMasuk;
        int totalBiaya;

        if (lamaParkir <= 2) {
            totalBiaya = 1500;
        } else {
            int jamTambahan = lamaParkir - 2;
            totalBiaya = 1500 + (jamTambahan * 1000);
        }

        System.out.println("Jam Masuk: " + jamMasuk + ":00");
        System.out.println("Jam Keluar: " + jamKeluar + ":00");
        System.out.println("Lama Parkir: " + lamaParkir + " jam");

        if (lamaParkir <= 2) {
            System.out.println("Tarif untuk " + lamaParkir + " jam: Rp 1500");
        } else {
            int jamTambahan = lamaParkir - 2;
            int biayaTambahan = jamTambahan * 1000;
            System.out.println("Tarif 2 jam pertama: Rp 1500");
            System.out.println("Jam tambahan: " + jamTambahan + " jam x Rp 1000 = Rp " + biayaTambahan);
        }
        System.out.println("Total Biaya Parkir: Rp " + totalBiaya);
    }
}