package P9;

public class Soal5
{
    static class Produk
    {
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis)
        {
            this.judul = judul;
            this.penulis = penulis;
        }
    }

    static class Komik extends Produk
    {
        public Komik(String judul, String penulis)
        {
            super(judul, penulis);
        }

        public void getInfoProduk()
        {
            System.out.println("Komik - Judul: " + this.judul + ", Penulis: " + this.penulis);
        }
    }

    static class Games extends Produk
    {
        public Games(String judul, String penulis)
        {
            super(judul, penulis);
        }

        public void getInfoProduk()
        {
            System.out.println("Games - Judul: " + this.judul + ", Penulis: " + this.penulis);
        }
    }

    public static void main(String[] args)
    {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games game = new Games("The Witcher 3", "CD Projekt Red");

        System.out.println("=== PROGRAM DATA PRODUK ===");
        komik.getInfoProduk();
        game.getInfoProduk();
    }
}
