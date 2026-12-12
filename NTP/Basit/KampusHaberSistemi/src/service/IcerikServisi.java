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
import model.user.Kullanici;
import repository.IcerikRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Haber ve duyuru oluşturma, listeleme, arama ve beğenme işlemleri.
public class IcerikServisi {

    private IcerikRepository icerikRepository;
    private GirisServisi girisServisi;

    public IcerikServisi(IcerikRepository icerikRepository, GirisServisi girisServisi) {
        this.icerikRepository = icerikRepository;
        this.girisServisi = girisServisi;
    }

    // ---------- İçerik oluşturma ----------

    public void haberOlustur(String baslik, String metin, Fakulte fakulte, Kategori kategori)
            throws BosAlanException, YetkisizIslemException {
        Kullanici yazar = yetkiKontrol();
        bosKontrol(baslik, metin);
        icerikRepository.ekle(new KampusHaberi(baslik, metin, yazar, fakulte, kategori));
    }

    public void etkinlikOlustur(String baslik, String metin, Fakulte fakulte, Kategori kategori,
                                LocalDate tarih, String yer)
            throws BosAlanException, YetkisizIslemException {
        Kullanici yazar = yetkiKontrol();
        bosKontrol(baslik, metin);
        icerikRepository.ekle(new EtkinlikDuyurusu(baslik, metin, yazar, fakulte, kategori, tarih, yer));
    }

    public void acilDuyuruOlustur(String baslik, String metin, Fakulte fakulte, Kategori kategori, int oncelik)
            throws BosAlanException, YetkisizIslemException {
        Kullanici yazar = yetkiKontrol();
        bosKontrol(baslik, metin);
        icerikRepository.ekle(new AcilDuyuru(baslik, metin, yazar, fakulte, kategori, oncelik));
    }

    // ---------- Listeleme ----------

    // Sadece yayındaki içerikler
    public List<Icerik> yayindakiler() {
        List<Icerik> liste = new ArrayList<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (i.getDurum().equals(Icerik.DURUM_YAYINDA)) {
                liste.add(i);
            }
        }
        return liste;
    }

    // ---------- Arama (Overloading: aynı isim, farklı parametre) ----------

    public List<Icerik> ara(String kelime) {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : yayindakiler()) {
            if (i.eslesir(kelime)) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    public List<Icerik> ara(Fakulte fakulte) {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : yayindakiler()) {
            if (i.getFakulte().equals(fakulte)) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    public List<Icerik> ara(Kategori kategori) {
        List<Icerik> sonuc = new ArrayList<>();
        for (Icerik i : yayindakiler()) {
            if (i.getKategori().equals(kategori)) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }

    // ---------- Beğenme ----------

    public void begen(int id) throws KayitBulunamadiException, YetkisizIslemException {
        girisServisi.getAktifKullanici();   // giriş yapılmış olmalı
        Icerik icerik = icerikRepository.idIleBul(id);
        if (icerik == null) {
            throw new KayitBulunamadiException("İçerik bulunamadı: " + id);
        }
        icerik.begeniArtir();
    }

    // ---------- Yardımcı metotlar ----------

    // Kullanıcı içerik oluşturabilir mi?
    private Kullanici yetkiKontrol() throws YetkisizIslemException {
        Kullanici k = girisServisi.getAktifKullanici();
        if (!k.icerikOlusturabilir()) {
            throw new YetkisizIslemException(k.getRolAdi() + " içerik oluşturamaz.");
        }
        return k;
    }

    private void bosKontrol(String baslik, String metin) throws BosAlanException {
        if (baslik.isEmpty() || metin.isEmpty()) {
            throw new BosAlanException("Başlık ve metin boş olamaz.");
        }
    }
}
