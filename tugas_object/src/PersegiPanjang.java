public class PersegiPanjang {
    // Atribut
    int panjang;
    int lebar;

    // Constructor 1: Tanpa parameter (default constructor)
    public PersegiPanjang() {
        panjang = 0;
        lebar = 0;
    }

    // Constructor 2: Dengan parameter
    public PersegiPanjang(int panjangBaru, int lebarBaru) {
        panjang = panjangBaru;
        lebar = lebarBaru;
    }

    // Method getLuas(): menghitung luas
    public int getLuas() {
        return panjang * lebar;
    }

    // Method getKeliling(): menghitung keliling
    public int getKeliling() {
        return 2 * (panjang + lebar);
    }

    // Method setPanjang(): mengubah nilai panjang
    public void setPanjang(int panjangBaru) {
        panjang = panjangBaru;
    }

    // Method setLebar(): mengubah nilai lebar
    public void setLebar(int lebarBaru) {
        lebar = lebarBaru;
    }
}