package P10;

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

        public void setJudul(String judul)
        {
            this.judul = judul;
        }

        public String getJudul()
        {
            return this.judul;
        }

        public void setPenulis(String penulis)
        {
            this.penulis = penulis;
        }

        public String getPenulis()
        {
            return this.penulis;
        }

        public String getInfoProduk()
        {
            return "Judul: " + this.judul + ", Penulis: " + this.penulis;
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

        @Override
        public String getInfoProduk()
        {
            return "Komik - Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Jumlah Halaman: " + this.jumlahHalaman;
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

        @Override
        public String getInfoProduk()
        {
            return "Games - Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Waktu Main: " + this.waktuMain + " jam";
        }
    }

    public static void main(String[] args)
    {
        Komik komik = new Komik(192, "Naruto", "Masashi Kishimoto");
        Games game = new Games(50, "The Witcher 3", "CD Projekt Red");

        System.out.println("=== DATA PRODUK (SETTER & GETTER) ===");
        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());

        komik.setJudul("Naruto Shippuden");
        game.setJudul("The Witcher 3: Wild Hunt");
        game.setPenulis("CD Projekt Red Studio");
        System.out.println("Setelah diubah melalui setter superclass:");
        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
