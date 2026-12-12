import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Dosyaya yazma ve okuma
public class DosyaYoneticisi {

    public void yaz(String dosyaAdi, String metin) {
        try {
            Files.writeString(Path.of(dosyaAdi), metin);
        } catch (IOException e) {
            System.out.println("Dosyaya yazılamadı!");
        }
    }

    public String oku(String dosyaAdi) {
        try {
            return Files.readString(Path.of(dosyaAdi));
        } catch (IOException e) {
            return "Dosya okunamadı!";
        }
    }
}
