package P8;

class Bilangan
{
    int nilai;

    public Bilangan(int nilai)
    {
        this.nilai = nilai;
    }

    public void kaliDua(Bilangan b)
    {
        b.nilai *= 2;
    }
}

public class Soal7
{
    public static void main(String[] args)
    {
        System.out.println("=== PROGRAM BARISAN ANGKA (PASS-BY-REFERENCE) ===");
        System.out.println("Penerapan Konsep Pass-By-Reference (Bab 8.5)\n");

        Bilangan bil = new Bilangan(6);

        System.out.print("Barisan Angka: { ");
        for (int i = 0; i < 5; i++)
        {
            if (i > 0)
            {
                bil.kaliDua(bil);
            }

            System.out.print(bil.nilai);

            if (i < 4)
            {
                System.out.print(", ");
            }
        }
        System.out.println(" }");

        System.out.println("\n--- Rincian Proses Perubahan Nilai Referensi ---");
        Bilangan ref = new Bilangan(6);
        System.out.println("Suku 1 (nilai awal)             : " + ref.nilai);
        for (int i = 2; i <= 5; i++)
        {
            ref.kaliDua(ref);
            System.out.println("Suku " + i + " (setelah dioperasikan method) : " + ref.nilai);
        }
    }
}
