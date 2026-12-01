package Jobsheet12;

import java.util.Scanner;

public class HitungBalok06 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, luas, volume;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        luas = p * l;
        System.out.println("Luas persegi panjang adalah " + luas);

        volume = p * l * t;
        System.out.println("Volume balok adalah " + volume);

        input.close();
    }
}


