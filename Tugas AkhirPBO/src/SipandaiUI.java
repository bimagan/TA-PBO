import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;

public class SipandaiUI extends JFrame {

    JTextField txtNama, txtNim, txtNilai;
    JRadioButton rbReguler, rbBeasiswa, rbTransfer;
    JTextArea areaHasil;
    JTable table;
    DefaultTableModel model;

    public SipandaiUI() {
        setTitle("SIPANDAI - Sistem Pendaftaran Mahasiswa");
        setSize(900, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10,10));
        main.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel judul = new JLabel("SISTEM PENDAFTARAN MAHASISWA (SIPANDAI)", JLabel.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        main.add(judul, BorderLayout.NORTH);

        // ================= FORM =================
        JPanel form = new JPanel(new GridLayout(7,2,5,5));
        form.setBorder(BorderFactory.createTitledBorder("Form Pendaftaran"));

        txtNama = new JTextField();
        txtNim = new JTextField();
        txtNilai = new JTextField();

        rbReguler = new JRadioButton("Reguler");
        rbBeasiswa = new JRadioButton("Beasiswa");
        rbTransfer = new JRadioButton("Transfer");

        ButtonGroup group = new ButtonGroup();
        group.add(rbReguler);
        group.add(rbBeasiswa);
        group.add(rbTransfer);

        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("NIM"));
        form.add(txtNim);
        form.add(new JLabel("Nilai Tes"));
        form.add(txtNilai);
        form.add(new JLabel("Jenis"));
        form.add(rbReguler);
        form.add(new JLabel(""));
        form.add(rbBeasiswa);
        form.add(new JLabel(""));
        form.add(rbTransfer);

        // ================= HASIL TEXT =================
        areaHasil = new JTextArea();
        areaHasil.setEditable(false);
        areaHasil.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane hasilScroll = new JScrollPane(areaHasil);
        hasilScroll.setBorder(BorderFactory.createTitledBorder("Log Pendaftaran"));

        model = new DefaultTableModel(
                new String[]{"Nama", "NIM", "Nilai", "Jenis", "Hasil"}, 0
        );
        table = new JTable(model);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Data Mahasiswa"));

        JPanel tengah = new JPanel(new GridLayout(1,3,10,10));
        tengah.add(form);
        tengah.add(hasilScroll);
        tengah.add(tableScroll);

        main.add(tengah, BorderLayout.CENTER);

        JButton btnDaftar = new JButton("DAFTAR");
        btnDaftar.setFont(new Font("Arial", Font.BOLD, 14));

        btnDaftar.addActionListener(e -> daftar());

        JPanel panelBtn = new JPanel();
        panelBtn.add(btnDaftar);

        main.add(panelBtn, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    private void daftar() {
        try {
            if (txtNama.getText().isEmpty() || txtNim.getText().isEmpty() || txtNilai.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
                return;
            }

            double nilai = Double.parseDouble(txtNilai.getText());
            if (nilai < 0 || nilai > 100) {
                JOptionPane.showMessageDialog(this, "Nilai harus 0 - 100");
                return;
            }

            Mahasiswa mhs;
            String jenis;

            if (rbReguler.isSelected()) {
                mhs = new MahasiswaReguler(txtNama.getText(), txtNim.getText(), nilai);
                jenis = "Reguler";
            } else if (rbBeasiswa.isSelected()) {
                mhs = new MahasiswaBeasiswa(txtNama.getText(), txtNim.getText(), nilai);
                jenis = "Beasiswa";
            } else if (rbTransfer.isSelected()) {
                mhs = new MahasiswaTransfer(txtNama.getText(), txtNim.getText(), nilai);
                jenis = "Transfer";
            } else {
                JOptionPane.showMessageDialog(this, "Pilih jenis mahasiswa!");
                return;
            }

            String hasil = mhs.hitungHasil();

            String log =
                    "Nama  : " + mhs.getNama() + "\n" +
                            "NIM   : " + mhs.getNim() + "\n" +
                            "Nilai : " + mhs.getNilaiTes() + "\n" +
                            "Hasil : " + hasil + "\n" +
                            "-------------------------\n";

            areaHasil.append(log);
            model.addRow(new Object[]{
                    mhs.getNama(), mhs.getNim(), mhs.getNilaiTes(), jenis, hasil
            });

            simpanKeFile(log);
            clearForm();

            JOptionPane.showMessageDialog(this, "Pendaftaran berhasil!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nilai harus berupa angka!");
        }
    }

    private void clearForm() {
        txtNama.setText("");
        txtNim.setText("");
        txtNilai.setText("");
        rbReguler.setSelected(false);
        rbBeasiswa.setSelected(false);
        rbTransfer.setSelected(false);
    }

    private void simpanKeFile(String data) {
        try (FileWriter fw = new FileWriter("hasil_pendaftaran.txt", true)) {
            fw.write(data);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan file!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SipandaiUI::new);
    }
}
