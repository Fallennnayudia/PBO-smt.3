class Mahasiswa {
    String nama;
    int umur;

    Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilData() {
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Umur           : " + umur);
    }
}

public class SistemMahasiswa {

    static int hitungUmur(int tahunLahir) {
        int tahunSekarang = 2026;
        int umur = tahunSekarang - tahunLahir;

        return umur;
    }

    static void tampilMahasiswa(Mahasiswa mhs) {
        System.out.println("\n=== Data Mahasiswa ===");
        mhs.tampilData();
    }

    public static void main(String[] args) {

        System.out.println("=== Sistem Data Mahasiswa ===");

        int tahunLahir = 2007;
        int umur = hitungUmur(tahunLahir);

        System.out.println("Umur hasil perhitungan: " + umur);

        int angka1 = 10;
        int angka2 = 20;
        int hasil = angka1 + angka2;

        System.out.println("\n=== Perhitungan ===");
        System.out.println("Angka pertama : " + angka1);
        System.out.println("Angka kedua   : " + angka2);
        System.out.println("Hasil         : " + hasil);

        Mahasiswa m1 = new Mahasiswa("Fallen Ayudia", umur);

        tampilMahasiswa(m1);

        m1 = null;

        System.out.println("\nReferensi objek mahasiswa sudah dihapus.");
    }
}
