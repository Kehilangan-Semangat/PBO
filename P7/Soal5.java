package P7;

import java.util.Scanner;

class OperasiRekursif
{
    long faktorial(int n)
    {
        if (n <= 1)
        {
            return 1;
        }
        else
        {
            return n * faktorial(n - 1);
        }
    }

    int jumlahDeret(int n)
    {
        if (n <= 1)
        {
            return 1;
        }
        else
        {
            return n + jumlahDeret(n - 1);
        }
    }
}

public class Soal5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        OperasiRekursif rek = new OperasiRekursif();

        System.out.println("=== PROGRAM METHOD REKURSIF ===");
        System.out.print("Masukkan sebuah bilangan bulat positif: ");
        int angka = sc.nextInt();

        long hasilFaktorial = rek.faktorial(angka);
        int hasilDeret = rek.jumlahDeret(angka);

        System.out.println("\n--- Hasil Eksekusi Method Rekursif ---");
        System.out.println("Faktorial dari " + angka + " (" + angka + "!) = " + hasilFaktorial);
        System.out.println("Penjumlahan deret 1 sampai " + angka + " = " + hasilDeret);
    }
}
