package P8;

import java.util.Scanner;

class Pangkat
{
    long hitung(int basis, int eksponen)
    {
        long hasil = 1;
        for (int i = 1; i <= eksponen; i++)
        {
            hasil *= basis;
        }
        return hasil;
    }
}

public class Soal2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Pangkat p = new Pangkat();

        System.out.println("=== PROGRAM NILAI BERPANGKAT ===");
        System.out.print("Masukkan bilangan basis: ");
        int basis = sc.nextInt();
        System.out.print("Masukkan eksponen: ");
        int eksponen = sc.nextInt();

        if (eksponen < 0)
        {
            System.out.println("Eksponen harus non-negatif.");
        }
        else
        {
            long hasil = p.hitung(basis, eksponen);
            System.out.println("Hasil " + basis + " pangkat " + eksponen + " adalah: " + hasil);
        }
    }
}
