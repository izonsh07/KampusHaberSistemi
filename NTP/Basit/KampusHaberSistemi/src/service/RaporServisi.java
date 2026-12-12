package service;

import exception.KampusException;
import model.content.Icerik;
import repository.IcerikRepository;
import repository.KullaniciRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

// Sistem raporunu hazırlar ve rapor.txt dosyasına yazar.
public class RaporServisi {

    private IcerikRepository icerikRepository;
    private KullaniciRepository kullaniciRepository;

    public RaporServisi(IcerikRepository icerikRepository, KullaniciRepository kullaniciRepository) {
        this.icerikRepository = icerikRepository;
        this.kullaniciRepository = kullaniciRepository;
    }

    // Rapor metnini oluşturur
    public String raporOlustur() {
        int yayinda = 0, bekleyen = 0, reddedilen = 0;

        String liste = "";
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (i.getDurum().equals(Icerik.DURUM_YAYINDA)) yayinda++;
            else if (i.getDurum().equals(Icerik.DURUM_ONAY_BEKLIYOR)) bekleyen++;
            else reddedilen++;

            liste += i.toString() + "\n";
        }

        String rapor = "===== KAMPÜS HABER SİSTEMİ RAPORU =====\n"
                + "Kullanıcı sayısı : " + kullaniciRepository.tumunuGetir().size() + "\n"
                + "İçerik sayısı    : " + icerikRepository.tumunuGetir().size() + "\n"
                + "Yayında          : " + yayinda + "\n"
                + "Onay bekleyen    : " + bekleyen + "\n"
                + "Reddedilen       : " + reddedilen + "\n"
                + "\n--- İçerikler ---\n"
                + liste;
        return rapor;
    }

    // Raporu dosyaya yazar
    public void dosyayaYaz(String dosyaAdi) throws KampusException {
        try (FileWriter yazici = new FileWriter(dosyaAdi, StandardCharsets.UTF_8)) {
            yazici.write(raporOlustur());
        } catch (IOException e) {
            throw new KampusException("Dosyaya yazılamadı: " + e.getMessage());
        }
    }

    // Overloading: dosya adı verilmezse rapor.txt kullanılır
    public void dosyayaYaz() throws KampusException {
        dosyayaYaz("rapor.txt");
    }
}
