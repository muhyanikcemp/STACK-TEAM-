/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package butcetakip;
import javax.swing.*; // JFrame, JPanel, JButton, JLabel gibi temel Swing bileşenlerini içe aktarır
import javax.swing.border.*; // EmptyBorder ve LineBorder gibi kenarlık sınıflarını içe aktarır
import java.awt.*; // Color, Font ve yerleşim düzeni sınıflarını içe aktarır

/**
 *
 * @author Süha
 */
public class GirisEkrani extends JFrame { // giris ekrani için JFrame sınıfından kalıtım alır
    private KullaniciLinkedList kullaniciListesi; // Kayıtlı kullanıcıları tutan bağlı liste nesnesi
    private JTextField txtKullaniciAdi; // Kullanıcı adı giriş kutusu
    private JPasswordField txtSifre; // Şifre karakterlerini gizleyerek alan giriş kutusu

    public GirisEkrani() { // Sınıf oluşturulduğunda çalışan yapıcı  metot
        TemaStili.sekmeHazirla(); // Uygulamanın genel tema ve sekme görünüm ayarlarını uygular
        this.kullaniciListesi = new KullaniciLinkedList(); // Kullanıcı listesini başlatır 
        arayuzuHazirla(); // Pencere ve form bileşenlerini ekrana yerleştirir
    }

