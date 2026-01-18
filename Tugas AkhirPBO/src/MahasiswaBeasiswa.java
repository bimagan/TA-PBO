public class MahasiswaBeasiswa extends Mahasiswa {

    public MahasiswaBeasiswa(String nama, String nim, double nilaiTes) {
        super(nama, nim, nilaiTes);
    }

    @Override
    public String hitungHasil() {
        if (getNilaiTes() >= 80) {
            return "LULUS (Beasiswa)";
        } else {
            return "TIDAK LULUS (Beasiswa)";
        }
    }
}
