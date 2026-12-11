class KendaraanMember extends Kendaraan {
    private boolean member;

    public void setMember(boolean member) {
        this.member = member;
    }

    public boolean getMember() {
        return member;
    }

    public double hitungDiskon(double total) {
        return member ? total * 0.10 : 0;
    }

    public double hitungTotalBayar(double total) {
        return total - hitungDiskon(total);
    }
}