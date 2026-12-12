package service;

import exception.BosAlanException;
import exception.KayitBulunamadiException;
import exception.YetkisizIslemException;
import model.user.Kullanici;
import repository.KullaniciRepository;

/**
 * GirisServisi
 * Kullanıcı kaydı, giriş (login), çıkış (logout) ve oturum yönetimini yapar.
 * Sistemde aynı anda tek bir aktif kullanıcı (oturum) tutulur.
 *
 * Sorumlu: 5. Öğrenci
 */
public class GirisServisi {

    private final KullaniciRepository kullaniciRepository;
    private Kullanici aktifKullanici;          // Kapsülleme: dışarıdan doğrudan değiştirilemez

    public GirisServisi(KullaniciRepository kullaniciRepository) {
        this.kullaniciRepository = kullaniciRepository;
        this.aktifKullanici = null;
    }

    /**
     * Yeni kullanıcıyı sisteme kaydeder.
     * Boş alan ve aynı kullanıcı adı kontrolü yapılır.
     */
    public void kayitOl(Kullanici kullanici) throws BosAlanException, YetkisizIslemException {
        if (kullanici == null) {
            throw new BosAlanException("Kullanıcı bilgisi boş olamaz.");
        }
        bosMuKontrol(kullanici.getAd(), "Ad Soyad");
        bosMuKontrol(kullanici.getKullaniciAdi(), "Kullanıcı adı");
        bosMuKontrol(kullanici.getSifre(), "Şifre");

        if (kullanici.getSifre().length() < 4) {
            throw new BosAlanException("Şifre en az 4 karakter olmalıdır.");
        }
        if (kullaniciRepository.kullaniciAdiVarMi(kullanici.getKullaniciAdi())) {
            throw new YetkisizIslemException("Bu kullanıcı adı zaten alınmış: " + kullanici.getKullaniciAdi());
        }
        kullaniciRepository.ekle(kullanici);
    }

    /**
     * Kullanıcı adı ve şifre ile giriş yapar. Başarılı olursa aktif kullanıcıyı döndürür.
     */
    public Kullanici girisYap(String kullaniciAdi, String sifre)
            throws BosAlanException, KayitBulunamadiException, YetkisizIslemException {

        bosMuKontrol(kullaniciAdi, "Kullanıcı adı");
        bosMuKontrol(sifre, "Şifre");

        if (oturumAcikMi()) {
            throw new YetkisizIslemException("Önce mevcut oturumu kapatınız: " + aktifKullanici.getKullaniciAdi());
        }

        Kullanici bulunan = kullaniciRepository.kullaniciAdiIleBul(kullaniciAdi.trim());
        if (bulunan == null) {
            throw new KayitBulunamadiException("Kullanıcı bulunamadı: " + kullaniciAdi);
        }
        if (!bulunan.getSifre().equals(sifre)) {
            throw new YetkisizIslemException("Şifre hatalı!");
        }

        aktifKullanici = bulunan;
        return aktifKullanici;
    }

    /** Aktif oturumu kapatır. */
    public void cikisYap() {
        aktifKullanici = null;
    }

    public boolean oturumAcikMi() {
        return aktifKullanici != null;
    }

    public Kullanici getAktifKullanici() {
        return aktifKullanici;
    }

    /**
     * Diğer servislerin kullandığı ortak kontrol:
     * Oturum açık değilse hata fırlatır, açıksa aktif kullanıcıyı döndürür.
     */
    public Kullanici aktifKullaniciGetirZorunlu() throws YetkisizIslemException {
        if (!oturumAcikMi()) {
            throw new YetkisizIslemException("Bu işlem için önce giriş yapmalısınız.");
        }
        return aktifKullanici;
    }

    /** Aktif kullanıcının şifresini değiştirir. */
    public void sifreDegistir(String eskiSifre, String yeniSifre)
            throws BosAlanException, YetkisizIslemException {
        Kullanici k = aktifKullaniciGetirZorunlu();
        bosMuKontrol(eskiSifre, "Eski şifre");
        bosMuKontrol(yeniSifre, "Yeni şifre");

        if (!k.getSifre().equals(eskiSifre)) {
            throw new YetkisizIslemException("Eski şifre hatalı!");
        }
        if (yeniSifre.length() < 4) {
            throw new BosAlanException("Yeni şifre en az 4 karakter olmalıdır.");
        }
        k.setSifre(yeniSifre);
    }

    // ---- yardımcı metot ----
    private void bosMuKontrol(String deger, String alanAdi) throws BosAlanException {
        if (deger == null || deger.trim().isEmpty()) {
            throw new BosAlanException(alanAdi + " boş bırakılamaz.");
        }
    }
}
