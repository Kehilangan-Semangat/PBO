package P9;

class Kubus
{
    private double sisi;

    public void setSisi(double sisi)
    {
        this.sisi = sisi;
    }

    public double getSisi()
    {
        return this.sisi;
    }

    public double hitungVolume()
    {
        return this.sisi * this.sisi * this.sisi;
    }
}

public class Soal3
{
    public static void main(String[] args)
    {
        Kubus kubus = new Kubus();

        System.out.println("=== PROGRAM MENGHITUNG VOLUME KUBUS ===");
        System.out.print("Masukkan panjang sisi kubus : ");
        double sisi = Main.sc.nextDouble();

        kubus.setSisi(sisi);

        System.out.println("Panjang sisi kubus          : " + kubus.getSisi());
        System.out.println("Volume kubus adalah         : " + kubus.hitungVolume());
    }
}
