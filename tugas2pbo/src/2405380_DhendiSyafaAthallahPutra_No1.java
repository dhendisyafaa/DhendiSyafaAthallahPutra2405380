import java.util.Scanner;

class NomorSatu{
    public static void main(String[] args){
        Scanner myObj = new Scanner(System.in);

        System.out.println("Masukkan bilangan 1: ");
        float bilSatu = myObj.nextFloat();

        System.out.println("Masukkan bilangan 2: ");
        float bilDua = myObj.nextFloat();

        System.out.println("Masukkan bilangan 3: ");
        float bilTiga = myObj.nextFloat();

        float penjumlahan = bilSatu + bilDua + bilTiga;
        float pengurangan = bilSatu - bilDua - bilTiga;
        float perkalian = bilSatu * bilDua * bilTiga;
        float pembagian = bilSatu / bilDua / bilTiga;

        System.out.println("Hasil penjumlahan: " + penjumlahan);
        System.out.println("Hasil pengurangan: " + pengurangan);
        System.out.println("Hasil perkalian: " + perkalian);
        System.out.println("Hasil pembagian: " + pembagian);
    }
}