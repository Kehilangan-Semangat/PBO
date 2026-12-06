package P9;

class HewanBerkaki
{
    protected String jenis;
    protected String contoh;

    public HewanBerkaki(String jenis, String contoh)
    {
        this.jenis = jenis;
        this.contoh = contoh;
    }

    public void tampilkanMacam()
    {
        System.out.println("- " + this.jenis);
    }

    public void tampilkanContoh()
    {
        System.out.println("- " + this.jenis + ": " + this.contoh);
    }
}

class HewanBerkakiDua extends HewanBerkaki
{
    public HewanBerkakiDua()
    {
        super("hewan berkaki dua", "kangguru, ayam, bebek, dll");
    }
}

class HewanBerkakiEnam extends HewanBerkaki
{
    public HewanBerkakiEnam()
    {
        super("hewan berkaki enam", "capung, nyamuk, kupu-kupu, dll");
    }
}

class HewanBerkakiEmpat extends HewanBerkaki
{
    public HewanBerkakiEmpat()
    {
        super("hewan berkaki empat", "kucing, anjing, kuda, dll");
    }
}

class HewanBerkakiDelapan extends HewanBerkaki
{
    public HewanBerkakiDelapan()
    {
        super("hewan berkaki delapan", "kepiting, belalang, laba-laba, dll");
    }
}

public class Soal1
{
    public static void main(String[] args)
    {
        HewanBerkakiDua h2 = new HewanBerkakiDua();
        HewanBerkakiEnam h6 = new HewanBerkakiEnam();
        HewanBerkakiEmpat h4 = new HewanBerkakiEmpat();
        HewanBerkakiDelapan h8 = new HewanBerkakiDelapan();

        System.out.println("Macam-macam hewan:");
        h2.tampilkanMacam();
        h6.tampilkanMacam();
        h4.tampilkanMacam();
        h8.tampilkanMacam();

        System.out.println("Contoh hewan:");
        h2.tampilkanContoh();
        h6.tampilkanContoh();
        h4.tampilkanContoh();
        h8.tampilkanContoh();
    }
}
