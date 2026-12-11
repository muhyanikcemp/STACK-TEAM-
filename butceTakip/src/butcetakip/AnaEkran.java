package butcetakip;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author İnci Nisa
 */
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
public class AnaEkran  extends JFrame{
    private JLabel lblAktifKullanici;
    
    
    private ButceLinkedList butcem;
    
    private JTextField txtTutar;
    private JTextField txtTarih;
    private JComboBox<String> cmbKategori;
    private JTextField txtAciklama;
    private JComboBox<String> cmbIslemTuru;
    
    private JTable islemTablosu;
    private DefaultTableModel tabloModeli;
    private JLabel lblNetBakiye;
    
    protected JPanel altIslemPaneli;
    private KategoriButcePaneli kategoriPaneli;
    
    public AnaEkran(){
        this("misafir");
        
    }
    public AnaEkran(String aktifKullanici){
        TemaStili.sekmeHazirla();
        butcem= new ButceLinkedList(aktifKullanici);
        arayuzuHazirla();
        tabloyuVeBakiyeyiGuncelle();
        if(lblAktifKullanici != null){
            lblAktifKullanici.setText("Hoş Geldin, " + aktifKullanici);
            
        }
        setTitle("Kişisel Bütçe ve Harcama Takibi - " + aktifKullanici);
    }
    private void arayuzuHazirla(){
        setTitle("Kişisel Bütçe ve Harcama Takibi");
        setSize(980,560);   
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        getContentPane().setBackground(TemaStili.LAVANTA_ZEMIN);
        
        JPanel ustBanner = new JPanel(new BorderLayout());
        ustBanner.setBackground(TemaStili.LACIVERT_KOYU);
        ustBanner.setBorder(new EmptyBorder(14,22,14,22));
        
        JLabel lblUygulamaBaslik = new JLabel("Kişisel Bütçe ve Harcama Takibi");
        lblUygulamaBaslik.setFont(new Font("Segoe UI", Font.BOLD,20));
        lblUygulamaBaslik.setForeground(Color.WHITE);
        ustBanner.add(lblUygulamaBaslik, BorderLayout.WEST);
        
        JPanel sagKullaniciPaneli= new JPanel(new FlowLayout(FlowLayout.RIGHT,12,0));
        sagKullaniciPaneli.setOpaque(false);
        
        lblAktifKullanici= new JLabel("Hoş geldin, Misafir");
        lblAktifKullanici.setFont(TemaStili.FONT_KALIN);
        lblAktifKullanici.setForeground(new Color(220,215,250));
        
        JButton btnCikisYap= new JButton("Çıkış Yap");
        btnCikisYap.setBackground(TemaStili.MOR_ANA);
        btnCikisYap.setForeground(Color.WHITE);
        btnCikisYap.setFont(TemaStili.FONT_KALIN);
        btnCikisYap.setFocusPainted(false);    
        btnCikisYap.setBorder(new EmptyBorder(6,14,6,14));
        btnCikisYap.addActionListener(e->{
            int onay= JOptionPane.showConfirmDialog(
                   this,
                    "Hesaptan çıkış yapmak istiyor musunuz?",
                    "Çıkış Yap",
                    JOptionPane.YES_NO_OPTION
            );
            if(onay== JOptionPane.YES_OPTION){
                dispose();
                new GirisEkrani().setVisible(true);
            }
        });

        sagKullaniciPaneli.add(lblAktifKullanici);
        sagKullaniciPaneli.add(btnCikisYap);
        ustBanner.add(sagKullaniciPaneli, BorderLayout.EAST);
        
        add(ustBanner, BorderLayout.NORTH);
                
        JPanel formPaneli= new JPanel(new GridLayout(2,6,8,8));
        formPaneli.setBorder(BorderFactory.createTitledBorder("Yeni İşlem Ekle"));
        
        cmbIslemTuru = new JComboBox<>(new String []{"Gider", "Gelir"});
        cmbKategori = new JComboBox<>(new String[]{"Market", "Yemek", "Ulaşım", "Fatura", "Eğlence", "Maaş", "Diğer"});
        txtTutar= new JTextField();
        txtTarih = new JTextField("21.11.2026");
        txtAciklama= new JTextField();
        JButton btnEkle= new JButton("İşlemi Ekle");
        
        formPaneli.setBackground(Color.WHITE);
        TemaStili.comboSusle(cmbIslemTuru);
        TemaStili.comboSusle(cmbKategori);
        TemaStili.kutuSusle(txtTutar);
        TemaStili.kutuSusle(txtTarih);
        TemaStili.kutuSusle(txtAciklama);
        TemaStili.butonSusle(btnEkle, TemaStili.LACIVERT_KOYU, TemaStili.LACIVERT_ORTA);
        
        formPaneli.add(new JLabel("İşlem Türü:"));
        formPaneli.add(new JLabel("Kategori"));
        formPaneli.add(new JLabel("Tutar(TL):"));
        formPaneli.add(new JLabel("Tarih:"));
        formPaneli.add(new JLabel ("Açıklama:"));
        formPaneli.add(new JLabel("")); 
        
        formPaneli.add(cmbIslemTuru);
        formPaneli.add(cmbKategori);
        formPaneli.add(txtTutar);
        formPaneli.add(txtTarih);
        formPaneli.add(txtAciklama);
        formPaneli.add(btnEkle);
        
        
        
        
        String[] kolonlar = {"ID", "Tür", "Kategori", "Tutar(TL)", "Tarih", "Açıklama"};
        tabloModeli = new DefaultTableModel(kolonlar,0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        islemTablosu = new JTable(tabloModeli);
        JScrollPane scrollPane= new JScrollPane(islemTablosu);
        TemaStili.tabloSusle(islemTablosu, scrollPane);
        
        
        
        altIslemPaneli = new JPanel(new BorderLayout());
        altIslemPaneli.setBackground(Color.WHITE);
        altIslemPaneli.setBorder(BorderFactory.createEmptyBorder(5,10,10,10));
        
        lblNetBakiye = new JLabel("Net Bakiye: 0.0 TL");
        lblNetBakiye.setFont(new Font("SansSerif", Font.BOLD,16));
        altIslemPaneli.add(lblNetBakiye, BorderLayout.WEST);
        altIslemPaneli.add(new IslemKontrolPaneli(butcem, islemTablosu, tabloModeli, this::tabloyuVeBakiyeyiGuncelle), BorderLayout.EAST);
        
        JPanel islemlerSekmesi = new JPanel(new BorderLayout(10,10));
        islemlerSekmesi.setBackground(TemaStili.LAVANTA_ZEMIN);
        islemlerSekmesi.add(formPaneli, BorderLayout.NORTH);
        islemlerSekmesi.add(scrollPane, BorderLayout.CENTER);
        islemlerSekmesi.add(altIslemPaneli,BorderLayout.SOUTH);
        
        kategoriPaneli=new KategoriButcePaneli(butcem);
        
        JTabbedPane sekmeler= new JTabbedPane();
        TemaStili.sekmeSusle(sekmeler);
        sekmeler.addTab("İşlemler ve Bakiye", islemlerSekmesi);
        sekmeler.addTab("Kategori Bütçe Limitleri", kategoriPaneli);
        
        add(sekmeler,BorderLayout.CENTER);
        
        btnEkle.addActionListener(e-> yeniIslemKaydet());
    }
    private void yeniIslemKaydet(){
        try{
            double tutar = Double.parseDouble(txtTutar.getText().trim().replace(",", "."));
            String tarih = txtTarih.getText().trim().replace(",", " ");
            String kategori = cmbKategori.getSelectedItem().toString();
            String aciklama= txtAciklama.getText().trim().replace(",", " ");
            String islemTuru= cmbIslemTuru.getSelectedItem().toString();
            
            if (aciklama.isEmpty()){
                aciklama="-";
        }
            if (tutar<=0){
                JOptionPane.showMessageDialog(this, "Tutar 0 veya negatif olamaz!","Hatalı Giriş", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            //eklenen metodu kullanalım
            if(islemTuru.equalsIgnoreCase("Gider") && butcem.limitAsiliyorMu(kategori, tutar)){
                int onay= JOptionPane.showConfirmDialog(
                        this,
                        kategori+"kategorisi için belirlediğiniz aylık bütçe limiti aşılıyor!\nYine de işlemi eklemek istiyor musunuz?",
                        "Bütçe Limit Uyarısı",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                        );
                if (onay!= JOptionPane.YES_NO_OPTION){
                    return;
                }
            }
        int yeniId= siradakiIdyiBul();
        butcem.islemEkle(yeniId, tutar, tarih, kategori, aciklama, islemTuru);
        
        tabloyuVeBakiyeyiGuncelle();
        txtTutar.setText("");
        txtAciklama.setText("");
    } catch (NumberFormatException ex){
        JOptionPane.showMessageDialog(this," Lütfen geçerli bir sayısal tutar girin!", "Hatalı Giriş", JOptionPane.WARNING_MESSAGE);

}
} 
 private int siradakiIdyiBul(){
     int maxId =0;
     IslemNode temp = butcem.head;
     while(temp!= null){
         if(temp.id > maxId){
             maxId= temp.id;
         }
         temp= temp.next;
     }
     return maxId + 1;
 }
  protected void tabloyuVeBakiyeyiGuncelle(){
      tabloModeli.setRowCount(0);
      
      double toplamGelir = 0;
      double toplamGider = 0;
      
      IslemNode temp = butcem.head;
      while(temp !=null){
          Object[] satir = {
              temp.id,
              temp.islemTuru,
              temp.kategori,
              temp.tutar,
              temp.tarih,
              temp.aciklama
          };
          tabloModeli.addRow(satir);
          
          if (temp.islemTuru.equalsIgnoreCase("Gelir")){
              toplamGelir += temp.tutar;
          } else if (temp.islemTuru.equalsIgnoreCase("Gider")){
              toplamGider += temp.tutar;
          }
          temp = temp.next;
      }
      double netBakiye= toplamGelir - toplamGider;
      lblNetBakiye.setText(String.format("Net Bakiye: %.2f TL", netBakiye));
      lblNetBakiye.setForeground(netBakiye>= 0 ? new Color(20,148,75) : new Color(205,50,80));
      if (kategoriPaneli != null){
          kategoriPaneli.limitleriGuncelle();
      }
      
  }
public static void main(String[]args){
    SwingUtilities.invokeLater(()-> {
        new AnaEkran().setVisible(true);
    });
}
}