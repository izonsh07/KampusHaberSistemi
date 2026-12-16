package model.interaction;

import java.time.LocalDateTime;
import interfaces.Bildirilebilir;
import model.user.Kullanici;

public abstract class Bildirim implements Bildirilebilir {
    private final LocalDateTime olusturmaTarihi;
    private String mesaj;

    protected Bildirim(String mesaj) {
        this.olusturmaTarihi = LocalDateTime.now();
        setMesaj(mesaj);
    }
    public LocalDateTime getOlusturmaTarihi() { return olusturmaTarihi; }
    public String getMesaj() { return mesaj; }
    public void setMesaj(String mesaj) { if (mesaj == null || mesaj.isBlank()) throw new IllegalArgumentException("Bildirim mesajı boş olamaz."); this.mesaj = mesaj.trim(); }
    public abstract String getBildirimTuru();

    @Override
    public void bildirimGonder(Kullanici kullanici, String mesaj) {
        setMesaj(mesaj);
        System.out.println("[" + getBildirimTuru() + "] " + kullanici.getEposta() + ": " + mesaj);
    }
}
