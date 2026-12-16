package model.interaction;

public class KaydedilenIcerik {
    private final int id;
    private final int kullaniciId;
    private final int icerikId;

    public KaydedilenIcerik(int id, int kullaniciId, int icerikId) {
        if (id <= 0 || kullaniciId <= 0 || icerikId <= 0) throw new IllegalArgumentException("Kimlik bilgileri pozitif olmalıdır.");
        this.id = id; this.kullaniciId = kullaniciId; this.icerikId = icerikId;
    }
    public int getId() { return id; }
    public int getKullaniciId() { return kullaniciId; }
    public int getIcerikId() { return icerikId; }
}
