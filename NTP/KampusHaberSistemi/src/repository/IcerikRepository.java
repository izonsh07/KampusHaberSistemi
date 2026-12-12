package repository;

import model.content.Icerik;

import java.util.ArrayList;
import java.util.List;

/** [YER TUTUCU - 4. Öğrenci] Servislerin kullandığı metotlar: ekle, idIleBul, sil, tumunuGetir */
public class IcerikRepository {
    private final List<Icerik> icerikler = new ArrayList<>();
    private int sonId = 0;

    public void ekle(Icerik i) {
        i.setId(++sonId);
        icerikler.add(i);
    }

    public Icerik idIleBul(int id) {
        for (Icerik i : icerikler) {
            if (i.getId() == id) return i;
        }
        return null;
    }

    public boolean sil(int id) { return icerikler.removeIf(i -> i.getId() == id); }

    public List<Icerik> tumunuGetir() { return new ArrayList<>(icerikler); }
}
