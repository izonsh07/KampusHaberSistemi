package model.content;

/** [YER TUTUCU - 2. Öğrenci] */
public class Kategori {
    private final String ad;
    public Kategori(String ad) { this.ad = ad; }
    public String getAd() { return ad; }

    @Override public boolean equals(Object o) {
        return o instanceof Kategori && ((Kategori) o).ad.equalsIgnoreCase(ad);
    }
    @Override public int hashCode() { return ad.toLowerCase().hashCode(); }
    @Override public String toString() { return ad; }
}
