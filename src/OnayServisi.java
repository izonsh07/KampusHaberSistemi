// Editör haberi onaylar
public class OnayServisi {

    private GirisServisi giris;
    private IcerikServisi icerik;

    public OnayServisi(GirisServisi giris, IcerikServisi icerik) {
        this.giris = giris;
        this.icerik = icerik;
    }

    public void onayla(int no) {
        if (giris.getAktifRol().equals("Editor")) {
            icerik.getDurumlar().set(no, "YAYINDA");
        } else {
            System.out.println("Sadece editör onaylayabilir!");
        }
    }
}
