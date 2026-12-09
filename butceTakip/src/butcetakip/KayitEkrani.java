/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package butcetakip;

/**
 *
 * @author İnci Nisa
 */

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
public class KayitEkrani extends JDialog {
    private KullaniciLinkedList kullaniciListesi;
    private JTextField txtKullaniciAdi;
    private JPasswordField txtSifre;
    private JPasswordField txtSifreTekrar;
    
    public KayitEkrani(JFrame parent, KullaniciLinkedList kullaniciListesi){
        super(parent, "Yeni Hesap Oluştur", true);
        this.kullaniciListesi= kullaniciListesi;
        arayuzuHazirla();
    }
    
    //yedek kurucu test için
    public KayitEkrani(){
        this(null, new KullaniciLinkedList());
        
    }
    
    private void arayuzuHazirla(){
        TemaStili.sekmeHazirla();
        setSize(420,390);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(TemaStili.LAVANTA_ZEMIN);
        
        JPanel ustBanner= new JPanel(new BorderLayout());
        ustBanner.setBackground(TemaStili.LACIVERT_KOYU);
        ustBanner.setBorder(new EmptyBorder(14,20,14,20));
        
        JLabel lblBaslik = new JLabel("Yeni Hesap  Oluştur");
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD,18));
        lblBaslik.setForeground(Color.WHITE);
        ustBanner.add(lblBaslik, BorderLayout.CENTER);
        add(ustBanner,BorderLayout.NORTH);
        
        //form alanı
        JPanel formPaneli = new JPanel(new GridBagLayout());
        formPaneli.setBackground(TemaStili.LAVANTA_ZEMIN);
        formPaneli.setBorder(new EmptyBorder(18,28,10,28));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6,4,6,4);
        gbc.weightx=1.0;
        
        JLabel lblAd = new JLabel("Kullanıcı Adı:");
        lblAd.setFont(TemaStili.FONT_KALIN);
        lblAd.setForeground(TemaStili.LACIVERT_KOYU);
        
        txtKullaniciAdi= new JTextField();
        kutuSusle(txtKullaniciAdi);
        
        JLabel lblSifre= new JLabel("Şifre:");
        lblSifre.setFont(TemaStili.FONT_KALIN);
        lblSifre.setForeground(TemaStili.LACIVERT_KOYU);
        
        txtSifre=new JPasswordField();
        kutuSusle(txtSifre);
        
        JLabel lblSifreTekrar = new JLabel("Şifre Tekrar:");
        lblSifreTekrar.setFont(TemaStili.FONT_KALIN);
        lblSifreTekrar.setForeground(TemaStili.LACIVERT_KOYU);
        
        txtSifreTekrar= new JPasswordField();
        kutuSusle(txtSifreTekrar);
        
        JCheckBox chkSifreGoster = new JCheckBox("Şifreleri Göster");
        chkSifreGoster.setBackground(TemaStili.LAVANTA_ZEMIN);
        chkSifreGoster.setForeground(TemaStili.LACIVERT_KOYU);
        chkSifreGoster.setFont(TemaStili.FONT_NORMAL);
        chkSifreGoster.setFocusPainted(false);
        chkSifreGoster.addActionListener(e-> {
            char karakter= chkSifreGoster.isSelected() ? (char) 0 : '•';
            txtSifre.setEchoChar(karakter);
            txtSifreTekrar.setEchoChar(karakter);
                    
        });
        
        gbc.gridy = 0; formPaneli.add (lblAd, gbc);
        gbc.gridy = 1; formPaneli.add (txtKullaniciAdi, gbc);
        gbc.gridy = 2; formPaneli.add (lblSifre, gbc);
        gbc.gridy = 3; formPaneli.add  (txtSifre, gbc);
        gbc.gridy = 4; formPaneli.add  (lblSifreTekrar, gbc);
        gbc.gridy = 5; formPaneli.add  (txtSifreTekrar, gbc);
        gbc.gridy = 6; formPaneli.add   (chkSifreGoster, gbc);
        
        add(formPaneli, BorderLayout.CENTER);
        
        JPanel altPanel= new JPanel(new FlowLayout(FlowLayout.RIGHT,10,14));
        altPanel.setBackground(TemaStili.LAVANTA_ZEMIN);
        altPanel.setBorder(new EmptyBorder(0,20,8,24));
        
        JButton btnIptal= new JButton("Vazgeç");
        btnIptal.setBackground(TemaStili.MOR_ANA);
        btnIptal.setForeground(Color.WHITE);
        btnIptal.setFont(TemaStili.FONT_KALIN);
        btnIptal.setFocusPainted(false);
        btnIptal.setBorder(new EmptyBorder(8,18,8,18));
        btnIptal.addActionListener(e-> dispose());
        
        JButton btnKayit = new JButton("Kaydı Tamamla");
        btnKayit.setBackground(TemaStili.LACIVERT_KOYU);
        btnKayit.setForeground(Color.WHITE);
        btnKayit.setFont(TemaStili.FONT_KALIN);
        btnKayit.setFocusPainted(false);
        btnKayit.setBorder(new EmptyBorder(8,20,8,20));
        btnKayit.addActionListener(e-> kayitIsleminiYap());
        
        altPanel.add(btnIptal);
        altPanel.add(btnKayit);
        add(altPanel,BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnKayit);
    }
    
    private void kutuSusle(JTextField alan){
        alan.setFont(TemaStili.FONT_NORMAL);
        alan.setForeground(TemaStili.LACIVERT_KOYU);
        alan.setBackground(Color.WHITE);
        alan.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(TemaStili.KENARLIK_MOR,1,true),
                new EmptyBorder(6,10,6,10)
        ));
    }
    
    
    private void kayitIsleminiYap(){
        String kullaniciAdi= txtKullaniciAdi.getText().trim();
        String sifre = new String(txtSifre.getPassword());
        String sifreTekrar = new String(txtSifreTekrar.getPassword());
        
        if(kullaniciAdi.isEmpty() || sifre.isEmpty() || sifreTekrar.isEmpty()){
            JOptionPane.showMessageDialog(this,"Lütfen tüm alanları doldurun! ", "Eksik Bilgi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if(kullaniciAdi.contains(",")|| sifre.contains(",")){
            JOptionPane.showMessageDialog(this,"Kullanıcı adı ve şifrede virgül(,) kullanılamaz!", "Geçersiz Karakter", JOptionPane.WARNING_MESSAGE);
            return;
            
            
        }
        
        if(!sifre.equals(sifreTekrar)){
            JOptionPane.showMessageDialog(this,"Girdiğiniz şifreler birbiriyle uyuşmuyor!", "Şifre Hatası", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        boolean basarili= kullaniciListesi.kayitOl(kullaniciAdi, sifre);
        if(basarili){
            JOptionPane.showMessageDialog(this,"Kayıt tamamlandı! Şimdi giriş yapabilirsiniz.", "Kayıt Başarılı", JOptionPane.INFORMATION_MESSAGE);
            dispose();
                    
        } else {
            JOptionPane.showMessageDialog(this,"Bu kullanıcı adı zaten alınmış, lütfen başka bir ad seçin. ", "Kayıt Başarısız", JOptionPane.ERROR_MESSAGE);
            
        }
    }
}
