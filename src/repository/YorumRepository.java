package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import model.interaction.Yorum;

public class YorumRepository {
    private final List<Yorum> yorumlar = new ArrayList<>();
    public void ekle(Yorum yorum) { if (yorum == null) throw new IllegalArgumentException("Yorum boş olamaz."); yorumlar.add(yorum); }
    public List<Yorum> tumunuGetir() { return new ArrayList<>(yorumlar); }
    public List<Yorum> icerigeGore(int icerikId) { return yorumlar.stream().filter(y -> y.getIcerikId() == icerikId).collect(Collectors.toList()); }
}
