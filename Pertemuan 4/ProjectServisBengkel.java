import java.util.Scanner;

public class ProjectServisBengkel {

    // Function dengan parameter
    static void tampilData(String plat, String merk,
                           String pemilik, String servis, double biaya) {
        System.out.println("\n=== DATA SERVIS ===");
        System.out.println("Plat Nomor : " + plat);
        System.out.println("Merk       : " + merk);
        System.out.println("Pemilik    : " + pemilik);
        System.out.println("Jenis Servis: " + servis);
        System.out.println("Total Biaya: Rp" + biaya);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variabel dan tipe data
        String plat, merk, pemilik, servis;
        int pilihan;
        double biaya, total;

        System.out.println("=== SERVIS KENDARAAN ===");

        System.out.print("Plat Nomor: ");
        plat = input.nextLine();

        System.out.print("Merk Kendaraan: ");
        merk = input.nextLine();

        System.out.print("Nama Pemilik: ");
        pemilik = input.nextLine();

        System.out.println("\nPilihan Servis:");
        System.out.println("1. Ganti Oli - Rp75000");
        System.out.println("2. Servis Mesin - Rp150000");
        System.out.print("Pilih Servis: ");
        pilihan = input.nextInt();

        // Control statement
        switch (pilihan) {
            case 1:
                servis = "Ganti Oli";
                biaya = 75000;
                break;

            case 2:
                servis = "Servis Mesin";
                biaya = 150000;
                break;

            default:
                servis = "Tidak tersedia";
                biaya = 0;
        }

        // Expression
        total = biaya + 0;

        // Memanggil function dengan parameter
        tampilData(plat, merk, pemilik, servis, total);

        input.close();
    }
}