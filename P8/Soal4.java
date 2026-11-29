package P8;

class Kasir
{
    double hargaBarang;
    int jumlahBarang;
    double diskon;

    public Kasir(double hargaBarang)
    {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    public Kasir(double hargaBarang, int jumlahBarang)
    {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    public Kasir(double hargaBarang, int jumlahBarang, double diskon)
    {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    public double hitungTotal()
    {
        double subtotal = this.hargaBarang * this.jumlahBarang;
        double potongan = subtotal * (this.diskon / 100.0);
        return subtotal - potongan;
    }

    public void tampilkanData()
    {
        double subtotal = this.hargaBarang * this.jumlahBarang;
        double potongan = subtotal * (this.diskon / 100.0);
        System.out.println("Harga Barang  : Rp " + this.hargaBarang);
        System.out.println("Jumlah Barang : " + this.jumlahBarang);
        System.out.println("Diskon        : " + this.diskon + " %");
        System.out.println("Subtotal      : Rp " + subtotal);
        System.out.println("Total Bayar   : Rp " + this.hitungTotal());
    }
}

public class Soal4
{
    public static void main(String[] args)
    {
        System.out.println("=== PROGRAM KASIR (OVERLOADING CONSTRUCTOR) ===");

        System.out.println("\n[Kondisi A: Hanya Harga Barang Saja]");
        Kasir k1 = new Kasir(50000);
        k1.tampilkanData();

        System.out.println("\n[Kondisi B: Harga Barang dan Jumlah Barang Saja]");
        Kasir k2 = new Kasir(25000, 3);
        k2.tampilkanData();

        System.out.println("\n[Kondisi C: Data Keseluruhan Diisi Lengkap]");
        Kasir k3 = new Kasir(100000, 2, 15);
        k3.tampilkanData();
    }
}
