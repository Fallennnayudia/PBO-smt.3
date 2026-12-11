import java.util.Scanner;

public class SistemServisBengkel {

    static void tampilData(String plat, String merk, String pemilik, String servis, double total, boolean member, double diskon) {
        System.out.println("\n=== DATA SERVIS KENDARAAN ===");
        System.out.println("Plat Nomor : " + plat);
        System.out.println("Merk       : " + merk);
        System.out.println("Pemilik    : " + pemilik);
        System.out.println("Jenis Servis: " + servis);
        System.out.println("Status     : " + (member ? "Member" : "Non-Member"));
        System.out.println("Diskon     : Rp" + diskon);
        System.out.println("Total Bayar: Rp" + total);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String plat, merk, pemilik, servis = "", lagi;
        int pilihan;
        double biaya, total = 0, diskon = 0;
        boolean member;

        System.out.println("=== SISTEM SERVIS BENGKEL ===");

        System.out.print("Plat Nomor: ");
        plat = input.nextLine();

        System.out.print("Merk Kendaraan: ");
        merk = input.nextLine();

        System.out.print("Nama Pemilik: ");
        pemilik = input.nextLine();

        System.out.print("Apakah pelanggan member? (y/n): ");
        String status = input.nextLine();

        if (status.equalsIgnoreCase("y")) {
            member = true;
        } else {
            member = false;
        }

        do {
            System.out.println("\n=== PILIHAN SERVIS ===");
            System.out.println("1. Ganti Oli       - Rp75000");
            System.out.println("2. Ganti Aki       - Rp400000");
            System.out.println("3. Ganti Ban       - Rp350000");
            System.out.println("4. Servis Mesin    - Rp350000");
            System.out.println("5. Servis Ringan   - Rp150000");

            System.out.print("Pilih servis: ");
            pilihan = input.nextInt();
            input.nextLine();

            biaya = 0;
            String namaServis = "";

            if (pilihan >= 1 && pilihan <= 5) {
                switch (pilihan) {
                    case 1: namaServis = "Ganti Oli"; biaya = 75000; break;
                    case 2: namaServis = "Ganti Aki"; biaya = 400000; break;
                    case 3: namaServis = "Ganti Ban"; biaya = 350000; break;
                    case 4: namaServis = "Servis Mesin"; biaya = 350000; break;
                    case 5: namaServis = "Servis Ringan"; biaya = 150000; break;
                }

                total += biaya;

                if (servis.isEmpty()) {
                    servis = namaServis;
                } else {
                    servis += ", " + namaServis;
                }

                System.out.println(namaServis + " berhasil dipilih!");
            } else {
                System.out.println("Pilihan servis tidak tersedia!");
            }

            System.out.print("Tambah servis lagi? (y/n): ");
            lagi = input.nextLine();

        } while (lagi.equalsIgnoreCase("y"));

        // Diskon member 10%
        if (member) {
            diskon = total * 0.10;
        }

        total = total - diskon;

        tampilData(plat, merk, pemilik, servis, total, member, diskon);

        input.close();
    }
}