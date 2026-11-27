public class Kendaraan {
    private String plat;
    private String merk;
    private String pemilik;
    private boolean member;

    // Constructor
    public Kendaraan(String plat, String merk,
                     String pemilik, boolean member) {
        this.plat = plat;
        this.merk = merk;
        this.pemilik = pemilik;
        this.member = member;
    }

    // Setter
    public void setPlat(String plat) {
        this.plat = plat;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setPemilik(String pemilik) {
        this.pemilik = pemilik;
    }

    public void setMember(boolean member) {
        this.member = member;
    }

    // Getter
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