package service;

import exception.KampusException;
import model.content.Icerik;
import model.user.Kullanici;
import repository.IcerikRepository;
import repository.KullaniciRepository;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * RaporServisi
 * Sistemdeki içerik ve kullanıcı istatistiklerini hesaplar,
 * rapor metnini oluşturur ve "rapor.txt" dosyasına yazar (Dosya I/O).
 *
 * Sorumlu: 5. Öğrenci
 */
public class RaporServisi {

    public static final String VARSAYILAN_DOSYA = "rapor.txt";
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    private static final String CIZGI = "==================================================";

    private final IcerikRepository icerikRepository;
    private final KullaniciRepository kullaniciRepository;

    public RaporServisi(IcerikRepository icerikRepository, KullaniciRepository kullaniciRepository) {
        this.icerikRepository = icerikRepository;
        this.kullaniciRepository = kullaniciRepository;
    }

    // =========================================================
    //  İSTATİSTİK METOTLARI
    // =========================================================

    /** Duruma göre içerik sayıları (ONAY_BEKLIYOR, YAYINDA, REDDEDILDI ...). */
    public Map<String, Integer> durumaGoreSayilar() {
        Map<String, Integer> harita = new LinkedHashMap<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            harita.merge(i.getDurum(), 1, Integer::sum);
        }
        return harita;
    }

    /** İçerik türüne göre sayılar. getTur() her alt sınıfta override edilir (Polymorphism). */
    public Map<String, Integer> tureGoreSayilar() {
        Map<String, Integer> harita = new LinkedHashMap<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            harita.merge(i.getTur(), 1, Integer::sum);
        }
        return harita;
    }

    /** Fakülteye göre içerik sayıları. */
    public Map<String, Integer> fakulteyeGoreSayilar() {
        Map<String, Integer> harita = new LinkedHashMap<>();
        for (Icerik i : icerikRepository.tumunuGetir()) {
            String ad = (i.getFakulte() == null) ? "Belirtilmemiş" : i.getFakulte().getAd();
            harita.merge(ad, 1, Integer::sum);
        }
        return harita;
    }

    /** Rol bazında kullanıcı sayıları. */
    public Map<String, Integer> roleGoreKullaniciSayilari() {
        Map<String, Integer> harita = new LinkedHashMap<>();
        for (Kullanici k : kullaniciRepository.tumunuGetir()) {
            harita.merge(k.getRolAdi(), 1, Integer::sum);
        }
        return harita;
    }

    /** En çok beğeni alan içerik (yoksa null). */
    public Icerik enCokBegenilen() {
        Icerik enIyi = null;
        for (Icerik i : icerikRepository.tumunuGetir()) {
            if (enIyi == null || i.getBegeniSayisi() > enIyi.getBegeniSayisi()) {
                enIyi = i;
            }
        }
        return enIyi;
    }

    /** Toplam beğeni sayısı. */
    public int toplamBegeni() {
        int toplam = 0;
        for (Icerik i : icerikRepository.tumunuGetir()) {
            toplam += i.getBegeniSayisi();
        }
        return toplam;
    }

    // =========================================================
    //  RAPOR OLUŞTURMA
    // =========================================================

    /** Tam rapor metnini String olarak üretir (konsola da basılabilir). */
    public String raporOlustur() {
        List<Icerik> icerikler = icerikRepository.tumunuGetir();
        StringBuilder sb = new StringBuilder();

        sb.append(CIZGI).append("\n");
        sb.append("   KAMPÜS HABER VE DUYURU SİSTEMİ - GENEL RAPOR\n");
        sb.append("   Oluşturulma: ").append(LocalDateTime.now().format(FORMAT)).append("\n");
        sb.append(CIZGI).append("\n\n");

        sb.append("Toplam kullanıcı : ").append(kullaniciRepository.tumunuGetir().size()).append("\n");
        sb.append("Toplam içerik    : ").append(icerikler.size()).append("\n");
        sb.append("Toplam beğeni    : ").append(toplamBegeni()).append("\n\n");

        haritaYaz(sb, "KULLANICI ROLLERİ", roleGoreKullaniciSayilari());
        haritaYaz(sb, "İÇERİK DURUMLARI", durumaGoreSayilar());
        haritaYaz(sb, "İÇERİK TÜRLERİ", tureGoreSayilar());
        haritaYaz(sb, "FAKÜLTELERE GÖRE", fakulteyeGoreSayilar());

        Icerik populer = enCokBegenilen();
        sb.append("--- EN ÇOK BEĞENİLEN İÇERİK ---\n");
        if (populer == null) {
            sb.append("  (Henüz içerik yok)\n\n");
        } else {
            sb.append("  [").append(populer.getId()).append("] ").append(populer.getBaslik())
              .append(" - ").append(populer.getBegeniSayisi()).append(" beğeni\n\n");
        }

        sb.append("--- İÇERİK LİSTESİ ---\n");
        if (icerikler.isEmpty()) {
            sb.append("  (Kayıt yok)\n");
        }
        for (Icerik i : icerikler) {
            sb.append(String.format("  #%-3d %-18s %-14s %s (Yazar: %s, Beğeni: %d)%n",
                    i.getId(),
                    i.getTur(),
                    i.getDurum(),
                    i.getBaslik(),
                    i.getYazar() == null ? "-" : i.getYazar().getAd(),
                    i.getBegeniSayisi()));
        }
        sb.append("\n").append(CIZGI).append("\n");
        return sb.toString();
    }

    // =========================================================
    //  DOSYAYA YAZMA (Overloading)
    // =========================================================

    /** Raporu varsayılan dosyaya (rapor.txt) yazar. */
    public String raporuDosyayaYaz() throws KampusException {
        return raporuDosyayaYaz(VARSAYILAN_DOSYA);
    }

    /** Raporu verilen dosya adına yazar. Yazılan dosya yolunu döndürür. */
    public String raporuDosyayaYaz(String dosyaAdi) throws KampusException {
        if (dosyaAdi == null || dosyaAdi.trim().isEmpty()) {
            dosyaAdi = VARSAYILAN_DOSYA;
        }
        // try-with-resources: dosya otomatik kapatılır
        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(dosyaAdi, StandardCharsets.UTF_8, false))) {
            yazici.write(raporOlustur());
        } catch (IOException e) {
            throw new KampusException("Rapor dosyaya yazılamadı: " + e.getMessage());
        }
        return new java.io.File(dosyaAdi).getAbsolutePath();
    }

    // ---- yardımcı ----
    private void haritaYaz(StringBuilder sb, String baslik, Map<String, Integer> harita) {
        sb.append("--- ").append(baslik).append(" ---\n");
        if (harita.isEmpty()) {
            sb.append("  (Kayıt yok)\n");
        }
        for (Map.Entry<String, Integer> e : harita.entrySet()) {
            sb.append(String.format("  %-20s : %d%n", e.getKey(), e.getValue()));
        }
        sb.append("\n");
    }
}
