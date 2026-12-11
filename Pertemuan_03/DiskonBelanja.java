import java.util.Scanner;

public class DiskonBelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total pembelian: ");
        double total = input.nextDouble();

        double diskon;

        if (total >= 100000) {
            diskon = total * 0.10;
        } else {
            diskon = 0;
        }

        double bayar = total - diskon;

        System.out.println("Total pembelian: Rp" + total);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Total pembayaran: Rp" + bayar);

        input.close();
    }
}