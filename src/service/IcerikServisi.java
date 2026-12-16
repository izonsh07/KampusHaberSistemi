package service;

import java.util.List;
import exception.YetkisizIslemException;
import model.content.Icerik;
import model.user.Kullanici;
import repository.IcerikRepository;

public class IcerikServisi {
    private final IcerikRepository repository;
    public IcerikServisi(IcerikRepository repository) { this.repository = repository; }
    public void ekle(Icerik icerik, Kullanici kullanici) throws YetkisizIslemException {
        if (!kullanici.haberOlusturabilirMi()) throw new YetkisizIslemException("Bu kullanıcı içerik oluşturamaz.");
        repository.ekle(icerik);
    }
    public List<Icerik> listele() { return repository.tumunuGetir(); }
    public List<Icerik> ara(String metin) { return repository.ara(metin); }
}
