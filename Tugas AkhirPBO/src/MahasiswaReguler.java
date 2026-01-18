public class MahasiswaReguler extends Mahasiswa {

    public MahasiswaReguler(String nama, String nim, double nilaiTes) {
        super(nama, nim, nilaiTes);
    }

    @Override
    public String hitungHasil() {
        return nilaiTes >= 60 ? "Lulus (Reguler)" : "Tidak Lulus (Reguler)";
    }
}