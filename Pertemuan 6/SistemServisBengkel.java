import java.util.Scanner;

public class SistemServisBengkel {

    static void tampilData(Kendaraan k, String servis,
                           double total, double diskon,
                           double totalBayar) {

        System.out.println("\n====== DATA SERVIS KENDARAAN ======");
        System.out.println("Plat Nomor        : " + k.getPlat());
        System.out.println("Merk Kendaraan    : " + k.getMerk());
        System.out.println("Nama Pemilik      : " + k.getPemilik());
        System.out.println("Status Member     : "
                + (k.getMember() ? "Ya" : "Tidak"));
        System.out.println("Jenis Servis      : " + servis);
        System.out.println("Total Biaya       : Rp" + total);
        System.out.println("Diskon            : Rp" + diskon);
        System.out.println("Total Pembayaran  : Rp" + totalBayar);
        System.out.println("===================================");
    }

    public void jalankan() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM SERVIS BENGKEL ===");

        System.out.print("Masukkan plat nomor: ");
        String plat = input.nextLine();

        System.out.print("Masukkan merk kendaraan: ");
        String merk = input.nextLine();

        System.out.print("Masukkan nama pemilik: ");
        String pemilik = input.nextLine();

        System.out.print("Apakah member? (y/n): ");
        String status = input.nextLine();

        boolean member = status.equalsIgnoreCase("y");

        // Membuat objek menggunakan constructor
        Kendaraan k = new Kendaraan(
                plat, merk, pemilik, member
        );

        double total = 0;
        String servis = "";
        String tambah;

        do {
            System.out.println("\n====== PILIH JENIS SERVIS ======");
            System.out.println("1. Ganti Oli          - Rp75000");
            System.out.println("2. Servis Ringan      - Rp100000");
            System.out.println("3. Servis Mesin       - Rp250000");
            System.out.println("4. Ganti Kampas Rem   - Rp80000");
            System.out.println("5. Tune Up            - Rp150000");
            System.out.println("6. Ganti Aki          - Rp200000");
            System.out.println("7. Tambal Ban         - Rp20000");
            System.out.println("8. Servis Transmisi   - Rp300000");
            System.out.println("9. Ganti Busi         - Rp40000");

            System.out.print("Pilih servis (1-9): ");
            int pilihan = input.nextInt();
            input.nextLine();

            double biaya = 0;
            String servisDipilih = "";

            switch (pilihan) {
                case 1:
                    servisDipilih = "Ganti Oli";
                    biaya = 75000;
                    break;

                case 2:
                    servisDipilih = "Servis Ringan";
                    biaya = 100000;
                    break;

                case 3:
                    servisDipilih = "Servis Mesin";
                    biaya = 250000;
                    break;

                case 4:
                    servisDipilih = "Ganti Kampas Rem";
                    biaya = 80000;
                    break;

                case 5:
                    servisDipilih = "Tune Up";
                    biaya = 150000;
                    break;

                case 6:
                    servisDipilih = "Ganti Aki";
                    biaya = 200000;
                    break;

                case 7:
                    servisDipilih = "Tambal Ban";
                    biaya = 20000;
                    break;

                case 8:
                    servisDipilih = "Servis Transmisi";
                    biaya = 300000;
                    break;

                case 9:
                    servisDipilih = "Ganti Busi";
                    biaya = 40000;
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

            if (biaya > 0) {
                total += biaya;

                if (servis.isEmpty()) {
                    servis = servisDipilih;
                } else {
                    servis += ", " + servisDipilih;
                }

                System.out.println(
                        servisDipilih + " berhasil ditambahkan."
                );
            }

            System.out.print("Tambah servis lagi? (y/n): ");
            tambah = input.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        double diskon = 0;

        if (k.getMember()) {
            diskon = total * 0.10;
        }

        double totalBayar = total - diskon;

        tampilData(k, servis, total, diskon, totalBayar);

        input.close();
    }
}
