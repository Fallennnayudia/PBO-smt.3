import java.util.Scanner;

public class SistemServisBengkel {

    private static String formatRupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(',', '.');
    }

    static void tampilData(Kendaraan k, String servis,
            double total, double diskon,
            double totalBayar) {

        System.out.println("\n===== DATA SERVIS KENDARAAN =====");
        System.out.println("Plat Nomor        : " + k.getPlat());
        System.out.println("Merk Kendaraan    : " + k.getMerk());
        System.out.println("Nama Pemilik      : " + k.getPemilik());
        System.out.println("Status Member     : "
                + (k.getMember() ? "Ya" : "Tidak"));
        System.out.println("Jenis Servis      : "
                + (servis.isEmpty() ? "-" : servis));
        System.out.println("Total Biaya       : " + formatRupiah(total));
        System.out.println("Diskon            : " + formatRupiah(diskon));
        System.out.println("Total Pembayaran  : " + formatRupiah(totalBayar));
        System.out.println("===============================");
    }

    public void jalankan(Scanner input) {
        System.out.println("=== SISTEM SERVIS BENGKEL ===");

        System.out.print("Masukkan plat nomor: ");
        String plat = input.nextLine().trim();

        System.out.print("Masukkan merk kendaraan: ");
        String merk = input.nextLine().trim();

        System.out.print("Masukkan nama pemilik: ");
        String pemilik = input.nextLine().trim();

        System.out.print("Apakah member? (y/n): ");
        String status = input.nextLine().trim();
        boolean member = status.equalsIgnoreCase("y");

        Kendaraan k = new Kendaraan(plat, merk, pemilik, member);

        double total = 0;
        String servis = "";
        String tambah;

        do {
            System.out.println("\n===== PILIH JENIS SERVIS =====");
            System.out.println("1. Ganti Oli        - Rp75.000");
            System.out.println("2. Servis Ringan    - Rp100.000");
            System.out.println("3. Servis Mesin     - Rp250.000");
            System.out.println("4. Ganti Kampas Rem - Rp80.000");
            System.out.println("5. Tune Up          - Rp150.000");
            System.out.println("6. Ganti Aki        - Rp200.000");
            System.out.println("7. Tambal Ban       - Rp20.000");
            System.out.println("8. Servis Transmisi - Rp300.000");
            System.out.println("9. Ganti Busi       - Rp40.000");

            System.out.print("Pilih servis (1-9): ");
            String rawPilihan = input.nextLine().trim();

            int pilihan;
            try {
                pilihan = Integer.parseInt(rawPilihan);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka 1-9!");
                System.out.print("Tambah servis lagi? (y/n): ");
                tambah = input.nextLine().trim();
                continue;
            }

            double biaya = 0;
            String servisDipilih = "";

            switch (pilihan) {
                case 1 -> {
                    servisDipilih = "Ganti Oli";
                    biaya = 75000;
                }
                case 2 -> {
                    servisDipilih = "Servis Ringan";
                    biaya = 100000;
                }
                case 3 -> {
                    servisDipilih = "Servis Mesin";
                    biaya = 250000;
                }
                case 4 -> {
                    servisDipilih = "Ganti Kampas Rem";
                    biaya = 80000;
                }
                case 5 -> {
                    servisDipilih = "Tune Up";
                    biaya = 150000;
                }
                case 6 -> {
                    servisDipilih = "Ganti Aki";
                    biaya = 200000;
                }
                case 7 -> {
                    servisDipilih = "Tambal Ban";
                    biaya = 20000;
                }
                case 8 -> {
                    servisDipilih = "Servis Transmisi";
                    biaya = 300000;
                }
                case 9 -> {
                    servisDipilih = "Ganti Busi";
                    biaya = 40000;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }

            if (biaya > 0) {
                total += biaya;
                servis = servis.isEmpty() ? servisDipilih : servis + ", " + servisDipilih;
                System.out.println(servisDipilih + " berhasil ditambahkan.");
            }

            System.out.print("Tambah servis lagi? (y/n): ");
            tambah = input.nextLine().trim();

        } while (tambah.equalsIgnoreCase("y"));

        double diskon = k.getMember() ? total * 0.10 : 0;
        double totalBayar = total - diskon;

        tampilData(k, servis, total, diskon, totalBayar);
    }
}