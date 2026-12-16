package app;

import java.time.LocalDate;
import java.util.Optional;

import model.user.*;
import model.content.*;
import model.interaction.*;
import repository.*;
import service.*;
import util.*;
import exception.*;

public class KampusHaberApp {
    private final KullaniciRepository kullaniciRepository = new KullaniciRepository();
    private final IcerikRepository icerikRepository = new IcerikRepository();
    private final YorumRepository yorumRepository = new YorumRepository();
    private final KonsolMenu menu = new KonsolMenu();

    public static void main(String[] args) {
        new KampusHaberApp().calistir();
    }

    public void calistir() {
        ornekVeriOlustur();
        GirisServisi girisServisi = new GirisServisi(kullaniciRepository);
        IcerikServisi icerikServisi = new IcerikServisi(icerikRepository);

        menu.baslik("Kampüs Haber ve Duyuru Yönetim Sistemi");
        int kullaniciId = menu.secimOku("Kullanıcı ID (örnek: 1 Öğrenci, 2 Akademisyen, 3 Kulüp Başkanı, 4 Editör, 5 Admin): ");
        Optional<Kullanici> kullanici = girisServisi.girisYap(kullaniciId);
        if (kullanici.isEmpty()) { menu.satir("Geçersiz kullanıcı ID'si."); return; }
        menu.satir("Giriş: " + kullanici.get());

        boolean devam = true;
        while (devam) {
            menu.baslik("Ana Menü");
            menu.satir("1 - İçerikleri listele");
            menu.satir("2 - İçerik ara");
            menu.satir("3 - İçerik oluştur");
            menu.satir("4 - İçeriği onayla/yayımla");
            menu.satir("5 - Yorum ekle");
            menu.satir("6 - Rapor TXT oluştur");
            menu.satir("0 - Çıkış");

            switch (menu.secimOku("Seçiminiz: ")) {
                case 1 -> icerikRepository.tumunuGetir().forEach(i -> menu.satir(i.toString()));
                case 2 -> {
                    String ifade = menu.oku("Arama metni: ");
                    icerikServisi.ara(ifade).forEach(i -> menu.satir(i.toString()));
                }
                case 3 -> icerikOlustur(icerikServisi, kullanici.get());
                case 4 -> icerikOnayla(kullanici.get());
                case 5 -> yorumEkle(kullanici.get());
                case 6 -> {
                    RaporServisi rapor = new RaporServisi(new DosyaYoneticisi());
                    rapor.raporYaz("rapor.txt", icerikRepository.tumunuGetir());
                    menu.satir("rapor.txt oluşturuldu.");
                }
                case 0 -> devam = false;
                default -> menu.satir("Geçersiz seçim.");
            }
        }
    }

    private void ornekVeriOlustur() {
        kullaniciRepository.ekle(new Ogrenci(1, "Ayşe Öğrenci", "ogrenci@topkapi.edu.tr", "2026001", "Bilgisayar Mühendisliği"));
        kullaniciRepository.ekle(new Akademisyen(2, "Mehmet Akademisyen", "akademisyen@topkapi.edu.tr", "Dr. Öğr. Üyesi", "Yazılım Mühendisliği"));
        kullaniciRepository.ekle(new KulupBaskani(3, "Ali Kulüp Başkanı", "kulup@topkapi.edu.tr", "Kodlama Kulübü"));
        kullaniciRepository.ekle(new Editor(4, "Zeynep Editör", "editor@topkapi.edu.tr", "Kampüs Haberleri"));
        kullaniciRepository.ekle(new Admin(5, "Can Admin", "admin@topkapi.edu.tr"));

        Fakulte muhendislik = new Fakulte(1, "Mühendislik Fakültesi", "MF");
        Kategori duyuru = new Kategori(1, "Duyuru", "Akademik duyurular");
        KampusHaberi haber = new KampusHaberi(1, "Yeni Yazılım Laboratuvarı", "Bölümümüz yeni laboratuvara kavuştu.", LocalDate.now(), muhendislik, duyuru, "Haber Merkezi", "Topkapı Üniversitesi");
        icerikRepository.ekle(haber);
        komentarOgrenciVeBildirimEkle(haber);
    }

    private void komentarOgrenciVeBildirimEkle(Icerik icerik) {
        yorumRepository.ekle(new Yorum(1, 1, icerik.getId(), "Kampüs topluluğu için faydalı bir gelişme."));
        new UygulamaBildirimi("İçerik yayınlandı").bildirimGonder(kullaniciRepository.tumunuGetir().get(0), "Yeni kampüs haberi yayınlandı.");
    }

    private void icerikOlustur(IcerikServisi servis, Kullanici kullanici) {
        if (!kullanici.haberOlusturabilirMi()) { menu.satir("Bu rol içerik oluşturamaz."); return; }
        try {
            String baslik = GirdiKontrol.zorunluMetin(menu.oku("Başlık: "), "Başlık");
            String metin = GirdiKontrol.zorunluMetin(menu.oku("Metin: "), "Metin");
            int id = IdUreticiAnahtarinaGore();
            Icerik icerik = new KampusHaberi(id, baslik, metin, LocalDate.now(), new Fakulte(1, "Mühendislik Fakültesi", "MF"), new Kategori(1, "Genel", "Kampüs içeriği"), kullanici.getAdSoyad(), "");
            servis.ekle(icerik, kullanici);
            menu.satir("İçerik oluşturuldu: #" + id);
        } catch (BosAlanException | YetkisizIslemException e) { menu.satir("Hata: " + e.getMessage()); }
    }

    private int IdUreticiAnahtarinaGore() {
        return icerikRepository.tumunuGetir().size() + 1;
    }

    private void icerikOnayla(Kullanici kullanici) {
        try {
            int id = GirdiKontrol.pozitifSayi(menu.oku("İçerik ID: "), "İçerik ID");
            Icerik icerik = icerikRepository.bul(id);
            new OnayServisi().onayla(icerik, kullanici);
            menu.satir("İçerik yayınlandı: #" + id);
        } catch (KampusException | IllegalArgumentException e) { menu.satir("Hata: " + e.getMessage()); }
    }

    private void yorumEkle(Kullanici kullanici) {
        try {
            int icerikId = GirdiKontrol.pozitifSayi(menu.oku("İçerik ID: "), "İçerik ID");
            String metin = GirdiKontrol.zorunluMetin(menu.oku("Yorum: "), "Yorum");
            yorumRepository.ekle(new Yorum(yorumRepository.tumunuGetir().size() + 1, kullanici.getId(), icerikId, metin));
            menu.satir("Yorum eklendi.");
        } catch (BosAlanException e) { menu.satir("Hata: " + e.getMessage()); }
    }
}
