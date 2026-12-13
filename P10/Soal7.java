package P10;

public class Soal7
{
    static class Kendaraan
    {
        public String model;

        public Kendaraan(String model)
        {
            this.model = model;
        }

        public void informasi()
        {
            System.out.println("Model Kendaraan : " + this.model);
        }
    }

    static class Mobil extends Kendaraan
    {
        public String nama;
        public String jenis;

        public Mobil(String model, String nama, String jenis)
        {
            super(model);
            this.nama = nama;
            this.jenis = jenis;
        }

        @Override
        public void informasi()
        {
            System.out.println("Mobil");
            System.out.println("Model : " + this.model);
            System.out.println("Nama  : " + this.nama);
            System.out.println("Jenis : " + this.jenis);
        }
    }

    static class Pesawat extends Kendaraan
    {
        public String nama;
        public String jenis;

        public Pesawat(String model, String nama, String jenis)
        {
            super(model);
            this.nama = nama;
            this.jenis = jenis;
        }

        @Override
        public void informasi()
        {
            System.out.println("Pesawat");
            System.out.println("Model : " + this.model);
            System.out.println("Nama  : " + this.nama);
            System.out.println("Jenis : " + this.jenis);
        }
    }

    static class KapalLaut extends Kendaraan
    {
        public String nama;
        public String jenis;

        public KapalLaut(String model, String nama, String jenis)
        {
            super(model);
            this.nama = nama;
            this.jenis = jenis;
        }

        @Override
        public void informasi()
        {
            System.out.println("Kapal Laut");
            System.out.println("Model : " + this.model);
            System.out.println("Nama  : " + this.nama);
            System.out.println("Jenis : " + this.jenis);
        }
    }

    public static void main(String[] args)
    {
        Kendaraan mobil = new Mobil("Darat", "Toyota Avanza", "MPV");
        Kendaraan pesawat = new Pesawat("Udara", "Boeing 737", "Pesawat Komersial");
        Kendaraan kapal = new KapalLaut("Laut", "KM Kelud", "Kapal Penumpang");

        System.out.println("=== INFORMASI KENDARAAN ===");
        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }
}
