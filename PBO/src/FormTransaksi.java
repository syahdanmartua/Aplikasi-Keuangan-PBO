import javax.swing.*;
import java.awt.*;

public class FormTransaksi extends JFrame {
//ini inheritanenya yang saling terhubung
    JTextField tfId, tfTanggal, tfKategori, tfNominal;
    JTextArea taDeskripsi;
    PengelolaTransaksi pt = new PengelolaTransaksi();

    public FormTransaksi() {
        setTitle("Input Transaksi");
        setSize(450, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Backgroundnya
        JPanel background = new JPanel() { //ini yang di ovverride
            @Override
            protected void paintComponent(Graphics g) {
                 super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(16, 185, 129),
                        0, getHeight(), new Color(167, 243, 208)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout());
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //Judulnya
        JLabel title = new JLabel("Input Transaksi Keuangan");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(title, BorderLayout.NORTH);

        //formulir
        JPanel card = new JPanel(new GridLayout(5, 2, 8, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        tfId = new JTextField();
        tfTanggal = new JTextField();
        tfKategori = new JTextField();
        tfNominal = new JTextField();
        taDeskripsi = new JTextArea(3, 20);

        card.add(new JLabel("ID Transaksi"));
        card.add(tfId);
        card.add(new JLabel("Tanggal"));
        card.add(tfTanggal);
        card.add(new JLabel("Kategori"));
        card.add(tfKategori);
        card.add(new JLabel("Deskripsi"));
        card.add(new JScrollPane(taDeskripsi));
        card.add(new JLabel("Nominal"));
        card.add(tfNominal);

        background.add(card, BorderLayout.CENTER);

        //Tombol
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBtn.setOpaque(false);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnLihat = new JButton("Lihat Data");

        btnSimpan.setBackground(new Color(34, 197, 94));
        btnSimpan.setForeground(Color.WHITE);

        btnLihat.setBackground(new Color(59, 130, 246));
        btnLihat.setForeground(Color.WHITE);

        btnSimpan.addActionListener(e -> simpan());
        btnLihat.addActionListener(e -> new DataTransaksiFrame());

        panelBtn.add(btnSimpan);
        panelBtn.add(btnLihat);

        background.add(panelBtn, BorderLayout.SOUTH);

        add(background);
        setVisible(true);
    }

    private void simpan() {
        try {
            Transaksi t = new Transaksi(
                    Integer.parseInt(tfId.getText()),
                    tfTanggal.getText(),
                    tfKategori.getText(),
                    taDeskripsi.getText(),
                    Integer.parseInt(tfNominal.getText())
            );

            pt.tambahTransaksi(t);
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan");

            tfId.setText("");
            tfTanggal.setText("");
            tfKategori.setText("");
            taDeskripsi.setText("");
            tfNominal.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Input tidak valid");
        }
    }
}
