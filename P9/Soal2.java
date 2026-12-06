package P9;

class BangunSegitiga
{
    protected double alas;
    protected double tinggi;
}

class Segitiga extends BangunSegitiga
{
    public void setAlas(double alas)
    {
        this.alas = alas;
    }

    public void setTinggi(double tinggi)
    {
        this.tinggi = tinggi;
    }

    public double hitungLuas()
    {
        return 0.5 * this.alas * this.tinggi;
    }
}

public class Soal2
{
    public static void main(String[] args)
    {
        Segitiga segitiga = new Segitiga();

        System.out.println("=== PROGRAM MENGHITUNG LUAS SEGITIGA ===");
        System.out.print("Masukkan alas segitiga   : ");
        double alas = Main.sc.nextDouble();
        System.out.print("Masukkan tinggi segitiga : ");
        double tinggi = Main.sc.nextDouble();

        segitiga.setAlas(alas);
        segitiga.setTinggi(tinggi);

        System.out.println("Luas segitiga adalah     : " + segitiga.hitungLuas());
    }
}
