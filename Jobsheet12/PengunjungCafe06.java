package Jobsheet12;

public class PengunjungCafe06 {
    
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {

        System.out.println("Meja " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

     static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);

        System.out.println(hitungTotalBelanja(10000));
        System.out.println(hitungTotalBelanja(10000, 20000, 30000));
        System.out.println(hitungTotalBelanja(10000, 20000, 30000, 40000, 50000));
    }
}