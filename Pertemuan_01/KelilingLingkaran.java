public class KelilingLingkaran {
    static double hitungKeliling(double r){
        return Math.PI*r;
    }
    public static void main(String[] args){
        double r = 7;
        double keliling = hitungKeliling(r);

        System.out.println("Jari-jari :" + r);
        System.out.println(" Keliling Lingkaran :" + keliling);
    }
    
}
