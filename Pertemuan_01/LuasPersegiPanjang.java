public class LuasPersegiPanjang {
    static double hitungLuas (double panjang, double lebar){
        return panjang*lebar;
    }

    public static void main (String[] args){
        double panjang = 20;
        double lebar = 10;
        double luas = hitungLuas(panjang,lebar);

        System.out.println("Panjang :" + panjang);
        System.out.println("Lebar :" + lebar);
        System.out.println("Luas :" + luas);
    }
    
}
