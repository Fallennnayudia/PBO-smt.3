class Buku{
    String judul, penulis;
    int tahunTerbit;

    public Buku(String judul, String penulis, int tahunTerbit){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
    public void TampilkanInfo(){
        System.out.println("Judul Buku : " + judul);
        System.out.println("Nama Penulis : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }
}
public class main{
    public static void main (String[] args){
        System.out.println("====Data Buku");

        Buku buku1 = new Buku("Laskar Pelangi", "Risky Anugrah", 2004);
        buku1.TampilkanInfo();

        Buku buku2 = new Buku("Laut Bercerita", "Fandi Afan", 2007);
        buku2.TampilkanInfo();
        
    }
}

