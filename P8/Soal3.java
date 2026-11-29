package P8;

import java.util.Scanner;

class KonversiBiner
{
    String keBiner(int desimal)
    {
        if (desimal == 0)
        {
            return "0";
        }

        String biner = "";
        int temp = desimal;

        while (temp > 0)
        {
            int sisa = temp % 2;
            biner = sisa + biner;
            temp = temp / 2;
        }

        return biner;
    }
}

public class Soal3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        KonversiBiner kb = new KonversiBiner();

        System.out.println("=== PROGRAM KONVERSI BILANGAN BULAT KE BINER ===");
        System.out.print("Masukkan bilangan desimal: ");
        int desimal = sc.nextInt();

        if (desimal < 0)
        {
            System.out.println("Masukkan bilangan bulat non-negatif.");
        }
        else
        {
            String biner = kb.keBiner(desimal);
            System.out.println("Hasil konversi ke biner: " + biner);
        }
    }
}
