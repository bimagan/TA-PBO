import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Pendaftaran {

    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    public void tampilkanSemua() {
        for (Mahasiswa mhs : daftarMahasiswa) {
            System.out.println("Nama  : " + mhs.getNama());
            System.out.println("NIM   : " + mhs.getNim());
            System.out.println("Hasil : " + mhs.hitungHasil());
            System.out.println("-----------------------");
        }
    }

    public void simpanKeFile() {
        try {
            FileWriter writer = new FileWriter("hasil_pendaftaran.txt");
            for (Mahasiswa mhs : daftarMahasiswa) {
                writer.write(
                        mhs.getNama() + " | " +
                                mhs.getNim() + " | " +
                                mhs.hitungHasil() + "\n"
                );
            }
            writer.close();
            System.out.println("Data berhasil disimpan ke file!");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file!");
        }
    }
}
