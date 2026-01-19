import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataTransaksiFrame extends JFrame {
    // inheritance: JFrame

    JTable table;
    DefaultTableModel model;
    PengelolaTransaksi pt = new PengelolaTransaksi();

    JLabel lblSaldo; // ← TAMBAHAN UNTUK SALDO AKHIR

    public DataTransaksiFrame() {
        setTitle("Data Transaksi Keuangan");
        setSize(750, 450);
        setLocationRelativeTo(null);

        // background
        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(55, 130, 255),
                        0, getHeight(), new Color(147, 197, 253)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        background.setLayout(new BorderLayout(10, 10));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // judul
        JLabel title = new JLabel("Data Transaksi Keuangan");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(title, BorderLayout.NORTH);

        // card utama
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // tabel
        model = new DefaultTableModel(
                new String[]{"ID", "Tanggal", "Kategori", "Deskripsi", "Nominal"}, 0
        );
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(37, 99, 235));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        card.add(scrollPane, BorderLayout.CENTER);

        // ===== PANEL SALDO AKHIR =====
        JPanel panelSaldo = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelSaldo.setBackground(Color.WHITE);

        lblSaldo = new JLabel("Saldo Akhir : Rp 0");
        lblSaldo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSaldo.setForeground(new Color(22, 163, 74));

        panelSaldo.add(lblSaldo);
        card.add(panelSaldo, BorderLayout.SOUTH);
        // ============================

        background.add(card, BorderLayout.CENTER);

        add(background);
        loadData();
        setVisible(true);
    }

    private void loadData() {
        model.setRowCount(0);
        int totalSaldo = 0;

        for (Transaksi t : pt.getSemuaTransaksi()) {
            model.addRow(new Object[]{
                    t.getId(),
                    t.getTanggal(),
                    t.getKategori(),
                    t.getDeskripsi(),
                    t.getNominal()
            });

            totalSaldo += t.getNominal(); // hitung saldo
        }

        lblSaldo.setText("Saldo Akhir : Rp " + totalSaldo); // tampilkan saldo
    }
}
