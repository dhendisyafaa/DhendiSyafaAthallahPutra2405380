import java.util.Scanner;

class NomorDua {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan ranking Anda di kelas: ");
        int rangking = input.nextInt();

        System.out.print("Apakah Anda naik kelas? (true/false): ");
        boolean naikKelas = input.nextBoolean();

        boolean dapatHadiah = (rangking == 1) && (naikKelas);

        System.out.println("Dapat hadiah: " + dapatHadiah);;
    }
}
