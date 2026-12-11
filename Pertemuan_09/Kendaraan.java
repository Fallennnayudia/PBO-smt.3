class Kendaraan extends SistemServisBengkel {
    private String plat, merk, pemilik;

    public void setData(String plat, String merk, String pemilik) {
        this.plat = plat;
        this.merk = merk;
        this.pemilik = pemilik;
    }

    public String getPlat() { return plat; }
    public String getMerk() { return merk; }
    public String getPemilik() { return pemilik; }
}