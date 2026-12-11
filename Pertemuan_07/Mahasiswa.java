import java.util.Scanner;

public class Mahasiswa {
        private int nim; 
        private String nama;
        private double nilaiTugas, nilaiUTS, nilaiUAS;


    public Mahasiswa(int nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS){
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }
    public void setNilaiTugas(double nilaiTugas){
        if(nilaiTugas >= 0 && nilaiTugas <= 100){
            this.nilaiTugas = nilaiTugas;
    } else {
        System.out.print("Nilai tugas harus antara 0 - 100, jika tidak sesuai maka nilai ditolak.");
        }

    }
    public void setNilaiUTS(double nilaiUTS){
        if(nilaiUTS >= 0 && nilaiTugas <= 100){
            this.nilaiUTS = nilaiUTS;
    } else {
        System.out.print("Nilai tugas harus antara 0 - 100, jika tidak sesuai maka nilai ditolak.");
        }

    }
    public void setNilaiUAS(double nilaiUAS){
        if(nilaiUAS >= 0 && nilaiTugas <= 100){
            this.nilaiUAS = nilaiUAS;
    } else {
        System.out.print("Nilai tugas harus antara 0 - 100, jika tidak sesuai maka nilai ditolak.");
        }

    }

    public int getNim() {
        return nim;
    }
    public String getNama() {
        return nama;
    }
    public double getNilaiTugas() {
        return nilaiTugas;
    }
    public double getNilaiUTS() {
        return nilaiUTS;
    }
    public double getNilaiUAS() {
        return nilaiUAS;
    }
    public double nilaiakhir(){
        return(this.nilaiTugas * 0.30) + (this.nilaiUTS * 0.30) + (this.nilaiUAS * 0.40);
    }
    public String tentukanStatus(){
        return nama;
        }
    }



