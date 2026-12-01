package Jobsheet12;

import java.util.Scanner;

public class RekapLaundry06 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(String[] layanan, int[] harga,
                          int[][] data, int jumlahLayanan,
                          int jumlahHari) {

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();

            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }

            sc.nextLine();
        }
    }

    static void tampilData(String[] layanan, int[][] data,
                           int jumlahLayanan, int jumlahHari) {

        System.out.println("\n===== TABEL LAUNDRY =====");

        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.printf("%-18s", layanan[i]);

            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-12d", data[i][j]);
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

    static int hariTersibuk(int[][] data, int jumlahHari) {
        int indeks = 0;

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][indeks];
            }

            if (totalHari > totalTerbesar) {
                indeks = j;
            }
        }

        return indeks;
    }

    static void hasil(String[] layanan, int[] harga, int[][] data,
                      int jumlahLayanan, int jumlahHari) {

        int totalPendapatan = 0;
        int terbesar = 0;

        System.out.println("\n===== HASIL REKAP =====");

        for (int i = 0; i < jumlahLayanan; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(layanan[i] + ": "
                    + totalBerat + " kg");

            System.out.println("Pendapatan: Rp " + pendapatan);

            if (totalBerat > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }

        System.out.println("\nLayanan tertinggi: " + layanan[terbesar]);

        System.out.println("Total berat: "
                + totalPerLayanan(data, terbesar) + " kg");

        int hari = hariTersibuk(data, jumlahHari);

        System.out.println("Hari tersibuk: Hari ke-" + (hari + 1));

        System.out.println("Total pendapatan: Rp " + totalPendapatan);
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan atau hari tidak valid.");
            sc.close();
            return;
        }

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputData(layanan, harga, data,
                jumlahLayanan, jumlahHari);

        tampilData(layanan, data,
                jumlahLayanan, jumlahHari);

        hasil(layanan, harga, data,
                jumlahLayanan, jumlahHari);

        sc.close();
    }
}