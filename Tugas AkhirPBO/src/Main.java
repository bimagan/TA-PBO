import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Pendaftaran daftar = new Pendaftaran();

        System.out.print("Jumlah Mahasiswa: ");
        int jumlah = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));

            System.out.print("Nama: ");
            String nama = input.nextLine();

            System.out.print("NIM: ");
            String nim = input.nextLine();

            System.out.print("Nilai Tes: ");
            double nilai = input.nextDouble();

            System.out.println("Jenis (1.Reguler 2.Beasiswa 3.Transfer): ");
            int jenis = input.nextInt();
            input.nextLine();

            Mahasiswa mhs;

            if (jenis == 1) {
                mhs = new MahasiswaReguler(nama, nim, nilai);
            } else if (jenis == 2) {
                mhs = new MahasiswaBeasiswa(nama, nim, nilai);
            } else {
                mhs = new MahasiswaTransfer(nama, nim, nilai);
            }

            daftar.tambahMahasiswa(mhs);
        }

        System.out.println("\n=== HASIL PENDAFTARAN ===");
        daftar.tampilkanSemua();

        daftar.simpanKeFile();
    }
}
