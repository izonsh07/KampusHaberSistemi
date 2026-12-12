package repository;

import model.user.Kullanici;

import java.util.ArrayList;
import java.util.List;

/** [YER TUTUCU - 4. Öğrenci] Servislerin kullandığı metotlar: ekle, kullaniciAdiIleBul,
 *  kullaniciAdiVarMi, tumunuGetir */
public class KullaniciRepository {
    private final List<Kullanici> kullanicilar = new ArrayList<>();

    public void ekle(Kullanici k) { kullanicilar.add(k); }

    public Kullanici kullaniciAdiIleBul(String kullaniciAdi) {
        for (Kullanici k : kullanicilar) {
            if (k.getKullaniciAdi().equalsIgnoreCase(kullaniciAdi)) return k;
        }
        return null;
    }

    public boolean kullaniciAdiVarMi(String kullaniciAdi) { return kullaniciAdiIleBul(kullaniciAdi) != null; }

    public List<Kullanici> tumunuGetir() { return new ArrayList<>(kullanicilar); }
}
