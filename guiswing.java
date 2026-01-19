package programperpustakaan;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class guiswing {

    public static void main(String[] args) {

        encapsulasi perpustakaan = new encapsulasi(50);

        JFrame frame = new JFrame("Sistem Perpustakaan mini");
        frame.setSize(350, 300);
        frame.setLayout(null);

        JLabel lblNama = new JLabel("Nama Peminjam:");
        lblNama.setBounds(20, 20, 120, 25);
        frame.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(150, 20, 150, 25);
        frame.add(txtNama);

        JLabel lblJumlah = new JLabel("Jumlah Buku:");
        lblJumlah.setBounds(20, 60, 120, 25);
        frame.add(lblJumlah);

        JTextField txtJumlah = new JTextField();
        txtJumlah.setBounds(150, 60, 150, 25);
        frame.add(txtJumlah);

        JButton btnPinjam = new JButton("Pinjam");
        btnPinjam.setBounds(20, 110, 120, 30);
        frame.add(btnPinjam);

        JButton btnStok = new JButton("Lihat Stok");
        btnStok.setBounds(150, 110, 120, 30);
        frame.add(btnStok);

        btnPinjam.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String nama = txtNama.getText();
                    int jumlah = Integer.parseInt(txtJumlah.getText());

                    if (perpustakaan.pinjamBuku(jumlah)) {
                        JOptionPane.showMessageDialog(frame,
                                "Peminjaman berhasil oleh " + nama);
                    } else {
                        JOptionPane.showMessageDialog(frame,
                                "jumlah tidak boleh 0!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Jumlah buku harus angka!");
                }
            }
        });

        btnStok.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame,
                        "Stok buku saat ini: " + perpustakaan.getStok());
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
