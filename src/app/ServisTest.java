package app;

import java.time.LocalDate;

import exception.KayitBulunamadiException;
import exception.YetkisizIslemException;
import model.content.Fakulte;
import model.content.Icerik;
import model.content.KampusHaberi;
import model.content.Kategori;
import model.user.Akademisyen;
import model.user.Editor;
import repository.IcerikRepository;
import repository.KullaniciRepository;
import service.IcerikServisi;
import service.OnayServisi;
import service.RaporServisi;
import util.DosyaYoneticisi;

/** Öğrenci 5 (mohibullahmukhtar) tarafından eklenen servis test akışı. */
public class ServisTest {
    public static void main(String[] args) {
        KullaniciRepository kullaniciRepository = new KullaniciRepository();
        IcerikRepository icerikRepository = new IcerikRepository();

        Akademisyen akademisyen = new Akademisyen(
                2, "Mehmet Akademisyen", "akademisyen@topkapi.edu.tr",
                "Dr. Öğr. Üyesi", "Yazılım Mühendisliği");
        Editor editor = new Editor(4, "Zeynep Editör", "editor@topkapi.edu.tr", "Haber");
        kullaniciRepository.ekle(akademisyen);
        kullaniciRepository.ekle(editor);

        IcerikServisi icerikServisi = new IcerikServisi(icerikRepository);
        OnayServisi onayServisi = new OnayServisi();

        Fakulte fakulte = new Fakulte(1, "Mühendislik Fakültesi", "MF");
        Kategori kategori = new Kategori(1, "Akademik", "Akademik duyurular");

        Icerik icerik = new KampusHaberi(
                1, "Yazılım Laboratuvarı", "Yazılım laboratuvarı açıldı.",
                LocalDate.now(), fakulte, kategori,
                akademisyen.getAdSoyad(), "Topkapı Üniversitesi");

        try {
            icerikServisi.ekle(icerik, akademisyen);
            onayServisi.onayla(icerik, editor);

            Icerik bulunan = icerikRepository.bul(1);
            if (!bulunan.isYayinda()) {
                throw new IllegalStateException("İçerik başarıyla yayına alınmadı.");
            }

            RaporServisi raporServisi = new RaporServisi(new DosyaYoneticisi());
            raporServisi.raporYaz("servis-test.txt", icerikRepository.tumunuGetir());
            System.out.println("Servis testleri başarılı: " + bulunan.getBaslik());
        } catch (YetkisizIslemException | KayitBulunamadiException e) {
            System.out.println("Beklenen test hatası: " + e.getMessage());
        }
    }
}
