package util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import model.content.Icerik;

public class DosyaYoneticisi {
    public void icerikRaporaYaz(String dosyaAdi, List<Icerik> icerikler) {
        Path yol = Path.of(dosyaAdi);
        try (BufferedWriter writer = Files.newBufferedWriter(yol, StandardCharsets.UTF_8)) {
            writer.write("KAMPÜS HABER VE DUYURU RAPORU"); writer.newLine();
            writer.write("==============================="); writer.newLine();
            for (Icerik icerik : icerikler) { writer.write(icerik.toString()); writer.newLine(); }
        } catch (IOException e) { throw new IllegalStateException("Rapor yazılamadı: " + e.getMessage(), e); }
    }
}
