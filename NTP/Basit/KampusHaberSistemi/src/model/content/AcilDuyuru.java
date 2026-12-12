package model.content;

import model.user.Kullanici;

/** [YER TUTUCU - 2. Öğrenci] */
public class AcilDuyuru extends Icerik {
    private final int oncelik;

    public AcilDuyuru(String baslik, String metin, Kullanici yazar, Fakulte fakulte, Kategori kategori,
                      int oncelik) {
        super(baslik, metin, yazar, fakulte, kategori);
        this.oncelik = oncelik;
    }
    @Override public String getTur() { return "Acil Duyuru"; }
    public int getOncelik() { return oncelik; }
}
