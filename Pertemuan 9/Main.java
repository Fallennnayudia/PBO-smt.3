public class Main {
    public static void main(String[] args) {

        KendaraanMember k = new KendaraanMember();
        k.jalankan();

        System.out.print("Plat nomor: ");
        String plat = k.input.nextLine();

        System.out.print("Merk kendaraan: ");
        String merk = k.input.nextLine();

        System.out.print("Nama pemilik: ");
        String pemilik = k.input.nextLine();

        System.out.print("Apakah member? (y/n): ");
        boolean member = k.input.nextLine().equalsIgnoreCase("y");

        k.setData(plat, merk, pemilik);
        k.setMember(member);

        String[] nama = {
            "Ganti Oli", "Servis Ringan", "Servis Mesin",
            "Ganti Kampas Rem", "Tune Up", "Ganti Aki",
            "Tambal Ban", "Servis Transmisi", "Ganti Busi"
        };

        int[] harga = {
            75000, 100000, 250000, 80000, 150000,
            200000, 20000, 300000, 40000
        };

        double total = 0;
        String servis = "";
        String tambah;

        do {
            System.out.println("\n=== PILIH JENIS SERVIS ===");

            for (int i = 0; i < nama.length; i++) {
                System.out.println((i + 1) + ". " + nama[i] +
                    " - Rp" + harga[i]);
            }

            System.out.print("Pilih servis (1-9): ");
            int pilih = k.input.nextInt();
            k.input.nextLine();

            if (pilih >= 1 && pilih <= 9) {
                total += harga[pilih - 1];

                if (!servis.isEmpty()) servis += ", ";
                servis += nama[pilih - 1];

                System.out.println("Servis berhasil ditambahkan.");
            } else {
                System.out.println("Pilihan tidak valid!");
            }

            System.out.print("Tambah servis lagi? (y/n): ");
            tambah = k.input.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        double diskon = k.hitungDiskon(total);
        double bayar = k.hitungTotalBayar(total);

        System.out.println("\n=== DATA SERVIS KENDARAAN ===");
        System.out.println("Plat Nomor       : " + k.getPlat());
        System.out.println("Merk Kendaraan   : " + k.getMerk());
        System.out.println("Nama Pemilik     : " + k.getPemilik());
        System.out.println("Status Member    : " +
            (k.getMember() ? "Ya" : "Tidak"));
        System.out.println("Jenis Servis     : " + servis);
        System.out.println("Total Biaya      : Rp" + total);
        System.out.println("Diskon           : Rp" + diskon);
        System.out.println("Total Pembayaran : Rp" + bayar);
        System.out.println("==============================");

        k.input.close();
    }
}