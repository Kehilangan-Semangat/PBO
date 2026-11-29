package P8;

class BidangPersegiPanjang
{
    double panjang;
    double lebar;

    public BidangPersegiPanjang(double panjang, double lebar)
    {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas()
    {
        return this.panjang * this.lebar;
    }

    public double hitungLuasBidangHitam(BidangPersegiPanjang bidangDalam)
    {
        return this.hitungLuas() - bidangDalam.hitungLuas();
    }
}

public class Soal5
{
    public static void main(String[] args)
    {
        System.out.println("=== PROGRAM MENGHITUNG LUAS BIDANG HITAM ===");
        System.out.println("Penerapan Konsep Objek Sebagai Parameter (Bab 8.3)\n");

        BidangPersegiPanjang bidangLuar = new BidangPersegiPanjang(10, 5);
        BidangPersegiPanjang bidangDalam = new BidangPersegiPanjang(8, 4);

        System.out.println("Persegi Panjang Luar :");
        System.out.println("Panjang = " + bidangLuar.panjang);
        System.out.println("Lebar   = " + bidangLuar.lebar);
        System.out.println("Luas    = " + bidangLuar.hitungLuas());

        System.out.println("\nPersegi Panjang Dalam (Putih) :");
        System.out.println("Panjang = " + bidangDalam.panjang);
        System.out.println("Lebar   = " + bidangDalam.lebar);
        System.out.println("Luas    = " + bidangDalam.hitungLuas());

        double luasHitam = bidangLuar.hitungLuasBidangHitam(bidangDalam);

        System.out.println("\n--- Hasil Perhitungan Luas Bidang Hitam ---");
        System.out.println("Luas Bidang Hitam = Luas Luar - Luas Dalam");
        System.out.println("Luas Bidang Hitam = " + bidangLuar.hitungLuas() + " - " + bidangDalam.hitungLuas() + " = " + luasHitam);
    }
}
