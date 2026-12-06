package P9;

public class Soal6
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
        private int jumlahHalaman;

        public Komik(int jumlahHalaman, String judul, String penulis)
        {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        public void getInfoProduk()
        {
            System.out.println("Komik - Judul: " + this.judul + ", Penulis: " + this.penulis + ", Jumlah Halaman: " + this.jumlahHalaman);
        }
    }

    static class Games extends Produk
    {
        private int waktuMain;

        public Games(int waktuMain, String judul, String penulis)
        {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        public void getInfoProduk()
        {
            System.out.println("Games - Judul: " + this.judul + ", Penulis: " + this.penulis + ", Waktu Main: " + this.waktuMain + " jam");
        }
    }

    public static void main(String[] args)
    {
        Komik komik = new Komik(192, "Naruto", "Masashi Kishimoto");
        Games game = new Games(50, "The Witcher 3", "CD Projekt Red");

        System.out.println("=== PROGRAM DATA PRODUK (SUPER) ===");
        komik.getInfoProduk();
        game.getInfoProduk();
    }
}
