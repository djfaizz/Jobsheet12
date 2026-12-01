package Jobsheet12;

public class RekapLaundry06 {

    static String[] layanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };

    static String[] hari = {
        "Senin", "Selasa", "Rabu",
        "Kamis", "Jumat", "Sabtu"
    };

    static int[] harga = {
        6000, 8000, 5000, 12000
    };

    static int[][] data = {
        {12, 15, 10, 18, 20, 25},
        {20, 18, 22, 15, 30, 35},
        {8, 5, 10, 7, 6, 12},
        {3, 6, 2, 5, 8, 10}
    };

    static void tampilData() {
        System.out.println("\n===== REKAP LAUNDRY =====");

        System.out.printf("%-18s", "Layanan");

        for (String h : hari) {
            System.out.printf("%-9s", h);
        }

        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-18s", layanan[i]);

            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-9d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int berat : data[idxLayanan]) {
            total += berat;
        }

        return total;
    }

    static void layananTertinggi() {
        int terbesar = 0;

        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }

        System.out.println("\nLayanan tertinggi: " + layanan[terbesar]);
        System.out.println("Total berat: "
                + totalPerLayanan(data, terbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeks = 0;

        for (int j = 1; j < hari.length; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;

            for (int i = 0; i < layanan.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][indeks];
            }

            if (totalHari > totalTerbesar) {
                indeks = j;
            }
        }

        return indeks;
    }

    static void hitungPendapatan() {
        int totalPendapatan = 0;

        System.out.println("\n===== PENDAPATAN LAUNDRY =====");

        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(layanan[i] + ": Rp " + pendapatan);
        }

        System.out.println("Total pendapatan: Rp " + totalPendapatan);
    }

    public static void main(String[] args) {
        tampilData();

        System.out.println("\n===== TOTAL BERAT PER LAYANAN =====");

        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi();

        int tersibuk = hariTersibuk(data);

        System.out.println("\nHari tersibuk: " + hari[tersibuk]);

        hitungPendapatan();
    }
}