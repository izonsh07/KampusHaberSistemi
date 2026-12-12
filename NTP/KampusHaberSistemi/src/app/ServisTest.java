package app;

import exception.KampusException;
import model.content.Fakulte;
import model.content.Icerik;
import model.content.Kategori;
import model.user.Akademisyen;
import model.user.Editor;
import model.user.KulupBaskani;
import model.user.Ogrenci;
import repository.IcerikRepository;
import repository.KullaniciRepository;
import service.GirisServisi;
import service.IcerikServisi;
import service.OnayServisi;
import service.RaporServisi;

import java.time.LocalDate;

/**
 * 4 servisi uçtan uca deneyen test programı.
 * Asıl uygulama KampusHaberApp / KonsolMenu yazılınca bu dosya silinebilir.
 */
public class ServisTest {

    public static void main(String[] args) {
        KullaniciRepository kRepo = new KullaniciRepository();
        IcerikRepository iRepo = new IcerikRepository();

        GirisServisi giris = new GirisServisi(kRepo);
        IcerikServisi icerik = new IcerikServisi(iRepo, giris);
        OnayServisi onay = new OnayServisi(iRepo, giris);
        RaporServisi rapor = new RaporServisi(iRepo, kRepo);

        Fakulte muhendislik = new Fakulte("Mühendislik Fakültesi");
        Kategori akademik = new Kategori("Akademik");
        Kategori etkinlik = new Kategori("Etkinlik");

        try {
            // 1) Kayıt
            giris.kayitOl(new Ogrenci("Ali Yılmaz", "ali", "1234"));
            giris.kayitOl(new Akademisyen("Dr. Ayşe Kaya", "ayse", "1234"));
            giris.kayitOl(new KulupBaskani("Mehmet Demir", "mehmet", "1234"));
            giris.kayitOl(new Editor("Zeynep Ak", "zeynep", "1234"));
            System.out.println("4 kullanıcı kaydedildi.");

            // 2) Akademisyen haber + acil duyuru oluşturur
            giris.girisYap("ayse", "1234");
            icerik.haberOlustur("Yapay Zeka Semineri", "Mühendislik fakültesinde seminer.", muhendislik, akademik);
            icerik.acilDuyuruOlustur("Final Sınavı Ertelendi", "EFC203 finali ertelendi.", muhendislik, akademik, 3);
            giris.cikisYap();

            // 3) Kulüp başkanı etkinlik oluşturur
            giris.girisYap("mehmet", "1234");
            icerik.etkinlikOlustur("Kodlama Maratonu", "24 saatlik hackathon.", muhendislik, etkinlik,
                    LocalDate.now().plusDays(10), "Konferans Salonu");
            giris.cikisYap();

            // 4) Editör onaylar / reddeder
            giris.girisYap("zeynep", "1234");
            System.out.println("Onay bekleyen: " + onay.bekleyenSayisi());
            onay.onayla(1);
            onay.onayla(2);
            onay.reddet(3, "Etkinlik tarihi kulüp takvimiyle çakışıyor.");
            giris.cikisYap();

            // 5) Öğrenci arar ve beğenir
            giris.girisYap("ali", "1234");
            System.out.println("\n'sınav' araması:");
            for (Icerik i : icerik.ara("sınav")) System.out.println("  " + i);
            System.out.println("Akademik kategori araması: " + icerik.ara(akademik).size() + " sonuç");
            icerik.begen(1);
            icerik.begen(1);
            icerik.begen(2);
        } catch (KampusException e) {
            System.out.println("HATA: " + e.getMessage());
        }

        // 6) Hata senaryoları (program çökmemeli)
        System.out.println("\n--- Hata senaryoları ---");
        try {
            icerik.haberOlustur("Deneme", "Öğrenci haber yazamaz", muhendislik, akademik);
        } catch (KampusException e) {
            System.out.println("Beklenen hata: " + e.getMessage());
        }
        giris.cikisYap();
        try {
            giris.girisYap("ali", "yanlis");
        } catch (KampusException e) {
            System.out.println("Beklenen hata: " + e.getMessage());
        }
        try {
            giris.girisYap("", "1234");
        } catch (KampusException e) {
            System.out.println("Beklenen hata: " + e.getMessage());
        }

        // 7) Rapor
        System.out.println();
        System.out.println(rapor.raporOlustur());
        try {
            System.out.println("Rapor yazıldı: " + rapor.raporuDosyayaYaz());
        } catch (KampusException e) {
            System.out.println("HATA: " + e.getMessage());
        }
    }
}
