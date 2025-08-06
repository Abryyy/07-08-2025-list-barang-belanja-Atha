import java.util.Scanner;

public class belanjaBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Mau Beli apa?");
        String namaBarang1 = input.nextLine();

        System.out.println("Harganya berapa? (double)");
        double hargaBarang1 = input.nextDouble();

        System.out.println("Mau Beli apa?");
        String namaBarang2 = input.next();

        System.out.println("Harganya berapa? (double)");
        double hargaBarang2 = input.nextDouble();

        System.out.println("Mau Beli apa?");
        String namaBarang3 = input.next();

        System.out.println("Harganya berapa? (double)");
        double hargaBarang3 = input.nextDouble();

        System.out.println("Nama barang1 : " + namaBarang1);
        System.out.println("Harga barang1 : " + hargaBarang1);

        System.out.println("Nama barang2 : " + namaBarang2);
        System.out.println("Harga barang2 : " + hargaBarang2);

        System.out.println("Nama barang3 : " + namaBarang3);
        System.out.println("Harga barang3 : " + hargaBarang3);

        System.out.println("======================================");

        System.out.println("Barang yang di beli : " + namaBarang1 + " dan " + namaBarang2 + " dan " + namaBarang3);
        System.out.println("harga yang di beli : " + hargaBarang1 + " dan " + hargaBarang2 + " dan " + hargaBarang3);
    }
}
