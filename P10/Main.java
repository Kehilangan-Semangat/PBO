package P10;

import java.util.Scanner;

public class Main
{
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        int pilihan;

        do
        {
            System.out.println("==================================================");
            System.out.println("   PRAKTIKUM PBO - PEWARISAN SIFAT OBJEK LANJUTAN ");
            System.out.println("==================================================");
            System.out.println("1. Soal 1: Polimorfisme Bentuk");
            System.out.println("2. Soal 2: Interface Data Universitas Cianjur");
            System.out.println("3. Soal 3: Produk, Komik, dan Games (Override)");
            System.out.println("4. Soal 4: Produk, Komik, dan Games (Protected)");
            System.out.println("5. Soal 5: Produk, Komik, dan Games (Setter & Getter)");
            System.out.println("6. Soal 6: Produk, Komik, dan Games (Abstract Class)");
            System.out.println("7. Soal 7: Diagram Kendaraan");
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
