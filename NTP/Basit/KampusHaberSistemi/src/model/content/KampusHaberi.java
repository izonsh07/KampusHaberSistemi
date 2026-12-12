package model.content;

import model.user.Kullanici;

/** [YER TUTUCU - 2. Öğrenci] */
public class KampusHaberi extends Icerik {
    public KampusHaberi(String baslik, String metin, Kullanici yazar, Fakulte fakulte, Kategori kategori) {
        super(baslik, metin, yazar, fakulte, kategori);
    }
    @Override public String getTur() { return "Kampus Haberi"; }
}
