package P8;

import java.util.Scanner;

class Faktorial
{
    long hitung(int n)
    {
        long hasil = 1;
        for (int i = 1; i <= n; i++)
        {
            hasil *= i;
        }
        return hasil;
    }
}

public class Soal1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Faktorial f = new Faktorial();

        System.out.println("=== PROGRAM NILAI FAKTORIAL ===");
        System.out.print("Masukkan bilangan bulat: ");
        int n = sc.nextInt();

        if (n < 0)
        {
            System.out.println("Bilangan harus non-negatif.");
        }
        else
        {
            long hasil = f.hitung(n);
            System.out.println("Nilai faktorial dari " + n + "! adalah: " + hasil);
        }
    }
}
