package model.interaction;

public class UygulamaBildirimi extends Bildirim {
    public UygulamaBildirimi(String mesaj) { super(mesaj); }
    @Override public String getBildirimTuru() { return "Uygulama Bildirimi"; }
}
