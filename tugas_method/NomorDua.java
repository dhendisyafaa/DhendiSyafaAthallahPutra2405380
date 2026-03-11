import java.util.Scanner;

class NomorDua {
    public static int hitungJumlahGenap(int batasAwal, int batasAkhir) {
        int jumlah = 0;
        
        System.out.print("Bilangan genap: ");
        
        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
                jumlah += i;
            }
        }
        
        return jumlah;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();
        
        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();
        
        int hasil = hitungJumlahGenap(batasAwal, batasAkhir);
        
        System.out.println("\nJumlah deret bilangan genap adalah: " + hasil);
    }
}