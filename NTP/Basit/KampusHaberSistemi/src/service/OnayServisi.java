package service;

import exception.KayitBulunamadiException;
import exception.YetkisizIslemException;
import model.content.Icerik;
import model.user.Kullanici;
import repository.IcerikRepository;

import java.util.ArrayList;
import java.util.List;

// Editör ve Admin'in içerikleri onaylaması veya reddetmesi.
public class OnayServisi {

    private IcerikRepository icerikRepository;
    private GirisServisi girisServisi;

    public OnayServisi(IcerikRepository icerikRepository, GirisServisi girisServisi) {
        this.icerikRepository = icerikRepository;
        this.girisServisi = girisServisi;
    }

    // Onay bekleyen içerikleri listeler
    public List<Icerik> onayBekleyenler() throws YetkisizIslemException {
        yetkiKontrol();
        List<Icerik> liste = new ArrayList<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (i.getDurum().equals(Icerik.DURUM_ONAY_BEKLIYOR)) {
                liste.add(i);
            }
        }
        return liste;
    }

    // İçeriği onaylayıp yayınlar
    public void onayla(int id) throws KayitBulunamadiException, YetkisizIslemException {
        yetkiKontrol();
        Icerik icerik = bul(id);
        icerik.yayinla();
    }

    // İçeriği reddeder
    public void reddet(int id) throws KayitBulunamadiException, YetkisizIslemException {
        yetkiKontrol();
        Icerik icerik = bul(id);
        icerik.setDurum(Icerik.DURUM_REDDEDILDI);
    }

    // ---------- Yardımcı metotlar ----------

    // Sadece Editör ve Admin onaylayabilir
    private void yetkiKontrol() throws YetkisizIslemException {
        Kullanici k = girisServisi.getAktifKullanici();
        if (!k.onaylayabilir()) {
            throw new YetkisizIslemException(k.getRolAdi() + " onay yetkisine sahip değil.");
        }
    }

    private Icerik bul(int id) throws KayitBulunamadiException {
        Icerik icerik = icerikRepository.idIleBul(id);
        if (icerik == null) {
            throw new KayitBulunamadiException("İçerik bulunamadı: " + id);
        }
        return icerik;
    }
}
