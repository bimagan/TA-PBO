

public abstract class Mahasiswa {
    private String nama;
    private String nim;
    protected double nilaiTes;


    public Mahasiswa(String nama, String nim, double nilaiTes) {
        this.nama = nama;
        this.nim = nim;
        this.nilaiTes = nilaiTes;
    }

    // getter
    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public double getNilaiTes() {
        return nilaiTes;
    }

    // polimorfisme
    public abstract String hitungHasil();
}
