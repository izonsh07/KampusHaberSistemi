// Haberleri rapor.txt dosyasına yazar
public class RaporServisi {

    private IcerikServisi icerik;
    private DosyaYoneticisi dosya;

    public RaporServisi(IcerikServisi icerik, DosyaYoneticisi dosya) {
        this.icerik = icerik;
        this.dosya = dosya;
    }

    public void raporuKaydet() {
        String rapor = "--- RAPOR ---\n";
        for (int i = 0; i < icerik.getBasliklar().size(); i++) {
            rapor += icerik.getBasliklar().get(i) + " | " + icerik.getDurumlar().get(i) + "\n";
        }
        dosya.yaz("rapor.txt", rapor);
    }
}
