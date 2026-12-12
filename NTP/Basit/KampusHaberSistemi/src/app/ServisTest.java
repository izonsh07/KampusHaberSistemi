package app;

import exception.KampusException;
import model.content.Fakulte;
import model.content.Icerik;
import model.content.Kategori;
import model.user.Akademisyen;
import model.user.Editor;
import model.user.Ogrenci;
import repository.IcerikRepository;
import repository.KullaniciRepository;
import service.GirisServisi;
import service.IcerikServisi;
import service.OnayServisi;
import service.RaporServisi;

// 4 servisi denemek için basit test. KampusHaberApp yazılınca silinebilir.
public class ServisTest {

    public static void main(String[] args) {
        KullaniciRepository kRepo = new KullaniciRepository();
        IcerikRepository iRepo = new IcerikRepository();

        GirisServisi giris = new GirisServisi(kRepo);
        IcerikServisi icerik = new IcerikServisi(iRepo, giris);
        OnayServisi onay = new OnayServisi(iRepo, giris);
        RaporServisi rapor = new RaporServisi(iRepo, kRepo);

        Fakulte muhendislik = new Fakulte("Mühendislik");
        Kategori akademik = new Kategori("Akademik");

        try {
            giris.kayitOl(new Ogrenci("Ali Yılmaz", "ali", "1234"));
            giris.kayitOl(new Akademisyen("Ayşe Kaya", "ayse", "1234"));
            giris.kayitOl(new Editor("Zeynep Ak", "zeynep", "1234"));

            // Akademisyen içerik oluşturur
            giris.girisYap("ayse", "1234");
            icerik.haberOlustur("Yapay Zeka Semineri", "Cuma günü seminer var.", muhendislik, akademik);
            icerik.acilDuyuruOlustur("Sınav Ertelendi", "Final sınavı ertelendi.", muhendislik, akademik, 3);
            giris.cikisYap();

            // Editör onaylar / reddeder
            giris.girisYap("zeynep", "1234");
            System.out.println("Onay bekleyen: " + onay.onayBekleyenler().size());
            onay.onayla(1);
            onay.reddet(2);
            giris.cikisYap();

            // Öğrenci arar ve beğenir
            giris.girisYap("ali", "1234");
            for (Icerik i : icerik.ara("seminer")) {
                System.out.println("Bulundu: " + i);
            }
            icerik.begen(1);

            // Öğrenci haber yazmaya çalışır -> hata
            icerik.haberOlustur("Deneme", "Deneme", muhendislik, akademik);
        } catch (KampusException e) {
            System.out.println("HATA: " + e.getMessage());
        }

        System.out.println();
        System.out.println(rapor.raporOlustur());
        try {
            rapor.dosyayaYaz();
            System.out.println("rapor.txt oluşturuldu.");
        } catch (KampusException e) {
            System.out.println("HATA: " + e.getMessage());
        }
    }
}
