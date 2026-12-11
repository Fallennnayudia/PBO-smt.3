public class VolumeKubus {
    static int hitungVolume(int sisi){
        return sisi*sisi*sisi;
    }
    public static void main (String[] args){
        int sisi = 10;
        int volume = hitungVolume(sisi);

        System.out.println("Sisi : " + sisi);
        System.out.println("Volume : " + volume);
    }

    
}
