/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package butcetakip;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Süha
 */
public class IslemKontrolPaneli extends JPanel {

    private ButceLinkedList butcem;
    private JTable islemTablosu;
    private DefaultTableModel tabloModeli;
    private Runnable ekranGuncelle;
    private JComboBox<String> cmbFiltre;

    public IslemKontrolPaneli(ButceLinkedList butcem, JTable islemTablosu,
            DefaultTableModel tabloModeli, Runnable ekranGuncelle) {
        this.butcem = butcem;
        this.islemTablosu = islemTablosu;
        this.tabloModeli = tabloModeli;
        this.ekranGuncelle = ekranGuncelle;
        //Sağa yaslamak için(yan yana)
        setLayout(new FlowLayout(FlowLayout.RIGHT, 8, 0));

        cmbFiltre = new JComboBox<>(new String[]{"Tümü", "Market", "Yemek", "Ulaşım",
            "Fatura", "Eğlence", "Maaş", "Diğer"
        });
        JButton btnSirala = new JButton("Tutara Göre Sırala");
        JButton btnGuncelle = new JButton("Seçili İşlemi Güncelle");
        JButton btnSil = new JButton("Seçili işlemi sil");

        setOpaque(false);
        TemaStili.comboSusle(cmbFiltre);
        TemaStili.butonSusle(btnSirala, TemaStili.MOR_ANA, TemaStili.MOR_HOVER);
        TemaStili.butonSusle(btnGuncelle, TemaStili.LACIVERT_KOYU, TemaStili.LACIVERT_ORTA);
        TemaStili.butonSusle(btnSil, TemaStili.SIL_KIRMIZI, TemaStili.SIL_HOVER);

        JLabel lblFiltre = new JLabel("Kategori Filtresi:");
        lblFiltre.setFont(TemaStili.FONT_KALIN);
        lblFiltre.setForeground(TemaStili.LACIVERT_ORTA);

        add(lblFiltre);
        add(cmbFiltre);
        add(btnSirala);
        add(btnGuncelle);
        add(btnSil);
        //buton ve liste tıklama olayı
        cmbFiltre.addActionListener(e -> kategoriyeGoreFiltrele());
        btnSirala.addActionListener(e -> tutaraGoreSirala());
        btnGuncelle.addActionListener(e -> seciliIslemiGuncelle());
        btnSil.addActionListener(e -> seciliIslemiSil());
    }
    // Tablodan seçilen satırı backend'deki islemSil() metoduyla siler

    private void seciliIslemiSil() {
        int seciliSatir = islemTablosu.getSelectedRow();
        if (seciliSatir == -1) {
            JOptionPane.showMessageDialog(this, "Lütfen tablodan silmek istediğiniz satırı seçin");
            return;
        }
        int silinecekId = Integer.parseInt(tabloModeli.getValueAt(seciliSatir, 0).toString());
        butcem.islemSil(silinecekId);
        cmbFiltre.setSelectedIndex(0);
        ekranGuncelle.run();
    }

    //back enddeki siralayla sıralar büyükten kücüğe
    private void tutaraGoreSirala() {
        butcem.sirala();
        cmbFiltre.setSelectedIndex(0);
        ekranGuncelle.run();
    }
    //kategoriye gore bağlı listeyi gezip tablo süzme

    private void kategoriyeGoreFiltrele() {
        String secilenKategori = cmbFiltre.getSelectedItem().toString();
        if (secilenKategori.equals("Tümü")) {
            ekranGuncelle.run();
            return;
        }
        tabloModeli.setRowCount(0);
        IslemNode temp = butcem.head;
        while (temp != null) {
            if (temp.kategori.equalsIgnoreCase(secilenKategori)) {
                Object[] satir = {
                    temp.id,
                    temp.islemTuru,
                    temp.kategori,
                    temp.tutar,
                    temp.tarih,
                    temp.aciklama
                };
                tabloModeli.addRow(satir);
            }
            temp = temp.next;
        }
    }

    private void seciliIslemiGuncelle() {
        int seciliSatir = islemTablosu.getSelectedRow();
        if (seciliSatir == -1) {
            JOptionPane.showMessageDialog(this, "Lütfen tablodan güncellemek istediğiniz satırı seçin!");
            return;
        }

        int guncellenecekId = Integer.parseInt(tabloModeli.getValueAt(seciliSatir, 0).toString());
        String islemTuru = tabloModeli.getValueAt(seciliSatir, 1).toString();
        String kategori = tabloModeli.getValueAt(seciliSatir, 2).toString();
        String mevcutTutar = tabloModeli.getValueAt(seciliSatir, 3).toString();
        String mevcutAciklama = tabloModeli.getValueAt(seciliSatir, 5).toString();

        JTextField txtYeniTutar = new JTextField(mevcutTutar);
        JTextField txtYeniAciklama = new JTextField(mevcutAciklama);

        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.add(new JLabel("Yeni Tutar (TL):"));
        panel.add(txtYeniTutar);
        panel.add(new JLabel("Yeni Açıklama:"));
        panel.add(txtYeniAciklama);

        int sonuc = JOptionPane.showConfirmDialog(
                this, panel, "İşlemi Güncelle (ID: " + guncellenecekId + ")",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (sonuc == JOptionPane.OK_OPTION) {
            try {
                double yeniTutar = Double.parseDouble(txtYeniTutar.getText().trim().replace(",", "."));
                double eskiTutar = Double.parseDouble(mevcutTutar.replace(",", "."));

                if (yeniTutar <= 0 || yeniTutar > 200000) {
                    JOptionPane.showMessageDialog(this, "Tutar 0'dan büyük ve en fazla 200.000 TL olmalıdır!", "Hatalı Giriş", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double fark = yeniTutar - eskiTutar;
                if (islemTuru.equalsIgnoreCase("Gider") && butcem.limitAsiliyorMu(kategori, fark)) {
                    JOptionPane.showMessageDialog(
                            this,
                            kategori + " kategorisinin aylık bütçe limiti aşıldığı için güncelleme yapılmadı!",
                            "Bütçe Limiti Aşıldı",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                String yeniAciklama = txtYeniAciklama.getText().trim().replace(",", " ");
                if (yeniAciklama.isEmpty()) {
                    yeniAciklama = "-";
                }

                butcem.islemGuncelle(guncellenecekId, yeniTutar, yeniAciklama);
                cmbFiltre.setSelectedIndex(0);
                ekranGuncelle.run();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lütfen geçerli bir sayısal tutar girin!", "Hatalı Giriş", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
