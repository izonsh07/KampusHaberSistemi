package service;

import exception.BosAlanException;
import exception.KayitBulunamadiException;
import exception.YetkisizIslemException;
import model.content.AcilDuyuru;
import model.content.EtkinlikDuyurusu;
import model.content.Fakulte;
import model.content.Icerik;
import model.content.KampusHaberi;
import model.content.Kategori;
import model.user.Admin;
import model.user.Kullanici;
import repository.IcerikRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * IcerikServisi
 * Haber / duyuru oluşturma, listeleme, arama (Overloading), beğenme ve silme işlemleri.
 * Yeni oluşturulan her içerik "ONAY_BEKLIYOR" durumunda başlar; yayına alma işi OnayServisi'ndedir.
 *
 * Sorumlu: 5. Öğrenci
 */
public class IcerikServisi {

    private final IcerikRepository icerikRepository;
    private final GirisServisi girisServisi;

    public IcerikServisi(IcerikRepository icerikRepository, GirisServisi girisServisi) {
        this.icerikRepository = icerikRepository;
        this.girisServisi = girisServisi;
    }

    // =========================================================
    //  İÇERİK OLUŞTURMA
    // =========================================================

    /** Fakülte haberi oluşturur (Akademisyen, Editör, Admin). */
    public KampusHaberi haberOlustur(String baslik, String metin, Fakulte fakulte, Kategori kategori)
            throws BosAlanException, YetkisizIslemException {
        Kullanici yazar = olusturmaYetkisiKontrol();
        alanKontrol(baslik, metin);

        KampusHaberi haber = new KampusHaberi(baslik.trim(), metin.trim(), yazar, fakulte, kategori);
        icerikRepository.ekle(haber);
        return haber;
    }

    /** Kulüp etkinlik duyurusu oluşturur. */
    public EtkinlikDuyurusu etkinlikOlustur(String baslik, String metin, Fakulte fakulte, Kategori kategori,
                                            LocalDate etkinlikTarihi, String yer)
            throws BosAlanException, YetkisizIslemException {
        Kullanici yazar = olusturmaYetkisiKontrol();
        alanKontrol(baslik, metin);
        if (yer == null || yer.trim().isEmpty()) {
            throw new BosAlanException("Etkinlik yeri boş bırakılamaz.");
        }
        if (etkinlikTarihi == null || etkinlikTarihi.isBefore(LocalDate.now())) {
            throw new BosAlanException("Etkinlik tarihi bugünden önce olamaz.");
        }

        EtkinlikDuyurusu etkinlik = new EtkinlikDuyurusu(baslik.trim(), metin.trim(), yazar,
                fakulte, kategori, etkinlikTarihi, yer.trim());
        icerikRepository.ekle(etkinlik);
        return etkinlik;
    }

    /** Acil sınav / akademik duyuru oluşturur. Öncelik 1 (düşük) - 3 (yüksek). */
    public AcilDuyuru acilDuyuruOlustur(String baslik, String metin, Fakulte fakulte, Kategori kategori,
                                        int oncelik)
            throws BosAlanException, YetkisizIslemException {
        Kullanici yazar = olusturmaYetkisiKontrol();
        alanKontrol(baslik, metin);
        if (oncelik < 1 || oncelik > 3) {
            throw new BosAlanException("Öncelik 1 ile 3 arasında olmalıdır.");
        }

        AcilDuyuru duyuru = new AcilDuyuru(baslik.trim(), metin.trim(), yazar, fakulte, kategori, oncelik);
        icerikRepository.ekle(duyuru);
        return duyuru;
    }

    // =========================================================
    //  LİSTELEME
    // =========================================================

