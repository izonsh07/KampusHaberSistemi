package service;

import exception.YetkisizIslemException;
import model.content.Icerik;
import model.user.Kullanici;

public class OnayServisi {
    public void onayla(Icerik icerik, Kullanici kullanici) throws YetkisizIslemException {
        if (!kullanici.onaylayabilirMi()) throw new YetkisizIslemException("Bu kullanıcı içeriği onaylayamaz.");
        if (!icerik.isYayinlanabilir()) throw new YetkisizIslemException("İçerik yayınlanabilir durumda değil.");
        icerik.yayinaAl();
    }
}
