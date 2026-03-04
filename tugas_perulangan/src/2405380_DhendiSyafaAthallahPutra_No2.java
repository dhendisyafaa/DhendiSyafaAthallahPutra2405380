import java.util.Scanner;

class NomorDua {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();
        
        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        int jumlah = 0;
        
        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
                jumlah += i;
            }
        }

        System.out.println("Jumlah deret bilangan genap dari " + batasAwal + " sampai " + batasAkhir + " adalah: " + jumlah);
    }
}
