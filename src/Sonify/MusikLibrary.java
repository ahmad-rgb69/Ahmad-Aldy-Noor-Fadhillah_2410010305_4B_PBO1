package Sonify;


public class MusikLibrary {
    private LaguDetail[] playlist;
    boolean ditemukan = false;
    
    
    public MusikLibrary(){
        playlist = new LaguDetail[14];
        //porter robinson
        playlist[0] = new LaguDetail("PRTR-01A", "Divinity", "Porter Robinson", "world", "Porter Robinson/world/Divinity.mp3");
        playlist[1] = new LaguDetail("PRTR-02A", "Fellow Feeling", "Porter Robinson", "world", "Porter Robinson/world/Fellow Feeling.mp3");
        playlist[2] = new LaguDetail("PRTR-03A", "Flicker", "Porter Robinson", "world", "Porter Robinson/world/Flicker.mp3");
        playlist[3] = new LaguDetail("PRTR-04A", "Fresh Static Snow", "Porter Robinson", "world", "Porter Robinson/world/Fresh Static Snow.mp3");
        playlist[4] = new LaguDetail("PRTR-05A", "Goodbye To A World", "Porter Robinson", "world", "Porter Robinson/world/Goodbye To A World.mp3");
        playlist[5] = new LaguDetail("PRTR-06A", "Hear The Bells", "Porter Robinson", "world", "Porter Robinson/world/Hear The Bells.mp3");
        playlist[6] = new LaguDetail("PRTR-07A", "Sad Machine", "Porter Robinson", "world", "Porter Robinson/world/Sad Machine.mp3");
        playlist[7] = new LaguDetail("PRTR-08A", "Sea Of Voices", "Porter Robinson", "world", "Porter Robinson/world/Sea Of Voices.mp3");
        playlist[8] = new LaguDetail("PRTR-09A", "Years Of War", "Porter Robinson", "world", "Porter Robinson/world/Years Of War.mp3");
       //vally.exe
        playlist[9] = new LaguDetail("VLLY-01S", "Hopes, Dreams, Wings", "Vally.exe", "Hopes, Dreams, Wings", "vally/Hopes, Dreams, Wings.mp3");
        playlist[10] = new LaguDetail("VLLY-02S", "oyasumination", "Vally.exe", "Single - Cover", "vally/oyasumination.mp3");
        playlist[11] = new LaguDetail("VLLY-03S", "Signal", "Vally.exe", "Single - Cover", "vally/Signal.mp3");
        playlist[12] = new LaguDetail("VLLy-04S", "Simple Folds", "Vally.exe", "Cover - Single", "vally/Simple Folds.mp3");
        playlist[13] = new LaguDetail("VLLy-04S", "taste the rain", "Vally.exe", "Cover - Single", "vally/taste the rain.mp3");
  
    }
    
    public void tampilkanSemuaLagu(){
        System.out.println("====================================================");
        System.out.println("ID         |   Judul              |   Artis       ");
        System.out.println("====================================================");
        
        for(int i = 0; i < playlist.length; i++){
            if (playlist[i] != null){
                System.out.printf("%-9s | %-20s | %-15s\n",
                    playlist[i].getIdLagu(),
                    playlist[i].getJudul(),
                    playlist[i].getArtis());
            }
        }
        System.out.println("====================================================");
    }
    
    public LaguDetail cariLaguID(String idCari){
        for (int i = 0; i < playlist.length; i++){
            if (playlist[i] !=null && playlist[i].getIdLagu().equalsIgnoreCase(idCari)){
                System.out.println("Lagu Ditemukan!");
                return playlist[i];
                
            }
        }
        System.out.println("Lagu Tidak Ditemukan !!");
        return null;
    }
    
    public void cariLaguArtis(String artisCari){
        
        System.out.println("\n Hasil Pencarian Artis: "+artisCari);
        for(int i=0; i<playlist.length; i++){
            if(playlist[i] !=null && playlist[i].getArtis().toLowerCase().contains(artisCari.toLowerCase())){
                System.out.println("- [" + playlist[i].getIdLagu() + "]" + playlist[i].getJudul());
                ditemukan = true;
            }
        }
        if (!ditemukan){
            System.out.println("Tidak ada lagu yang dapat ditemukan...");
        }
    }
}
