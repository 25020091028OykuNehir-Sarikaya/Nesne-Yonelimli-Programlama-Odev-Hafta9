/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package tr.edu.istiklal;
import javax.swing.JOptionPane;

/**
 *
 * @author CASPER
 */
public class RezervasyonSorgula extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RezervasyonSorgula.class.getName());

    /**
     * Creates new form RezervasyonSorgula
     */
  
    private Rezervasyon secili;

    public RezervasyonSorgula() {
        initComponents();
        setLocationRelativeTo(null);
        txaDetay.setEditable(false);
        txaDetay.setFont(new java.awt.Font("Segoe UI", 0, 14));
    }

    private void goster(Rezervasyon r) {
        txaDetay.setText(
                "PNR: " + r.pnr
                + "\nYolcu: " + r.ad + " " + r.soyad
                + "\nUçuş: " + r.ucusNo + " (" + r.havayolu + ")"
                + "\nGüzergah: " + r.nereden + " → " + r.nereye
                + "\nTarih: " + r.tarih + "   Kalkış: " + r.kalkis
                + "\nYolcu sayısı: " + r.yolcuSayisi
                + "\nToplam: " + r.toplamFiyat + " TL"
                + "\nDurum: " + (r.iptal ? "İPTAL EDİLDİ" : "Onaylı"));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlUst = new javax.swing.JPanel();
        lblBaslik = new javax.swing.JLabel();
        lblPnr = new javax.swing.JLabel();
        txtPnr = new javax.swing.JTextField();
        lblAd = new javax.swing.JLabel();
        txtAd = new javax.swing.JTextField();
        lblSoyad = new javax.swing.JLabel();
        txtSoyad = new javax.swing.JTextField();
        btnSorgula = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaDetay = new javax.swing.JTextArea();
        btnIptal = new javax.swing.JButton();
        btnGeri = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlUst.setBackground(new java.awt.Color(200, 16, 46));

        lblBaslik.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblBaslik.setForeground(new java.awt.Color(255, 255, 255));
        lblBaslik.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBaslik.setText("Rezervasyon Sorgula");

        javax.swing.GroupLayout pnlUstLayout = new javax.swing.GroupLayout(pnlUst);
        pnlUst.setLayout(pnlUstLayout);
        pnlUstLayout.setHorizontalGroup(
            pnlUstLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUstLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblBaslik, javax.swing.GroupLayout.DEFAULT_SIZE, 337, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlUstLayout.setVerticalGroup(
            pnlUstLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblBaslik, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 93, Short.MAX_VALUE)
        );

        lblPnr.setText("PNR Kodu:");

        lblAd.setText("Ad:");

        lblSoyad.setText("Soyad:");

        btnSorgula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSorgula.setText("Sorgula");
        btnSorgula.addActionListener(this::btnSorgulaActionPerformed);

        txaDetay.setColumns(20);
        txaDetay.setRows(5);
        jScrollPane1.setViewportView(txaDetay);

        btnIptal.setText("Rezervasyonu İptal Et");
        btnIptal.addActionListener(this::btnIptalActionPerformed);

        btnGeri.setText("Ana Menü");
        btnGeri.addActionListener(this::btnGeriActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnlUst, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSorgula)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblAd, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(txtAd))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblPnr, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(txtPnr))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(txtSoyad))))
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnIptal, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGeri, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(pnlUst, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPnr)
                    .addComponent(txtPnr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAd))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoyad))
                .addGap(18, 18, 18)
                .addComponent(btnSorgula)
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIptal)
                    .addComponent(btnGeri))
                .addGap(75, 75, 75))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGeriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGeriActionPerformed
          
        new AnaMenu().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnGeriActionPerformed

    private void btnSorgulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSorgulaActionPerformed
                      String pnr = txtPnr.getText().trim();
        String ad = txtAd.getText().trim();
        String soyad = txtSoyad.getText().trim();

        if (pnr.isEmpty() || ad.isEmpty() || soyad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "PNR kodu, ad ve soyadı girin.",
                    "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Rezervasyon r = Rezervasyon.bul(pnr, ad, soyad);
        if (r == null) {
            secili = null;
            txaDetay.setText("");
            JOptionPane.showMessageDialog(this, "Rezervasyon bulunamadı.",
                    "Sonuç", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        secili = r;
        goster(r);
        goster(r);
    }//GEN-LAST:event_btnSorgulaActionPerformed

    private void btnIptalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIptalActionPerformed
            // btnIptal içine:
        if (secili == null) {
            JOptionPane.showMessageDialog(this, "Önce bir rezervasyon sorgulayın.",
                    "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (secili.iptal) {
            JOptionPane.showMessageDialog(this, "Bu rezervasyon zaten iptal edilmiş.");
            return;
        }

        int c = JOptionPane.showConfirmDialog(this,
                secili.pnr + " numaralı rezervasyon iptal edilsin mi?",
                "İptal", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            secili.iptal = true;
            goster(secili);
        }
    }//GEN-LAST:event_btnIptalActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new RezervasyonSorgula().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGeri;
    private javax.swing.JButton btnIptal;
    private javax.swing.JButton btnSorgula;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAd;
    private javax.swing.JLabel lblBaslik;
    private javax.swing.JLabel lblPnr;
    private javax.swing.JLabel lblSoyad;
    private javax.swing.JPanel pnlUst;
    private javax.swing.JTextArea txaDetay;
    private javax.swing.JTextField txtAd;
    private javax.swing.JTextField txtPnr;
    private javax.swing.JTextField txtSoyad;
    // End of variables declaration//GEN-END:variables
}
