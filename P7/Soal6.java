package P7;

class Civitas
{
    protected String nama;
    protected String status;

    public Civitas(String nama, String status)
    {
        this.nama = nama;
        this.status = status;
    }

    public void tampilkanData()
    {
        System.out.println("Nama   : " + this.nama);
        System.out.println("Status : " + this.status);
    }
}

class Dosen extends Civitas
{
    private String nidn;

    public Dosen(String nama, String nidn)
    {
        super(nama, "Dosen Fakultas Teknik");
        this.nidn = nidn;
    }

    @Override
    public void tampilkanData()
    {
        super.tampilkanData();
        System.out.println("NIDN   : " + this.nidn);
    }
}

class Mahasiswa extends Civitas
{
    private String npm;

    public Mahasiswa(String nama, String npm)
    {
        super(nama, "Mahasiswa Fakultas Teknik");
        this.npm = npm;
    }

    @Override
    public void tampilkanData()
    {
        super.tampilkanData();
        System.out.println("NPM    : " + this.npm);
    }
}

class Staff extends Civitas
{
    private String nip;

    public Staff(String nama, String nip)
    {
        super(nama, "Staff Fakultas Teknik");
        this.nip = nip;
    }

    @Override
    public void tampilkanData()
    {
        super.tampilkanData();
        System.out.println("NIP    : " + this.nip);
    }
}

public class Soal6
{
    public static void main(String[] args)
    {
        System.out.println("=== CIVITAS AKADEMIKA FAKULTAS TEKNIK ===");

        Dosen dsn = new Dosen("Muhammad Arga, S.T M.T", "0412058001");
        Mahasiswa mhs = new Mahasiswa("Jagung Bakar", "5520123001");
        Staff stf = new Staff("Muhammad Daffa, S.Kom.", "198506152010122003");

        System.out.println("\n[1] Data Dosen:");
        dsn.tampilkanData();

        System.out.println("\n[2] Data Mahasiswa:");
        mhs.tampilkanData();

        System.out.println("\n[3] Data Staff:");
        stf.tampilkanData();

        System.out.println("\n=== PENJELASAN HUBUNGAN KETERKAITAN ANTAR KELAS ===");
        System.out.println("1. Hubungan Pewarisan (Inheritance):");
        System.out.println("   Kelas Dosen, Mahasiswa, dan Staff adalah turunan (subclass) dari kelas Civitas (superclass).");
        System.out.println("   Setiap Dosen, Mahasiswa, maupun Staff 'adalah seorang' Civitas Akademika.");
        System.out.println("2. Hubungan Agregasi (Aggregation):");
        System.out.println("   Fakultas Teknik 'memiliki' komponen civitas akademika berupa Dosen, Mahasiswa, dan Staff.");
    }
}
