import java.util.Scanner;

class NomorTiga {
    public static int hitungPBB(int a, int b) {
        while (b != 0) {
            int sisa = a % b;
            
            a = b;
            b = sisa;
        }
        
        return a;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan bilangan pertama (a): ");
        int a = input.nextInt();
        
        System.out.print("Masukkan bilangan kedua (b): ");
        int b = input.nextInt();
        
        int nilaiA = a;
        int nilaiB = b;
        
        int pbb = hitungPBB(a, b);
        
        System.out.println("Hasil PBBnya adalah: " + pbb);
    }
}