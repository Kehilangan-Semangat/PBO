package P7;

class Kotak
{
    double panjang;
    double lebar;
    double tinggi;

    double hitungVolume()
    {
        return panjang * lebar * tinggi;
    }
}

public class Soal1
{
    public static void main(String[] args)
    {
        System.out.println("=== PENJELASAN MEKANISME KELAS MENJADI OBJEK ===");
        System.out.println("1. Kelas (Class):");
        System.out.println("   Merupakan cetak biru (blueprint) atau template yang mendefinisikan");
        System.out.println("   atribut (data/state) dan method (perilaku/behavior).");
        System.out.println("2. Mekanisme Instansiasi Objek:");
        System.out.println("   - Deklarasi referensi: Kotak k;");
        System.out.println("   - Alokasi memori heap: menggunakan keyword 'new', contoh: new Kotak();");
        System.out.println("   - Pemanggilan konstruktor: menginisialisasi state objek baru.");
        System.out.println("   - Variabel referensi menyimpan alamat objek di memori heap.");
        System.out.println("3. Penggunaan Objek:");
        System.out.println("   - Mengisi nilai atribut: k.panjang = 4; k.lebar = 3; k.tinggi = 2;");
        System.out.println("   - Memanggil method objek: k.hitungVolume();");

        System.out.println("\n=== CONTOH PROGRAM INSTANSIASI OBJEK ===");
        Kotak kotak1 = new Kotak();
        kotak1.panjang = 4;
        kotak1.lebar = 3;
        kotak1.tinggi = 2;

        System.out.println("Objek kotak1 berhasil dibuat di memori.");
        System.out.println("Nilai panjang : " + kotak1.panjang);
        System.out.println("Nilai lebar   : " + kotak1.lebar);
        System.out.println("Nilai tinggi  : " + kotak1.tinggi);
        System.out.println("Volume kotak1 : " + kotak1.hitungVolume());
    }
}
