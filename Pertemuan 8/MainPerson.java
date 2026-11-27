import java.util.Scanner;

class Person {
    String nama;
    int umur;

    Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
    }
}

class Student extends Person {
    String nim;

    Student(String nama, int umur, String nim) {
        super(nama, umur);
        this.nim = nim;
    }
 
    void tampilMahasiswa() {
        tampilData();
        System.out.println("NIM: " + nim);
    }
}

class Teacher extends Person {
    String mataKuliah;

    Teacher(String nama, int umur, String mataKuliah) {
        super(nama, umur);
        this.mataKuliah = mataKuliah;
    }

    void tampilDosen() {
        tampilData();
        System.out.println("Mata Kuliah: " + mataKuliah);
    }
}

public class MainPerson {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MAHASISWA ===");
        System.out.print("Nama: ");
        String namaMhs = input.nextLine();

        System.out.print("Umur: ");
        int umurMhs = input.nextInt();
        input.nextLine();

        System.out.print("NIM: ");
        String nim = input.nextLine();

        Student mahasiswa = new Student(namaMhs, umurMhs, nim);

        System.out.println();

        System.out.println("=== INPUT DATA DOSEN ===");
        System.out.print("Nama: ");
        String namaDosen = input.nextLine();

        System.out.print("Umur: ");
        int umurDosen = input.nextInt();
        input.nextLine();

        System.out.print("Mata Kuliah: ");
        String mataKuliah = input.nextLine();

        Teacher dosen = new Teacher(namaDosen, umurDosen, mataKuliah);

        System.out.println();

        System.out.println("=== DATA MAHASISWA ===");
        mahasiswa.tampilMahasiswa();

        System.out.println();

        System.out.println("=== DATA DOSEN ===");
        dosen.tampilDosen();

        input.close();
    }
}