package P7;

class TeksSumpahPemuda
{
    public TeksSumpahPemuda()
    {
        System.out.println("Kami putra dan putri Indonesia,");
    }

    public void tampilkanIkrarPertama()
    {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah air Indonesia.");
    }

    public void tampilkanIkrarKedua()
    {
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
    }

    public void tampilkanIkrarKetiga()
    {
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public void tampilkanSemuaSumpah()
    {
        tampilkanIkrarPertama();
        tampilkanIkrarKedua();
        tampilkanIkrarKetiga();
    }
}

public class Soal4
{
    public static void main(String[] args)
    {
        System.out.println("=== TEKS SUMPAH PEMUDA ===");
        System.out.println("(Kalimat pembuka dicetak oleh Konstruktor):");
        TeksSumpahPemuda sp = new TeksSumpahPemuda();

        System.out.println("\n(Kalimat lanjutan tiga sumpah dipanggil melalui Method):");
        sp.tampilkanSemuaSumpah();
    }
}
