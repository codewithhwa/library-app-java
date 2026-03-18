/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Nitro
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Image;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;

public class beranda extends javax.swing.JFrame {
    private JPanel panelKatalog;
    private JComboBox<String> comboBoxKategori;

    /**
     * Creates new form beranda
     */
    public beranda() {
        initComponents();
         initComponents();
        String[] kategoriList = {"Semua", "Informatika", "Mesin", "Elektro", "Sipil", "PKK", "Bahasa", "Sosiologi", "Sains", "Biologi"};
         comboBoxKategori = new JComboBox<>(kategoriList);
         comboBoxKategori.setMaximumSize(new Dimension(150, 25));
         comboBoxKategori.setAlignmentX(Component.LEFT_ALIGNMENT);
    
         comboBoxKategori.addActionListener(e -> {
             String selectedKategori = (String) comboBoxKategori.getSelectedItem();
             loadDataBuku(selectedKategori);
    });

        panelKatalog = new JPanel();
        panelKatalog.setLayout(new BoxLayout(panelKatalog, BoxLayout.Y_AXIS));
        panelKatalog.setBackground(new Color(194, 185, 171)); // abu muda
        panelKatalog.add(comboBoxKategori);

        jScrollPane1.setViewportView(panelKatalog);
        jScrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setBorder(null);
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        
        loadDataBuku("Semua"); // load data dari database
}
    
    private void loadDataBuku(String kategoriFilter) {
        Color backgroundWarna = new Color(194, 185, 171);
        Color warnaCard = new Color(245, 241, 235);
        Component combo = comboBoxKategori;
        panelKatalog.removeAll();
        panelKatalog.add(combo);
        panelKatalog.setLayout(new BoxLayout(panelKatalog, BoxLayout.Y_AXIS));
        panelKatalog.setBackground(backgroundWarna);
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM buku";
            if (!kategoriFilter.equals("Semua")) {
                sql += " WHERE kategori = '" + kategoriFilter + "'";
            }
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                String judul = rs.getString("judul");
                String penulis = rs.getString("penulis");
                String kategori = rs.getString("kategori");
                String deskripsi = rs.getString("deskripsi");
                String stok = rs.getString("stok");
                byte[] coverBytes = rs.getBytes("cover");
                
                JPanel card = new JPanel();
                card.setLayout(new BoxLayout(card, BoxLayout.X_AXIS));
                card.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                card.setBackground(warnaCard);
                card.setMaximumSize(new Dimension(300, 200));
                card.setAlignmentX(Component.LEFT_ALIGNMENT);
                card.setOpaque(true);

                JLabel lblCover = new JLabel();
                if (coverBytes != null && coverBytes.length > 0) {
                    try {
                        ImageIcon icon = new ImageIcon(coverBytes);
                        Image img = icon.getImage().getScaledInstance(80, 120, Image.SCALE_SMOOTH);
                        lblCover.setIcon(new ImageIcon(img));
                    } catch (Exception e) {
                        lblCover.setText("Gagal memuat gambar");
                        lblCover.setForeground(Color.GRAY);
                    }
                } else {
                    lblCover.setText("Tidak ada cover");
                    lblCover.setForeground(Color.GRAY);
                }
                
                card.add(lblCover);
                card.add(Box.createRigidArea(new Dimension(10, 0)));
                
                JPanel infoPanel = new JPanel();
                infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
                infoPanel.setBackground(warnaCard);

                JLabel lblJudul = new JLabel("Judul: " + judul);
                JLabel lblPenulis = new JLabel("Penulis: " + penulis);
                JLabel lblKategori = new JLabel("Kategori: " + kategori);
                JLabel lblStok = new JLabel("Stok: " + stok);
                JLabel lblDeskripsi = new JLabel("<html>Deskripsi: " + deskripsi + "</html>");
                JButton btnPinjam = new JButton("Pinjam");

                for (JLabel label : new JLabel[]{lblJudul, lblPenulis, lblKategori, lblStok, lblDeskripsi}) {
                    label.setAlignmentX(Component.LEFT_ALIGNMENT);
                    label.setBorder(BorderFactory.createEmptyBorder(0, 0, 2, 0)); // jarak antar teks
                }
    
                btnPinjam.setAlignmentX(Component.LEFT_ALIGNMENT);
                btnPinjam.setMaximumSize(new Dimension(80, 30));

// Tambahkan ActionListener di sini
                btnPinjam.addActionListener(evt -> {
    // Aksi ketika tombol diklik
                   if (Integer.parseInt(stok) > 0) {
                       JOptionPane.showMessageDialog(this, 
                               "Buku \"" + judul + "\" berhasil dipesan!",
                               "Berhasil", 
                               JOptionPane.INFORMATION_MESSAGE);
        // Di sini bisa ditambahkan logika untuk menyimpan transaksi ke database
    } else {
        JOptionPane.showMessageDialog(this, 
            "Maaf, stok buku \"" + judul + "\" habis!",
            "Gagal", 
            JOptionPane.WARNING_MESSAGE);
    }
});

infoPanel.add(lblJudul);
infoPanel.add(lblPenulis);
infoPanel.add(lblKategori);
infoPanel.add(lblStok);
infoPanel.add(lblDeskripsi);
infoPanel.add(Box.createVerticalStrut(4));
infoPanel.add(btnPinjam);

card.add(infoPanel);
panelKatalog.add(Box.createVerticalStrut(8));
panelKatalog.add(card);
}

            panelKatalog.revalidate();
            panelKatalog.repaint();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    
   

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jButton1 = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(194, 185, 171));

        jPanel1.setBackground(new java.awt.Color(120, 95, 68));
        jPanel1.setPreferredSize(new java.awt.Dimension(0, 44));

        jButton5.setBackground(new java.awt.Color(120, 95, 68));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/HOME.png"))); // NOI18N
        jButton5.setBorder(null);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(83, 66, 47));
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/search.png"))); // NOI18N
        jButton6.setBorder(null);
        jButton6.setContentAreaFilled(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(jButton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton6)
                .addGap(76, 76, 76))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton5)
                    .addComponent(jButton6))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Komputer, Informasi & Umum", "Filsafat & Psikologi", "Agama", "Ilmu Sosial", "Bahasa", "Ilmu Pengetahuan Alam", "Teknologi & Ilmu Terapan", "Seni & Rekreasi", "Sastra", "Sejarah & Geografi" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jButton1.setText("Admin");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 348, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(113, 113, 113)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 640, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    this.dispose(); // Nutup halaman login
    new beranda().setVisible(true);    // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
    this.dispose(); // Nutup halaman login
    new search().setVisible(true); 
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    new berandaadmin().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(beranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(beranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(beranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(beranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new beranda().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
