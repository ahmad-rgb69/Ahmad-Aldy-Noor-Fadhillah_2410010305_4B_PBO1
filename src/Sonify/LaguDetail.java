package Sonify;


public class LaguDetail extends Lagu {
    private String album;
    private String pathFile;
    
    public LaguDetail(String idLagu, String judul, String artis, String album, String pathFile){
        super(idLagu, judul, artis);
        this.album = album;
        this.pathFile = pathFile;
    }

    public String getAlbum() {
        return album;
    }

    public String getPathFile() {
        return pathFile;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public void setPathFile(String pathFile) {
        this.pathFile = pathFile;
    }
    
    
    
    
    public String kategoriArtis(){
        String kodeArtis = idLagu.substring(0, 4);
        
        switch (kodeArtis.toUpperCase()){
            case "PRTR":
                return "Electronic / Synth-Pop (Porter Robinson)";
            case "YRSK" :
                return "J-Pop / J-Rock (Yorushika)";
            case "MIKU" :
                return "Vocaloid (Hatsune Miku)";
            case "VLLY" :
                return "Acoustic Cover (Vally.Exe)";
            default :
                return "Unknown Genre (Unknows Artist)";
        }
    }
    
    public String statusRilis(){
        String kodeStatus = idLagu.substring(7,8);
        
        if (kodeStatus.equalsIgnoreCase("A")){
            return "Official Album Track";
        } else if (kodeStatus.equalsIgnoreCase("S")){
            return "Single / Cover";
        } else {
            return "Kategori Tidak Diketahui";
        }
    }
    
    
    @Override
    public void tampilkanInfo(){
        System.out.println("===========================================");
        System.out.println("              DETAIL MUSIK                 ");
        System.out.println("===========================================");
        System.out.println("ID Lagu         : "+ idLagu);
        System.out.println("Judul Lagu      : "+judul);
        System.out.println("Artis           : "+artis);
        System.out.println("Nama Album      : "+album);
        System.out.println("Kategori Musik  : "+kategoriArtis());
        System.out.println("Status Rilis    : "+statusRilis());
        System.out.println("===========================================");
    }
}
