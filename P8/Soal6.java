package P8;

import java.util.Scanner;

class HasilRataRata
{
    double total;
    int jumlahData;
    double rataRata;

    public HasilRataRata(double total, int jumlahData, double rataRata)
    {
        this.total = total;
        this.jumlahData = jumlahData;
        this.rataRata = rataRata;
    }

    public void tampilkan()
    {
        System.out.println("Banyak Data : " + this.jumlahData);
        System.out.println("Total Nilai : " + this.total);
        System.out.println("Rata-Rata   : " + this.rataRata);
    }
}

class KumpulanNilai
{
    double[] nilai;

    public KumpulanNilai(double[] nilai)
    {
        this.nilai = nilai;
    }

    public HasilRataRata hitungRataRata()
    {
        double total = 0;
        for (int i = 0; i < this.nilai.length; i++)
        {
            total += this.nilai[i];
        }

        double rata = 0;
        if (this.nilai.length > 0)
        {
            rata = total / this.nilai.length;
        }

        HasilRataRata hasil = new HasilRataRata(total, this.nilai.length, rata);
        return hasil;
    }
}

public class Soal6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROGRAM RATA-RATA NILAI ===");
        System.out.println("Penerapan Objek Sebagai Nilai Kembali (Bab 8.4)\n");

        System.out.print("Masukkan banyak nilai yang akan dihitung: ");
        int n = sc.nextInt();

        double[] data = new double[n];
        for (int i = 0; i < n; i++)
        {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            data[i] = sc.nextDouble();
        }

        KumpulanNilai kumpulan = new KumpulanNilai(data);
        HasilRataRata hasil = kumpulan.hitungRataRata();

        System.out.println("\n--- Hasil Perhitungan (Objek Return) ---");
        hasil.tampilkan();
    }
}