    private void arayuzuHazirla() { // Görsel arayüz bileşenlerini oluşturan ve düzenleyen metot
        setTitle("Kişisel Bütçe ve Harcama Takibi - Giriş"); // Pencere başlığını ayarlar
        setSize(440, 380); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Pencere kapatıldığında uygulamayı tamamen sonlandırır
        setLocationRelativeTo(null); // Pencerenin ekranın tam ortasında açılmasını sağlar
        setResizable(false); // Kullanıcının pencere boyutunu değiştirmesini engeller
        setLayout(new BorderLayout()); // Pencere yerleşimini Kuzey, Güney, Merkez bölgelerine ayırır
        getContentPane().setBackground(TemaStili.LAVANTA_ZEMIN); // Pencerenin arka plan rengini ayarlar

        // Üst Koyu Lacivert Başlık Şeridi
        JPanel ustBanner = new JPanel(new GridLayout(2, 1, 0, 2)); // 2 satır 1 sütunluk üst başlık paneli oluşturur
        ustBanner.setBackground(TemaStili.LACIVERT_KOYU); // Başlık panelinin arka planını koyu lacivert yapar
        ustBanner.setBorder(new EmptyBorder(14, 22, 14, 22)); // Başlık panelinin iç kenar boşluklarını ayarlar

        JLabel lblUygulama = new JLabel("Kişisel Bütçe ve Harcama Takibi"); // Ana başlık etiketini oluşturur
        lblUygulama.setFont(new Font("Segoe UI", Font.BOLD, 18)); // Ana başlık yazı tipini ve boyutunu ayarlar
        lblUygulama.setForeground(Color.WHITE); // Ana başlık yazı rengini beyaz yapar

        JLabel lblAlt = new JLabel("Devam etmek için hesabınıza giriş yapın"); // Alt açıklama etiketini oluşturur
        lblAlt.setFont(TemaStili.FONT_NORMAL); // Alt açıklama yazı tipini tema fontuna eşitler
        lblAlt.setForeground(new Color(210, 205, 245)); // Alt açıklama yazı rengini açık lila tonu yapar

        ustBanner.add(lblUygulama); // Ana başlık etiketini üst panele ekler
        ustBanner.add(lblAlt); // Alt açıklama etiketini üst panele ekler
        add(ustBanner, BorderLayout.NORTH); // Üst başlık panelini pencerenin en üstüne (NORTH) yerleştirir

        // Orta Giriş Formu
        JPanel formPaneli = new JPanel(new GridBagLayout()); // Esnek hizalama sağlayan orta form panelini oluşturur
        formPaneli.setBackground(TemaStili.LAVANTA_ZEMIN); // Form panelinin arka plan rengini ayarlar
        formPaneli.setBorder(new EmptyBorder(18, 32, 8, 32)); // Form panelinin dış kenarlardan iç boşluğunu ayarlar
        GridBagConstraints gbc = new GridBagConstraints(); // Bileşenlerin  kurallarını tutar
        gbc.fill = GridBagConstraints.HORIZONTAL; // Bileşenlerin yatayda hücre genişliğini doldurmasını sağlar
        gbc.insets = new Insets(6, 4, 6, 4); // Bileşenler arasına dış boşluk  ekler
        gbc.weightx = 1.0; // Bileşenlerin yatay eksende genişleyebilmesini sağlar

        JLabel lblAd = new JLabel("Kullanıcı Adı:"); 
        lblAd.setFont(TemaStili.FONT_KALIN); // Etiketin yazı tipini kalın yapar
        lblAd.setForeground(TemaStili.LACIVERT_KOYU); 

        txtKullaniciAdi = new JTextField(); // Kullanıcı adı metin kutusunu oluşturur
        kutuSusle(txtKullaniciAdi); // standart tema stilini uygular

        JLabel lblSifre = new JLabel("Şifre:"); // Şifre başlık etiketini oluşturur
        lblSifre.setFont(TemaStili.FONT_KALIN); 
        lblSifre.setForeground(TemaStili.LACIVERT_KOYU); 

        txtSifre = new JPasswordField(); // Şifre giriş alanını oluşturur
        kutuSusle(txtSifre); 

        JCheckBox chkSifreGoster = new JCheckBox("Şifreyi göster"); // Şifreyi görünür/gizli yapma onay kutusu oluşturur
        chkSifreGoster.setBackground(TemaStili.LAVANTA_ZEMIN); // Onay kutusunun arka planını form rengiyle eşitler
        chkSifreGoster.setForeground(TemaStili.LACIVERT_KOYU); 
        chkSifreGoster.setFont(TemaStili.FONT_NORMAL); 
        chkSifreGoster.setFocusPainted(false); // Tıklandığında etrafında oluşan odak çizgisini gizler
        chkSifreGoster.addActionListener(e -> { // Onay kutusu işaretlendiğinde veya kaldırıldığında çalışır
            txtSifre.setEchoChar(chkSifreGoster.isSelected() ? (char) 0 : '•'); // Seçiliyse şifreyi düz metin gösterir, değilse '•' ile gizler
        });

        gbc.gridy = 0; formPaneli.add(lblAd, gbc); // 0. satıra kullanıcı adı etiketini ekler
        gbc.gridy = 1; formPaneli.add(txtKullaniciAdi, gbc); //  kullanıcı adı kutusunu ekler
        gbc.gridy = 2; formPaneli.add(lblSifre, gbc); 
        gbc.gridy = 3; formPaneli.add(txtSifre, gbc); 
        gbc.gridy = 4; formPaneli.add(chkSifreGoster, gbc); 

        add(formPaneli, BorderLayout.CENTER); // Form panelini pencerenin orta (CENTER) bölgesine yerleştirir

        // Alt Butonlar
        JPanel altPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 16)); // Butonları yan yana ortalayan alt panel oluşturur
        altPanel.setBackground(TemaStili.LAVANTA_ZEMIN); // Alt panelin arka plan rengini ayarlar

        JButton btnKayitOl = new JButton("Kayıt Ol"); 
        btnKayitOl.setBackground(TemaStili.MOR_ANA); // Buton arka planını ana mor renk yapar
        btnKayitOl.setForeground(Color.WHITE); // Buton yazı rengini beyaz yapar
        btnKayitOl.setFont(TemaStili.FONT_KALIN); // Buton yazı tipini kalın yapar
        btnKayitOl.setFocusPainted(false); // Buton odak çerçevesini kapatır
        btnKayitOl.setBorder(new EmptyBorder(9, 24, 9, 24)); // Buton içi dolgu boşluğunu ayarlar
        btnKayitOl.addActionListener(e -> { // Kayıt Ol butonuna tıklandığında çalışır
            new KayitEkrani(this, kullaniciListesi).setVisible(true); // Mevcut pencereyi ve kullanıcı listesini göndererek Kayıt Ekranını açar
        });

        JButton btnGirisYap = new JButton("Giriş Yap"); // Giriş Yap butonunu oluşturur
        btnGirisYap.setBackground(TemaStili.LACIVERT_KOYU); // Buton arka planını koyu lacivert yapar
        btnGirisYap.setForeground(Color.WHITE); // Buton yazı rengini beyaz yapar
        btnGirisYap.setFont(TemaStili.FONT_KALIN); // Buton yazı tipini kalın yapar
        btnGirisYap.setFocusPainted(false); // Buton odak çerçevesini kapatır
        btnGirisYap.setBorder(new EmptyBorder(9, 28, 9, 28)); // Buton içi dolgu boşluğunu ayarlar
        btnGirisYap.addActionListener(e -> girisKontrol()); // Giriş Yap butonuna tıklandığında giriş kontrol metodunu çağırır

        altPanel.add(btnKayitOl); // Kayıt Ol butonunu alt panele ekler
        altPanel.add(btnGirisYap); // Giriş Yap butonunu alt panele ekler
        add(altPanel, BorderLayout.SOUTH); // Alt buton panelini pencerenin en altına (SOUTH) yerleştirir
        getRootPane().setDefaultButton(btnGirisYap); // Klavyeden Enter tuşuna basıldığında Giriş Yap butonunun tetiklenmesini sağlar
    }

    private void kutuSusle(JTextField alan) { // Metin ve şifre kutularına ortak görünüm veren yardımcı metot
        alan.setFont(TemaStili.FONT_NORMAL); // Kutunun yazı tipini ayarlar
        alan.setForeground(TemaStili.LACIVERT_KOYU); // Kutunun yazı rengini koyu lacivert yapar
        alan.setBackground(Color.WHITE); // Kutunun arka planını beyaz yapar
        alan.setBorder(BorderFactory.createCompoundBorder( // Dış çizgi ve iç boşluk kenarlıklarını birleştirir
                new LineBorder(TemaStili.KENARLIK_MOR, 1, true), // 1 piksel kalınlığında mor dış çerçeve çizer
                new EmptyBorder(7, 10, 7, 10) // Yazının kenarlara yapışmaması için iç boşluk verir
        ));
    }

    private void girisKontrol() { // Girilen bilgileri doğrulayan ve ana ekrana geçişi yöneten metot
        String kullaniciAdi = txtKullaniciAdi.getText().trim(); // Kullanıcı adını alır ve başındaki/sonundaki boşlukları temizler
        String sifre = new String(txtSifre.getPassword()); // Şifre alanındaki karakter dizisini String'e dönüştürür

        if (kullaniciAdi.isEmpty() || sifre.isEmpty()) { // Kullanıcı adı veya şifre boş bırakılmışsa kontrol eder
            JOptionPane.showMessageDialog(this, "Lütfen kullanıcı adı ve şifrenizi girin!", "Eksik Bilgi", JOptionPane.WARNING_MESSAGE); // Uyarı penceresi gösterir
            return; // İşlemi sonlandırıp metottan çıkar
        }

        if (kullaniciListesi.girisYap(kullaniciAdi, sifre)) { // Bağlı listede kullanıcı adı ve şifre eşleşiyorsa true döner
            dispose(); // Giriş ekranı penceresini kapatıp bellekten temizler
            new AnaEkran(kullaniciAdi).setVisible(true); // Giriş yapan kullanıcı adıyla Ana Ekranı açar
        } else { // Kullanıcı adı veya şifre yanlışsa çalışır
            JOptionPane.showMessageDialog(this, "Kullanıcı adı veya şifre hatalı!", "Giriş Başarısız", JOptionPane.ERROR_MESSAGE); 
            txtSifre.setText(""); // Tekrar deneme için şifre kutusunu temizler
        }
    }

    public static void main(String[] args) { // Programın başlangıç noktası olan ana metot
        SwingUtilities.invokeLater(() -> new GirisEkrani().setVisible(true)); // Arayüzü Swing olay iş parçacığında  güvenli şekilde başlatır
    }
}