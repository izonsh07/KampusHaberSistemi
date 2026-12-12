package service;

import exception.BosAlanException;
import exception.KayitBulunamadiException;
import exception.YetkisizIslemException;
import model.user.Kullanici;
import repository.KullaniciRepository;

// Kayıt, giriş ve çıkış işlemlerini yapar.
public class GirisServisi {

    private KullaniciRepository kullaniciRepository;
    private Kullanici aktifKullanici;   // şu an giriş yapmış kullanıcı

    public GirisServisi(KullaniciRepository kullaniciRepository) {
        this.kullaniciRepository = kullaniciRepository;
    }

    // Yeni kullanıcı kaydı
    public void kayitOl(Kullanici kullanici) throws BosAlanException, YetkisizIslemException {
        if (kullanici.getKullaniciAdi().isEmpty() || kullanici.getSifre().isEmpty()) {
            throw new BosAlanException("Kullanıcı adı ve şifre boş olamaz.");
        }
        if (kullaniciRepository.kullaniciAdiVarMi(kullanici.getKullaniciAdi())) {
            throw new YetkisizIslemException("Bu kullanıcı adı zaten var.");
        }
        kullaniciRepository.ekle(kullanici);
    }

    // Giriş yap
    public Kullanici girisYap(String kullaniciAdi, String sifre)
            throws BosAlanException, KayitBulunamadiException, YetkisizIslemException {
        if (kullaniciAdi.isEmpty() || sifre.isEmpty()) {
            throw new BosAlanException("Kullanıcı adı ve şifre boş olamaz.");
        }
        Kullanici kullanici = kullaniciRepository.kullaniciAdiIleBul(kullaniciAdi);
        if (kullanici == null) {
            throw new KayitBulunamadiException("Kullanıcı bulunamadı.");
        }
        if (!kullanici.getSifre().equals(sifre)) {
            throw new YetkisizIslemException("Şifre yanlış.");
        }
        aktifKullanici = kullanici;
        return kullanici;
    }

    // Çıkış yap
    public void cikisYap() {
        aktifKullanici = null;
    }

    // Giriş yapılmış mı? Yapılmamışsa hata verir.
    public Kullanici getAktifKullanici() throws YetkisizIslemException {
        if (aktifKullanici == null) {
            throw new YetkisizIslemException("Önce giriş yapmalısınız.");
        }
        return aktifKullanici;
    }
}
