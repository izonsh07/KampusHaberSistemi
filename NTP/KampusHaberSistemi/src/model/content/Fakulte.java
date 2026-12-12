package model.content;

/** [YER TUTUCU - 2. Öğrenci] */
public class Fakulte {
    private final String ad;
    public Fakulte(String ad) { this.ad = ad; }
    public String getAd() { return ad; }

    @Override public boolean equals(Object o) {
        return o instanceof Fakulte && ((Fakulte) o).ad.equalsIgnoreCase(ad);
    }
    @Override public int hashCode() { return ad.toLowerCase().hashCode(); }
    @Override public String toString() { return ad; }
}
