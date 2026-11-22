package P7;

import java.util.Scanner;

class PersegiPanjang
{
    double panjang;
    double lebar;

    double hitungKeliling()
    {
        return 2 * (panjang + lebar);
    }

    double hitungLuas()
    {
        return panjang * lebar;
    }
}

public class Soal2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROGRAM MENGHITUNG KELILING PERSEGI PANJANG ===");
        System.out.print("Masukkan panjang : ");
        double p = sc.nextDouble();
        System.out.print("Masukkan lebar   : ");
        double l = sc.nextDouble();

        PersegiPanjang pp = new PersegiPanjang();
        pp.panjang = p;
        pp.lebar = l;

        System.out.println("\n--- Hasil Perhitungan Objek Persegi Panjang ---");
        System.out.println("Panjang  : " + pp.panjang);
        System.out.println("Lebar    : " + pp.lebar);
        System.out.println("Keliling : " + pp.hitungKeliling());
        System.out.println("Luas     : " + pp.hitungLuas());
    }
}
