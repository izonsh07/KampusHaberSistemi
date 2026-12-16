package util;

public class IdUretici {
    private int sonrakiId;
    public IdUretici(int baslangic) { this.sonrakiId = baslangic; }
    public synchronized int yeniId() { return sonrakiId++; }
}
