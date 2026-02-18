class NomorTIga {
    public static void main(String[] args) {
        char karakter1 = 'A';
        char karakter2 = 'B';

        int ascii1 = (int) karakter1;
        int ascii2 = (int) karakter2;
        int hasilPenjumlahan = ascii1 + ascii2;

        System.out.println("Kode ASCII karakter 'A': " + ascii1);
        System.out.println("Kode ASCII karakter 'B': " + ascii2);
        System.out.println("Hasil penjumlahan: " + ascii1 + " + " + ascii2 + " = " + hasilPenjumlahan);
    }
}
