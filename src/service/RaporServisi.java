package service;

import java.util.List;
import util.DosyaYoneticisi;
import model.content.Icerik;

public class RaporServisi {
    private final DosyaYoneticisi dosyaYoneticisi;
    public RaporServisi(DosyaYoneticisi dosyaYoneticisi) { this.dosyaYoneticisi = dosyaYoneticisi; }
    public void raporYaz(String dosyaAdi, List<Icerik> icerikler) { dosyaYoneticisi.icerikRaporaYaz(dosyaAdi, icerikler); }
}
