import java.util.Scanner;

class NomorSatu {
    public static void ulangTeks(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(i + ". Saya senang belajar bahasa Java");
        }
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan nilai N: ");
        int n = input.nextInt();
        
        ulangTeks(n);
    }
}