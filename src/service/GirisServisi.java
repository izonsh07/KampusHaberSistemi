package service;

import java.util.Optional;
import model.user.Kullanici;
import repository.KullaniciRepository;

public class GirisServisi {
    private final KullaniciRepository repository;
    public GirisServisi(KullaniciRepository repository) { this.repository = repository; }
    public Optional<Kullanici> girisYap(int id) { try { return Optional.of(repository.bul(id)); } catch (Exception e) { return Optional.empty(); } }
}
