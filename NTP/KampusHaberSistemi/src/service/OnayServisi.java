package service;

import exception.BosAlanException;
import exception.KayitBulunamadiException;
import exception.YetkisizIslemException;
import model.content.Icerik;
import model.user.Kullanici;
import repository.IcerikRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * OnayServisi
 * Editör ve Admin rollerinin, onay bekleyen içerikleri onaylayıp yayınlaması
 * veya gerekçe ile reddetmesi işlemlerini yönetir.
 *
 * İş akışı: ONAY_BEKLIYOR  --onayla()-->  YAYINDA
 *           ONAY_BEKLIYOR  --reddet()-->  REDDEDILDI
 *           YAYINDA        --yayindanKaldir()--> ONAY_BEKLIYOR
 *
 * Sorumlu: 5. Öğrenci
 */
public class OnayServisi {

    private final IcerikRepository icerikRepository;
    private final GirisServisi girisServisi;

    public OnayServisi(IcerikRepository icerikRepository, GirisServisi girisServisi) {
        this.icerikRepository = icerikRepository;
        this.girisServisi = girisServisi;
    }

    /** Onay bekleyen tüm içerikleri listeler (sadece Editör/Admin). */
    public List<Icerik> onayBekleyenleriListele() throws YetkisizIslemException {
        onayYetkisiKontrol();
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (Icerik.DURUM_ONAY_BEKLIYOR.equals(i.getDurum())) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    /** İçeriği onaylar ve yayınlar. */
    public void onayla(int icerikId) throws KayitBulunamadiException, YetkisizIslemException {
        Kullanici onaylayan = onayYetkisiKontrol();
        Icerik icerik = bul(icerikId);

        if (!Icerik.DURUM_ONAY_BEKLIYOR.equals(icerik.getDurum())) {
            throw new YetkisizIslemException("Sadece onay bekleyen içerikler onaylanabilir. Mevcut durum: "
                    + icerik.getDurum());
        }
        // Editör kendi yazdığı içeriği onaylayamaz (Admin hariç)
        if (icerik.getYazar() != null && icerik.getYazar().getId() == onaylayan.getId()
                && !"Admin".equals(onaylayan.getRolAdi())) {
            throw new YetkisizIslemException("Kendi içeriğinizi onaylayamazsınız.");
        }

        icerik.yayinla();                 // Yayinlanabilir arayüzü metodu
        icerik.setOnaylayan(onaylayan);
        icerik.setRedGerekcesi(null);
    }

    /** İçeriği gerekçe belirterek reddeder. */
    public void reddet(int icerikId, String gerekce)
            throws KayitBulunamadiException, YetkisizIslemException, BosAlanException {
        Kullanici onaylayan = onayYetkisiKontrol();
        if (gerekce == null || gerekce.trim().isEmpty()) {
            throw new BosAlanException("Reddetme gerekçesi boş bırakılamaz.");
        }
        Icerik icerik = bul(icerikId);

        if (!Icerik.DURUM_ONAY_BEKLIYOR.equals(icerik.getDurum())) {
            throw new YetkisizIslemException("Sadece onay bekleyen içerikler reddedilebilir.");
        }
        icerik.setDurum(Icerik.DURUM_REDDEDILDI);
        icerik.setRedGerekcesi(gerekce.trim());
        icerik.setOnaylayan(onaylayan);
    }

    /** Yayındaki bir içeriği yayından kaldırıp tekrar onay sırasına alır. */
    public void yayindanKaldir(int icerikId) throws KayitBulunamadiException, YetkisizIslemException {
        onayYetkisiKontrol();
        Icerik icerik = bul(icerikId);
        if (!Icerik.DURUM_YAYINDA.equals(icerik.getDurum())) {
            throw new YetkisizIslemException("Bu içerik zaten yayında değil.");
        }
        icerik.yayindanKaldir();          // Yayinlanabilir arayüzü metodu
    }

    /** Toplu onay: listedeki tüm id'leri onaylar, başarılı olan sayısını döndürür. */
    public int topluOnayla(List<Integer> idListesi) throws YetkisizIslemException {
        onayYetkisiKontrol();
        int basarili = 0;
        for (Integer id : idListesi) {
            try {
                onayla(id);
                basarili++;
            } catch (KayitBulunamadiException | YetkisizIslemException e) {
                System.out.println("  [Atlandı] ID " + id + ": " + e.getMessage());
            }
        }
        return basarili;
    }

    /** Onay bekleyen içerik sayısı (menüde rozet olarak gösterilebilir). */
    public int bekleyenSayisi() {
        int sayac = 0;
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (Icerik.DURUM_ONAY_BEKLIYOR.equals(i.getDurum())) {
                sayac++;
            }
        }
        return sayac;
    }

    // ---- yardımcı metotlar ----

    private Kullanici onayYetkisiKontrol() throws YetkisizIslemException {
        Kullanici aktif = girisServisi.aktifKullaniciGetirZorunlu();
        // Çok biçimlilik: sadece Editor ve Admin sınıfları onaylayabilir() -> true döndürür
        if (!aktif.onaylayabilir()) {
            throw new YetkisizIslemException(aktif.getRolAdi() + " rolünün onay yetkisi yok.");
        }
        return aktif;
    }

    private Icerik bul(int id) throws KayitBulunamadiException {
        Icerik icerik = icerikRepository.idIleBul(id);
        if (icerik == null) {
            throw new KayitBulunamadiException("İçerik bulunamadı. ID: " + id);
        }
        return icerik;
    }
}
