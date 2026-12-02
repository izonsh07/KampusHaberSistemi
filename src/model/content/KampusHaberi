package model.content;

import java.time.LocalDate;

public class KampusHaberi extends Icerik{
    private String yazar;
    private String kaynak;

    public KampusHaberi(int id, String baslik, String metin, LocalDate yayinTarihi,
                        Fakulte fakulte, Kategori kategori, String yazar, String kaynak){

        super(id, baslik, metin, yayinTarihi, fakulte, kategori);
        setYazar(yazar);
        setKaynak(kaynak);
    }

    @Override
    public String getIcerikTipi(){
        return "Kampüs Haberi";
    }


    public String getYazar(){
        return yazar;
    }
    public void setYazar(String yazar){
        if (yazar == null || yazar.isBlank()){
            throw new IllegalArgumentException("Yazar adı boş olamaz.");
        }
        this.yazar = yazar.trim();
    }


    public String getKaynak(){
        return kaynak;
    }
    public void setKaynak(String kaynak){
        if (kaynak == null){
            this.kaynak = "";
        }else{
            this.kaynak = kaynak.trim();
        }
    }

    @Override
    public String toString(){
        String temelBilgi = super.toString();
        if (kaynak.isEmpty()){
            return temelBilgi + " | Yazar: " + yazar;
        }
        return temelBilgi + " | Yazar: " + yazar + " | Kaynak: " + kaynak;
    }
}


