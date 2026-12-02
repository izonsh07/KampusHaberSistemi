package model.content;

import java.time.LocalDate;
public abstract class Icerik{

    protected int id;
    protected String baslik;
    protected String metin;
    protected LocalDate yayinTarihi;
    protected Fakulte fakulte;
    protected Kategori kategori;

    public Icerik(int id, String baslik, String metin, LocalDate yayinTarihi,
                  Fakulte fakulte, Kategori kategori){
        setId(id);
        setBaslik(baslik);
        setMetin(metin);
        setYayinTarihi(yayinTarihi);
        setFakulte(fakulte);
        setKategori(kategori);
    }


    public abstract String getIcerikTipi();
    public int getId(){
        return id;
    }
    public void setId(int id){
        if (id <= 0){
            throw new IllegalArgumentException("İçerik ID pozitif bir sayı olmalıdır.");
        }
        this.id = id;
    }


    public String getBaslik(){
        return baslik;
    }
    public void setBaslik(String baslik){
        if (baslik == null || baslik.isBlank()){
            throw new IllegalArgumentException("Başlık boş olamaz.");
        }
        this.baslik = baslik.trim();
    }


    public String getMetin(){
        return metin;
    }
    public void setMetin(String metin){
        if (metin == null || metin.isBlank()){
            throw new IllegalArgumentException("İçerik metni boş olamaz.");
        }
        this.metin = metin.trim();
    }


    public LocalDate getYayinTarihi(){
        return yayinTarihi;
    }
    public void setYayinTarihi(LocalDate yayinTarihi){
        if (yayinTarihi == null){
            throw new IllegalArgumentException("Yayın tarihi boş olamaz.");
        }
        this.yayinTarihi = yayinTarihi;
    }


    public Fakulte getFakulte(){
        return fakulte;
    }
    public void setFakulte(Fakulte fakulte){
        if (fakulte == null){
            throw new IllegalArgumentException("Fakülte bilgisi boş olamaz.");
        }
        this.fakulte = fakulte;
    }


    public Kategori getKategori(){
        return kategori;
    }
    public void setKategori(Kategori kategori){
        if (kategori == null){
            throw new IllegalArgumentException("Kategori bilgisi boş olamaz.");
        }
        this.kategori = kategori;
    }


    @Override
    public String toString(){
        return "[" + getIcerikTipi() + "] #" + id + " - " + baslik
                + " | " + kategori.getAd() + " | " + fakulte.getKod()
                + " (" + yayinTarihi + ")";
    }
}
