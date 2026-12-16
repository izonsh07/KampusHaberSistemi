package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import model.content.Icerik;
import exception.KayitBulunamadiException;

public class IcerikRepository {
    private final List<Icerik> icerikler = new ArrayList<>();
    public void ekle(Icerik icerik) { if (icerik == null) throw new IllegalArgumentException("İçerik boş olamaz."); icerikler.add(icerik); }
    public List<Icerik> tumunuGetir() { return new ArrayList<>(icerikler); }
    public Icerik bul(int id) throws KayitBulunamadiException {
        return icerikler.stream().filter(i -> i.getId() == id).findFirst().orElseThrow(() -> new KayitBulunamadiException("İçerik bulunamadı: " + id));
    }
    public List<Icerik> ara(String metin) {
        if (metin == null || metin.isBlank()) return tumunuGetir();
        return icerikler.stream().filter(i -> i.ara(metin)).collect(Collectors.toList());
    }
}
