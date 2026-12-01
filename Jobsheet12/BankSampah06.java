package Jobsheet12;
import java.util.Scanner;

public class BankSampah06 {

    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + ": ");
            setoran[i] = sc.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n===== DATA SETORAN =====");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": "
                    + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double berat : setoran) {
            total += berat;
        }

        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeks = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) {
                indeks = i;
            }
        }

        return indeks;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah tidak valid.");
            sc.close();
            return;
        }

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\nTotal seluruh setoran: "
                + totalSetoran(setoran) + " kg");

        System.out.println("\n===== SALDO NASABAH =====");

        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);

            System.out.println("Nasabah " + (i + 1)
                    + ": Rp " + saldo);
        }

        int terbesar = nasabahTerbanyak(setoran);

        System.out.println("\nSetoran terbesar: Nasabah "
                + (terbesar + 1));

        System.out.println("Berat setoran: "
                + setoran[terbesar] + " kg");

        sc.close();
    }
}