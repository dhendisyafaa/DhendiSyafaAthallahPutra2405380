import java.util.Scanner;

class NomorTiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama (a): ");
        int a = input.nextInt();
        
        System.out.print("Masukkan bilangan kedua (b): ");
        int b = input.nextInt();

        int nilaiA = a;
        int nilaiB = b;
        
        while (b != 0) {
            int sisa = a % b;
            System.out.println(a + " mod " + b + " = " + sisa);

            a = b;
            b = sisa;
        }

        int pbb = a;

        System.out.println("Pembagi Bersama Terbesar (PBB) dari " + nilaiA + " dan " + nilaiB + " adalah: " + pbb);
    }
}
