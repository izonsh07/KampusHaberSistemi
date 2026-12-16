package repository;

import java.util.ArrayList;
import java.util.List;
import model.user.Kullanici;
import exception.KayitBulunamadiException;

public class KullaniciRepository {
    private final List<Kullanici> kullanicilar = new ArrayList<>();
    public void ekle(Kullanici kullanici) { if (kullanici == null) throw new IllegalArgumentException("Kullanıcı boş olamaz."); kullanicilar.add(kullanici); }
    public List<Kullanici> tumunuGetir() { return new ArrayList<>(kullanicilar); }
    public Kullanici bul(int id) throws KayitBulunamadiException {
        return kullanicilar.stream().filter(k -> k.getId() == id).findFirst().orElseThrow(() -> new KayitBulunamadiException("Kullanıcı bulunamadı: " + id));
    }
}
