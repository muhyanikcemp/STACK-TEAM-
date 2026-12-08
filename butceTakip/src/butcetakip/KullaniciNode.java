

package butcetakip;

/**
 *
 * @author gmzes
 */
//bir kullanıcıyı tutan düğüm;kullanıcı adı ,şifre,listedeki bir sonraki kullanıcı
public class KullaniciNode {
    String kullaniciAdi;
    String sifre;
    KullaniciNode next;//sonraki kullanıcı(baglı liste bagıntısı)
    
    public KullaniciNode(String kullaniciAdi,String sifre){
        this.kullaniciAdi=kullaniciAdi;
        this.sifre=sifre;
        this.next=null;//yeni vagon hiç bir yere bağlı değil
    }
    
}