    /** Sadece yayındaki içerikleri döndürür (öğrencilerin göreceği liste). */
    public List<Icerik> yayindakileriListele() {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (Icerik.DURUM_YAYINDA.equals(i.getDurum())) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    /** Aktif kullanıcının kendi yazdığı içerikler (her durumda). */
    public List<Icerik> benimIceriklerim() throws YetkisizIslemException {
        Kullanici aktif = girisServisi.aktifKullaniciGetirZorunlu();
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (i.getYazar() != null && i.getYazar().getId() == aktif.getId()) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    public Icerik idIleBul(int id) throws KayitBulunamadiException {
        Icerik icerik = icerikRepository.idIleBul(id);
        if (icerik == null) {
            throw new KayitBulunamadiException("İçerik bulunamadı. ID: " + id);
        }
        return icerik;
    }

    // =========================================================
    //  ARAMA  (METHOD OVERLOADING - aynı isim, farklı parametre)
    // =========================================================

    /** 1) Anahtar kelimeye göre arama (başlık + metin). */
    public List<Icerik> ara(String anahtarKelime) {
        List<Icerik> sonuc = new ArrayList<>();
        if (anahtarKelime == null || anahtarKelime.trim().isEmpty()) {
            return sonuc;
        }
        for (Icerik i : yayindakileriListele()) {
            if (i.eslesir(anahtarKelime)) {          // Aranabilir arayüzü
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    /** 2) Fakülteye göre arama. */
    public List<Icerik> ara(Fakulte fakulte) {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : yayindakileriListele()) {
            if (i.getFakulte() != null && i.getFakulte().equals(fakulte)) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    /** 3) Kategoriye göre arama. */
    public List<Icerik> ara(Kategori kategori) {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : yayindakileriListele()) {
            if (i.getKategori() != null && i.getKategori().equals(kategori)) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    /** 4) Anahtar kelime + kategori birlikte. */
    public List<Icerik> ara(String anahtarKelime, Kategori kategori) {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : ara(anahtarKelime)) {
            if (i.getKategori() != null && i.getKategori().equals(kategori)) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    /** 5) Tarih aralığına göre (oluşturma tarihi). */
    public List<Icerik> ara(LocalDate baslangic, LocalDate bitis) {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : yayindakileriListele()) {
            LocalDate t = i.getOlusturmaTarihi().toLocalDate();
            if (!t.isBefore(baslangic) && !t.isAfter(bitis)) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    // =========================================================
    //  BEĞENME / SİLME
    // =========================================================

    /** Yayındaki bir içeriği beğenir. */
    public void begen(int icerikId) throws KayitBulunamadiException, YetkisizIslemException {
        girisServisi.aktifKullaniciGetirZorunlu();
        Icerik icerik = idIleBul(icerikId);
        if (!Icerik.DURUM_YAYINDA.equals(icerik.getDurum())) {
            throw new YetkisizIslemException("Sadece yayındaki içerikler beğenilebilir.");
        }
        icerik.begeniArtir();
    }

    /** İçeriği siler. Sadece içeriğin yazarı veya Admin silebilir. */
    public void sil(int icerikId) throws KayitBulunamadiException, YetkisizIslemException {
        Kullanici aktif = girisServisi.aktifKullaniciGetirZorunlu();
        Icerik icerik = idIleBul(icerikId);

        boolean yazarMi = icerik.getYazar() != null && icerik.getYazar().getId() == aktif.getId();
        boolean adminMi = aktif instanceof Admin;
        if (!yazarMi && !adminMi) {
            throw new YetkisizIslemException("Bu içeriği silme yetkiniz yok.");
        }
        icerikRepository.sil(icerikId);
    }

    // =========================================================
    //  YARDIMCI METOTLAR
    // =========================================================

    private Kullanici olusturmaYetkisiKontrol() throws YetkisizIslemException {
        Kullanici aktif = girisServisi.aktifKullaniciGetirZorunlu();
        // Çok biçimlilik: her alt sınıf icerikOlusturabilir() metodunu kendine göre override eder
        if (!aktif.icerikOlusturabilir()) {
            throw new YetkisizIslemException(aktif.getRolAdi() + " rolü içerik oluşturamaz.");
        }
        return aktif;
    }

    private void alanKontrol(String baslik, String metin) throws BosAlanException {
        if (baslik == null || baslik.trim().isEmpty()) {
            throw new BosAlanException("Başlık boş bırakılamaz.");
        }
        if (metin == null || metin.trim().isEmpty()) {
            throw new BosAlanException("İçerik metni boş bırakılamaz.");
        }
        if (baslik.trim().length() > 100) {
            throw new BosAlanException("Başlık en fazla 100 karakter olabilir.");
        }
    }
}
