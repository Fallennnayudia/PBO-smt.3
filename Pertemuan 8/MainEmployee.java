import java.util.Scanner;

class Employee {
    String nama;
    double gaji;

    Employee(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    void tampilData() {
        System.out.println("Nama: " + nama);
        System.out.println("Gaji: Rp " + gaji);
    }
}

class Manager extends Employee {
    Manager(String nama, double gaji) {
        super(nama, gaji);
    }

    void jabatan() {
        System.out.println("Jabatan: Manager");
    }
}

class Programmer extends Employee {
    Programmer(String nama, double gaji) {
        super(nama, gaji);
    }

    void jabatan() {
        System.out.println("Jabatan: Programmer");
    }
}

public class MainEmployee {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MANAGER ===");
        System.out.print("Nama: ");
        String namaManager = input.nextLine();

        System.out.print("Gaji: ");
        double gajiManager = input.nextDouble();
        input.nextLine();

        Manager m = new Manager(namaManager, gajiManager);

        System.out.println();

        System.out.println("=== INPUT DATA PROGRAMMER ===");
        System.out.print("Nama: ");
        String namaProgrammer = input.nextLine();

        System.out.print("Gaji: ");
        double gajiProgrammer = input.nextDouble();

        Programmer p = new Programmer(namaProgrammer, gajiProgrammer);

        System.out.println();

        System.out.println("=== DATA MANAGER ===");
        m.tampilData();
        m.jabatan();

        System.out.println();

        System.out.println("=== DATA PROGRAMMER ===");
        p.tampilData();
        p.jabatan();

        input.close();
    }
}