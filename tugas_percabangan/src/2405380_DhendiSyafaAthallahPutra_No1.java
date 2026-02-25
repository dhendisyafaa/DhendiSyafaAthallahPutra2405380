import java.util.Scanner;

class NomorSatu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        int bilangan1 = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int bilangan2 = input.nextInt();

        System.out.print("Masukkan bilangan ketiga: ");
        int bilangan3 = input.nextInt();

        System.out.print("Bilangan 1: " + bilangan1);
        if (bilangan1 >= 1000 && bilangan1 < 10000) {
            System.out.println(" adalah bilangan ribuan");
        } else {
            System.out.println(" bukan bilangan ribuan");
        }

        System.out.print("Bilangan 2: " + bilangan2);
        if (bilangan2 >= 1000 && bilangan2 < 10000) {
            System.out.println(" adalah bilangan ribuan");
        } else {
            System.out.println(" bukan bilangan ribuan");
        }

        System.out.print("Bilangan 3: " + bilangan3);
        if (bilangan3 >= 1000 && bilangan3 < 10000) {
            System.out.println(" adalah bilangan ribuan");
        } else {
            System.out.println(" bukan bilangan ribuan");
        }
    }
}