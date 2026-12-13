package P10;

public class Soal1
{
    static class Bentuk
    {
        public double luas()
        {
            return 0;
        }
    }

    static class PersegiPanjang extends Bentuk
    {
        private double panjang;
        private double lebar;

        public PersegiPanjang(double panjang, double lebar)
        {
            this.panjang = panjang;
            this.lebar = lebar;
        }

        @Override
        public double luas()
        {
            return this.panjang * this.lebar;
        }
    }

    static class BujurSangkar extends Bentuk
    {
        private double sisi;

        public BujurSangkar(double sisi)
        {
            this.sisi = sisi;
        }

        @Override
        public double luas()
        {
            return this.sisi * this.sisi;
        }
    }

    static class Segitiga extends Bentuk
    {
        private double alas;
        private double tinggi;

        public Segitiga(double alas, double tinggi)
        {
            this.alas = alas;
            this.tinggi = tinggi;
        }

        @Override
        public double luas()
        {
            return 0.5 * this.alas * this.tinggi;
        }
    }

    static class Lingkaran extends Bentuk
    {
        private double jariJari;

        public Lingkaran(double jariJari)
        {
            this.jariJari = jariJari;
        }

        @Override
        public double luas()
        {
            return Math.PI * this.jariJari * this.jariJari;
        }
    }

    public static void main(String[] args)
    {
        System.out.println("=== POLIMORFISME BENTUK ===");

        Bentuk bentuk;

        bentuk = new PersegiPanjang(8, 5);
        System.out.println("Luas Persegi Panjang (8 x 5) : " + bentuk.luas());

        bentuk = new BujurSangkar(6);
        System.out.println("Luas Bujur Sangkar (sisi 6)  : " + bentuk.luas());

        bentuk = new Segitiga(10, 4);
        System.out.println("Luas Segitiga (alas 10, t 4) : " + bentuk.luas());

        bentuk = new Lingkaran(7);
        System.out.printf("Luas Lingkaran (r 7)         : %.2f%n", bentuk.luas());
    }
}
