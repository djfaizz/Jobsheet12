package Jobsheet12;

import java.util.Scanner;

public class HitungBalok06 {

    static int hitungLuas(int pjg, int lb) {
        return pjg * lb;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (p * l + p * t + l * t);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        int t = input.nextInt();

        int luas = hitungLuas(p, l);
        int volume = hitungVolume(t, p, l);
        int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);

        System.out.println("Luas persegi panjang adalah " + luas);
        System.out.println("Volume balok adalah " + volume);
        System.out.println("Luas permukaan balok adalah " + luasPermukaan);

        input.close();
    }
}