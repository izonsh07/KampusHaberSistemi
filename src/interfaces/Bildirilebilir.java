package interfaces;

import model.user.Kullanici;

public interface Bildirilebilir {
    void bildirimGonder(Kullanici kullanici, String mesaj);
}
