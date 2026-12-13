package P10;

public class Soal2
{
    interface DataUniversitas
    {
        void tampilData();
    }

    static class UniversitasCianjur implements DataUniversitas
    {
        private String namaUniversitas;
        private String alamat;
        private String telepon;
        private String provinsi;
        private String negara;

        public UniversitasCianjur(String namaUniversitas, String alamat, String telepon, String provinsi, String negara)
        {
            this.namaUniversitas = namaUniversitas;
            this.alamat = alamat;
            this.telepon = telepon;
            this.provinsi = provinsi;
            this.negara = negara;
        }

        @Override
        public void tampilData()
        {
            System.out.println("Data Universitas Cianjur");
            System.out.println("Nama Universitas : " + this.namaUniversitas);
            System.out.println("Alamat           : " + this.alamat);
            System.out.println("Telepon          : " + this.telepon);
            System.out.println("Provinsi         : " + this.provinsi);
            System.out.println("Negara           : " + this.negara);
        }
    }

    public static void main(String[] args)
    {
        DataUniversitas univ = new UniversitasCianjur(
            "Universitas Suryakancana",
            "Pasir Gede",
            "08123-3210-3123",
            "Jawa Barat",
            "Indonesia"
        );

        univ.tampilData();
    }
}
