package Sonify;


public class Lagu {
    protected String idLagu;
    protected String judul;
    protected String artis;

    public Lagu(String idLagu, String judul, String artis) {
        this.idLagu = idLagu;
        this.judul = judul;
        this.artis = artis;
    }

    public String getIdLagu() {
        return idLagu;
    }

    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public void setIdLagu(String idLagu) {
        this.idLagu = idLagu;
    }
    
    
    
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }


    public void tampilkanInfo(){
        System.out.println("ID Lagu : "+ idLagu);
        System.out.println("Judul   : "+ judul);
        System.out.println("Artis   : "+ artis);
    }    
    
}
