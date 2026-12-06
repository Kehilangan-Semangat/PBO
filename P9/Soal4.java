package P9;

class Hewan
{
    protected String nama;

    public void makan()
    {
        System.out.println(this.nama + " sedang makan...");
    }
}

class Kucing extends Hewan
{
    public Kucing(String nama)
    {
        this.nama = nama;
    }

    public String display()
    {
        return this.nama;
    }
}

public class Soal4
{
    public static void main(String[] args)
    {
        Kucing kucing = new Kucing("Milo");

        System.out.println("=== PROGRAM PEWARISAN HEWAN ===");
        System.out.println("Nama hewan : " + kucing.display());
        kucing.makan();
    }
}
