package P7;

import java.util.Scanner;

class TebakLahir
{
    int hitungTrik(int bulan, int tanggal)
    {
        int langkah1 = bulan * 2;
        int langkah2 = langkah1 + 5;
        int langkah3 = langkah2 * 50;
        int langkah4 = langkah3 + tanggal;
        int hasil = langkah4 - 250;
        return hasil;
    }

    void tampilkanLangkah(int bulan, int tanggal)
    {
        int langkah1 = bulan * 2;
        int langkah2 = langkah1 + 5;
        int langkah3 = langkah2 * 50;
        int langkah4 = langkah3 + tanggal;
        int hasil = langkah4 - 250;

        System.out.println("Langkah 1: Bulan lahir (" + bulan + ") dikali 2 = " + langkah1);
        System.out.println("Langkah 2: Hasil (" + langkah1 + ") ditambah 5 = " + langkah2);
        System.out.println("Langkah 3: Hasil (" + langkah2 + ") dikali 50 = " + langkah3);
        System.out.println("Langkah 4: Hasil (" + langkah3 + ") ditambah tanggal (" + tanggal + ") = " + langkah4);
        System.out.println("Langkah 5: Hasil (" + langkah4 + ") dikurangi 250 = " + hasil);
    }
}

public class Soal3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        TebakLahir tebak = new TebakLahir();

        System.out.println("=== TRIK MENEBAK BULAN DAN TANGGAL LAHIR ===");
        System.out.print("Masukkan angka bulan lahir (1-12) : ");
        int bulan = sc.nextInt();
        System.out.print("Masukkan tanggal lahir (1-31)      : ");
        int tanggal = sc.nextInt();

        System.out.println("\n--- Proses Perhitungan Trik ---");
        tebak.tampilkanLangkah(bulan, tanggal);

        int hasilAkhir = tebak.hitungTrik(bulan, tanggal);
        System.out.println("\nHasil Akhir Digit Angka : " + hasilAkhir);
        System.out.println("Keterangan: Digit angka menunjukkan Bulan " + (hasilAkhir / 100) + " dan Tanggal " + (hasilAkhir % 100));
    }
}
