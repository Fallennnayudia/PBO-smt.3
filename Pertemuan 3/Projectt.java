import java.util.Scanner;

public class Projectt {

    // Method
    static void tampilData(String plat, String merk, String pemilik, String servis, double biaya) {
        System.out.println("\n=== DATA SERVIS ===");
        System.out.println("Plat Nomor : " + plat);
        System.out.println("Merk       : " + merk);
        System.out.println("Pemilik    : " + pemilik);
        System.out.println("Servis     : " + servis);
        System.out.println("Biaya      : Rp" + biaya);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variabel dan data type
        String plat, merk, pemilik, servis;
        int pilihan;
        double biaya;

        System.out.println("=== SISTEM SERVIS BENGKEL ===");

        System.out.print("Plat Nomor : ");
        plat = input.nextLine();

        System.out.print("Merk       : ");
        merk = input.nextLine();

        System.out.print("Pemilik    : ");
        pemilik = input.nextLine();

        System.out.println("\nJenis Servis:");
        System.out.println("1. Ganti Oli");
        System.out.println("2. Servis Mesin");
        System.out.print("Pilih : ");
        pilihan = input.nextInt();

        // Control statement
        if (pilihan == 1) {
            servis = "Ganti Oli";
            biaya = 75000;
        } else if (pilihan == 2) {
            servis = "Servis Mesin";
            biaya = 150000;
        } else {
            servis = "Tidak tersedia";
            biaya = 0;
        }

        // Expression
        double total = biaya + 0;

        tampilData(plat, merk, pemilik, servis, total);

        input.close();
    }
}