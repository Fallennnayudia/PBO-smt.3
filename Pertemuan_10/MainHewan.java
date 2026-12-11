package Pertemuan_10;

import java.util.Scanner;

public class MainHewan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== DEMO POLYMORPHISM HEWAN ===");

        System.out.println("\n--- HEWAN BERJALAN ---");
        System.out.print("Nama Hewan : ");
        String nama1 = input.nextLine();

        System.out.print("Habitat    : ");
        String habitat1 = input.nextLine();

        System.out.print("Jumlah Kaki: ");
        int kaki = input.nextInt();
        input.nextLine();

        System.out.println("\n--- HEWAN BERENANG ---");
        System.out.print("Nama Hewan : ");
        String nama2 = input.nextLine();

        System.out.print("Habitat    : ");
        String habitat2 = input.nextLine();

        System.out.print("Organ Berenang: ");
        String organ = input.nextLine();

        System.out.println("\n--- HEWAN TERBANG ---");
        System.out.print("Nama Hewan : ");
        String nama3 = input.nextLine();

        System.out.print("Habitat    : ");
        String habitat3 = input.nextLine();

        System.out.print("Bentang Sayap (meter): ");
        double sayap = input.nextDouble();

        Hewan h1 = new HewanBerjalan(nama1, habitat1, kaki);
        Hewan h2 = new HewanBerenang(nama2, habitat2, organ);
        Hewan h3 = new HewanTerbang(nama3, habitat3, sayap);

        Hewan[] koleksiHewan = {h1, h2, h3};

        System.out.println("\n=== HASIL DATA HEWAN ===");

        for (Hewan h : koleksiHewan) {
            h.tampilkanData();
            System.out.println("--------------------------------");
        }

        input.close();
    }
}