package P7;

import java.util.Scanner;

class DataMahasiswa
{
    private String nama;
    private String npm;
    private String kelas;

    public DataMahasiswa(String nama, String npm, String kelas)
    {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    public void tampilkanData()
    {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class Soal7
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== INPUT DAN TAMPIL DATA MAHASISWA (KEYWORD THIS) ===");
        System.out.print("Masukkan Nama  : ");
        String nama = sc.nextLine();
        System.out.print("Masukkan NPM   : ");
        String npm = sc.nextLine();
        System.out.print("Masukkan Kelas : ");
        String kelas = sc.nextLine();

        DataMahasiswa mhs = new DataMahasiswa(nama, npm, kelas);

        System.out.println("\n--- Data Mahasiswa yang Berhasil Disimpan ---");
        mhs.tampilkanData();
    }
}
