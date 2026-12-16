package model.interaction;

import java.time.LocalDate;

public class Yorum {
    private final int id;
    private final int kullaniciId;
    private final int icerikId;
    private String metin;
    private final LocalDate tarih;

    public Yorum(int id, int kullaniciId, int icerikId, String metin) {
        if (id <= 0 || kullaniciId <= 0 || icerikId <= 0) throw new IllegalArgumentException("Kimlik bilgileri pozitif olmalıdır.");
        this.id = id; this.kullaniciId = kullaniciId; this.icerikId = icerikId;
        setMetin(metin); this.tarih = LocalDate.now();
    }
    public int getId() { return id; }
    public int getKullaniciId() { return kullaniciId; }
    public int getIcerikId() { return icerikId; }
    public String getMetin() { return metin; }
    public LocalDate getTarih() { return tarih; }
    public void setMetin(String metin) { if (metin == null || metin.isBlank()) throw new IllegalArgumentException("Yorum metni boş olamaz."); this.metin = metin.trim(); }
    @Override public String toString() { return "Yorum #" + id + " (İçerik #" + icerikId + "): " + metin; }
}
