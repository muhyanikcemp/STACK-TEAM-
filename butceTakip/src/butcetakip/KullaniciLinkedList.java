
package butcetakip;
import java.io.*;

/**
 *
 * @author gmzes
 */
public class KullaniciLinkedList {
    KullaniciNode head; //listenin ilk kullanıcısı
    String dosyaAdi="kullanicilar.txt";//kullanıcıların kaydedileceği dosya
    
    public KullaniciLinkedList(){
        this.head=null; // başta hiç kullanıcımız yok
        this.dosyadanYukle();  //daha önce kayıtlı kullanıcıları dosyadan oku
    
    }
    public boolean kayitOl(String kullaniciAdi,String sifre){
        //boş kullanıcı adı ve şifreyi kabul etmesin 
        if(kullaniciAdi==null || kullaniciAdi.trim().isEmpty() || sifre == null || sifre.isEmpty()){
            System.out.println("Kullanıcı adı ve şifre boş olamaz");
            return false;   //kullanıcı adı veya şifresi yoksa false donder kaydetme
        }
        //aynı kullanıcı adıyla kayıtlı biri var mı listeyi baştan sona gez
        KullaniciNode suanki=head;
        while(suanki != null){
            if(suanki.kullaniciAdi.equalsIgnoreCase(kullaniciAdi)){
                System.out.println("Bu kullanıcı adı zaten alınmış");
                return false;
            }
            suanki=suanki.next;
        }
        //kimse yoksa yeni kullanıcıyı listenin başına ekle
        KullaniciNode yeni = new KullaniciNode(kullaniciAdi,sifre);
        yeni.next=head;
        head = yeni;
        this.dosyayaKaydet();//yeni kullanıcı program kapanınca kaybolmasın diye dosyaya yazalım
        System.out.println(kullaniciAdi + " kaydedildi");
        return true;
    }
    //kullanıcı adı ve şifre dogruysa true,değilse false dönder
    public boolean girisYap(String kullaniciAdi,String sifre){
        KullaniciNode suanki=head;
        while(suanki != null){
            if(suanki.kullaniciAdi.equalsIgnoreCase(kullaniciAdi)){
                // kullanıcı adı bulundu şifrede tutuyor mu -şifrede buyuk kucuk harf önemli
                return suanki.sifre.equals(sifre);
            }
            suanki=suanki.next;
        }
        return false;// böyle bir kullanıcı yok
    }
    private void dosyayaKaydet(){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(dosyaAdi))){
            KullaniciNode suanki=head;
            while(suanki != null){
                writer.write(suanki.kullaniciAdi + "," + suanki.sifre);
                writer.newLine();//newline bir alt satıra gec yaz her kullanıcı ayrı satırda dursun 
                suanki=suanki.next; //dugumu bir sonrakine kaydır
            }
        }catch(IOException e){// yazarken bir sorun çıkarsa hatagı ekrana getirsin 
            System.out.println("Kullanıcı dosyası kaydedilemedi: " + e.getMessage());
        }
    }
    private void dosyadanYukle(){
        File dosya = new File (dosyaAdi);
        if(!dosya.exists()) return ; //ilk çalıştırmada dosya henüz yok 
        try(BufferedReader reader =new BufferedReader(new FileReader(dosya))){
            String satir;
            while((satir=reader.readLine()) != null){ // bir satır oku satir değşkenine koy sonra satir bitti mi diye bak null
                String[]parcalar=satir.split(",");
                if(parcalar.length==2){//iki parcamız olacak
                    KullaniciNode yeni =new KullaniciNode(parcalar[0],parcalar[1]);
                    yeni.next=head;
                    head=yeni;
                }
            }
        }catch(IOException e){ //okurken sorun çıkarsa ekrana yazsın 
            System.out.println("Kullanıcı dosyası okunamadı: " + e.getMessage());
        }
    }
}
