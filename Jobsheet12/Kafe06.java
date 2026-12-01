package Jobsheet12;
import java.util.Scanner;

public class Kafe06 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10%! untuk setiap pembelian.");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga06 (int pilihanMenu, int banyakItem) {
        int [] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        if (pilihanMenu < 1 || pilihanMenu > hargaItems.length) {
            System.out.println("Pilihan menu tidak valid.");
            return 0;
        }

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo,boolean isMember) {

    int diskon = 0;

    if (kodePromo.equalsIgnoreCase("DISKON50")) {
        diskon += total * 50 / 100;
    } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
        diskon += total * 30 / 100;
    } else {
        System.out.println("Kode promo invalid");
    }

    if (isMember) {
        diskon += total * 10 / 100;
    }

    return diskon;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        System.out.print("Jumlah jenis menu yang ingin anda pesan: ");
        int n = sc.nextInt();
        int total = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nomor menu yang ingin anda pesan: ");
            int pilihanMenu = sc.nextInt();
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            total += hitungTotalHarga06(pilihanMenu, banyakItem);
        }

        System.out.print("Masukkan kode promo (jika ada): ");
        String kodePromo = sc.next();
        int diskon = hitungDiskon(total, kodePromo, true);
        total -= diskon;
        System.out.println("Total harga sebelum diskon: Rp " + (total + diskon));
        System.out.println("Diskon yang didapat: Rp " + diskon);
        System.out.println("Total harga untuk pesanan Anda: Rp " + total);
    }
}