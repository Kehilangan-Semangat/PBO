package P7;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do
        {
            System.out.println("==================================================");
            System.out.println("        PRAKTIKUM PBO - KELAS DAN OBJEK           ");
            System.out.println("==================================================");
            System.out.println("1. Mekanisme Kelas Menjadi Objek");
            System.out.println("2. Keliling Persegi Panjang (Method)");
            System.out.println("3. Trik Tebak Bulan & Tanggal Lahir (Method Parameter)");
            System.out.println("4. Sumpah Pemuda (Constructor & Method)");
            System.out.println("5. Method Rekursif (Faktorial & Deret)");
            System.out.println("6. Civitas Akademika Fakultas Teknik (Hubungan Kelas)");
            System.out.println("7. Data Mahasiswa (Keyword this)");
            System.out.println("0. Keluar");
            System.out.println("==================================================");
            System.out.print("Pilih menu (0-7): ");
            pilihan = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (pilihan)
            {
                case 1:
                    Soal1.main(null);
                    break;
                case 2:
                    Soal2.main(null);
                    break;
                case 3:
                    Soal3.main(null);
                    break;
                case 4:
                    Soal4.main(null);
                    break;
                case 5:
                    Soal5.main(null);
                    break;
                case 6:
                    Soal6.main(null);
                    break;
                case 7:
                    Soal7.main(null);
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Masukkan angka antara 0 sampai 7.");
                    break;
            }

            System.out.println();
        }
        while (pilihan != 0);

        sc.close();
    }
}
