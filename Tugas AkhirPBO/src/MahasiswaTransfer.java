public class MahasiswaTransfer extends Mahasiswa {

    public MahasiswaTransfer(String nama, String nim, double nilaiTes) {
        super(nama, nim, nilaiTes);
    }

    @Override
    public String hitungHasil() {
        if (getNilaiTes() >= 65) {
            return "LULUS (Transfer)";
        } else {
            return "TIDAK LULUS (Transfer)";
        }
    }
}
