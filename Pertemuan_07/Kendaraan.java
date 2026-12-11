public class Kendaraan {
    private String plat;
    private String merk;
    private String pemilik;
    private boolean member;

    public Kendaraan(String plat, String merk, String pemilik, boolean member) {
        this.plat = plat;
        this.merk = merk;
        this.pemilik = pemilik;
        this.member = member;
    }

    public String getPlat() {
        return plat;
    }

    public String getMerk() {
        return merk;
    }

    public String getPemilik() {
        return pemilik;
    }

    public boolean getMember() {
        return member;
    }
}