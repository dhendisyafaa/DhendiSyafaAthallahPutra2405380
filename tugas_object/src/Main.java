public class Main {
    public static void main(String[] args) {
        // persegiPanjang1 (panjang = 1, lebar = 1) =====
        System.out.println("===== OBJEK 1 =====");
        PersegiPanjang persegiPanjang1 = new PersegiPanjang();
        persegiPanjang1.setPanjang(1);
        persegiPanjang1.setLebar(1);

        System.out.println("Panjang: " + persegiPanjang1.panjang);
        System.out.println("Lebar: " + persegiPanjang1.lebar);
        System.out.println("Luas: " + persegiPanjang1.getLuas());
        System.out.println("Keliling: " + persegiPanjang1.getKeliling());

        // persegiPanjang2 (panjang = 30, lebar = 40) =====
        System.out.println("\n===== OBJEK 2 =====");
        PersegiPanjang persegiPanjang2 = new PersegiPanjang(30, 40);

        System.out.println("Panjang: " + persegiPanjang2.panjang);
        System.out.println("Lebar: " + persegiPanjang2.lebar);
        System.out.println("Luas: " + persegiPanjang2.getLuas());
        System.out.println("Keliling: " + persegiPanjang2.getKeliling());

        // ersegiPanjang3 (panjang = 25, lebar = 35) =====
        System.out.println("\n===== OBJEK 3 =====");
        PersegiPanjang persegiPanjang3 = new PersegiPanjang(25, 35);

        System.out.println("Panjang: " + persegiPanjang3.panjang);
        System.out.println("Lebar: " + persegiPanjang3.lebar);
        System.out.println("Luas: " + persegiPanjang3.getLuas());
        System.out.println("Keliling: " + persegiPanjang3.getKeliling());
    }
}