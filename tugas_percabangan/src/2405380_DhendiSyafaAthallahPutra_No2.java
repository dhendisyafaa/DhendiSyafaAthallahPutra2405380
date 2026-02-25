import java.util.Scanner;

class NomorDua {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int angka1 = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = input.nextInt();

        System.out.print("Masukkan angka ketiga: ");
        int angka3 = input.nextInt();

        int nilaiTerbesar;

        if (angka1 >= angka2 && angka1 >= angka3) {
            nilaiTerbesar = angka1;
        } else if (angka2 >= angka1 && angka2 >= angka3) {
            nilaiTerbesar = angka2;
        } else {
            nilaiTerbesar = angka3;
        }

        System.out.println("Nilai paling besar: " + nilaiTerbesar);
    }
}