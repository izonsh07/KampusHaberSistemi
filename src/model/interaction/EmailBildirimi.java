package model.interaction;

public class EmailBildirimi extends Bildirim {
    public EmailBildirimi(String mesaj) { super(mesaj); }
    @Override public String getBildirimTuru() { return "E-posta Bildirimi"; }
}
