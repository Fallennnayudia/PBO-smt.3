import java.util.Scanner;

public class LpTabung {
    static double hitungLuasPermukaan ( double r, double t){
        return 2*Math.PI*r*(r+t);
    }
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double t = input.nextDouble();

        double LuasPermukaan = hitungLuasPermukaan (r,t);

        System.out.println("Jari-jari = " + r);
        System.out.println("Tinggi = " + t);
        System.out.println("Luas Permukaan = " + LuasPermukaan);

        input.close();
    }
    
     
}
