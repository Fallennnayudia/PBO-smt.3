import java.util.Scanner;

class Fruits {
    String nama;
    String warna;
    String rasa;

    Fruits(String nama, String warna, String rasa) {
        this.nama = nama;
        this.warna = warna;
        this.rasa = rasa;
    }

    void tampilBuah() {
        System.out.println("Nama Buah: " + nama);
        System.out.println("Warna: " + warna);
        System.out.println("Rasa: " + rasa);
    }
}

class Anggur extends Fruits {
    String jenis;

    Anggur(String nama, String warna, String rasa, String jenis) {
        super(nama, warna, rasa);
        this.jenis = jenis;
    }

    void tampilAnggur() {
        tampilBuah();
        System.out.println("Jenis Anggur: " + jenis);
    }
}

class MoonDrop extends Anggur {
    String karakteristik;

    MoonDrop(String nama, String warna, String rasa,
               String jenis, String karakteristik) {
        super(nama, warna, rasa, jenis);
        this.karakteristik = karakteristik;
    }

    void tampilDetail() {
        tampilAnggur();
        System.out.println("Karakteristik: " + karakteristik);
    }
}

public class MainFruits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA ANGGUR ===");

        System.out.print("Nama Buah: ");
        String nama = input.nextLine();

        System.out.print("Warna: ");
        String warna = input.nextLine();

        System.out.print("Rasa: ");
        String rasa = input.nextLine();

        System.out.print("Jenis Anggur: ");
        String jenis = input.nextLine();

        System.out.print("Karakteristik: ");
        String karakteristik = input.nextLine();

        MoonDrop buah = new MoonDrop(
                nama, warna, rasa, jenis, karakteristik);

        System.out.println();

        System.out.println("=== DATA BUAH ===");
        buah.tampilDetail();

        input.close();
    }
}