package Sonify;

import java.util.Scanner;
import java.io.File;
import java.awt.Desktop;
import java.io.IOException;

public class MainSonify {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MusikLibrary library = new MusikLibrary();
        boolean isRunning = true;
        
        while(isRunning){
            System.out.println("\n==============================================");
            System.out.println("                WELCOME TO SONIFY               ");
            System.out.println("================================================");
            System.out.println("1. Tampilkan Semua & Pilih Musik");
            System.out.println("2. Cari Musik");
            System.out.println("3. Keluar");
            System.out.println("================================================");
            System.out.print("Pilih menu (1-3): ");
            
            String pilihan = input.nextLine();
            
            switch (pilihan){
                case "1":
                    library.tampilkanSemuaLagu();
                    System.out.print("Masukkan ID Musik yang ingin di putar: ");
                    String idPilih = input.nextLine();
                    
                    LaguDetail laguTerpilih = library.cariLaguID(idPilih);
                    
                    if (laguTerpilih !=null){
                        laguTerpilih.tampilkanInfo();
                        System.out.print("Putar lagu ini? (Y/N): ");
                        String konfirmasi = input.nextLine();
                        
                        if (konfirmasi.equalsIgnoreCase("Y")){
                            putarMusik(laguTerpilih.getPathFile());
                        }
                    }else {
                        System.out.println("ERROR : ID lagu tidak ditemukan !!!");
                    }
                    break;
                 
                case"2":
                    System.out.println("Masukkan nama artis : ");
                    String artisCari = input.nextLine();
                    library.cariLaguArtis(artisCari);
                    break;
                    
                    
                case"3":
                    System.out.println("Terima kasih telah menggunakan Sonify. Goodbye!");
                    isRunning = false;
                    break;
                    
                default:
                    System.out.println("Pilihan tidakk valid. Silahkan pilih 1,2, atau 3");
            }   
        }
        input.close();
    }
    public static void putarMusik(String lokasiFile){
        try{
            File fileMusik = new File("src/Musik/"+lokasiFile);
            
            if(fileMusik.exists()){
                System.out.println("Sedang memutar musik...");
                Desktop.getDesktop().open(fileMusik);
            } else {
                System.out.println("ERROR : File MP3 tidak ditemukan di jalur: "+fileMusik.getAbsolutePath());
            }
        }catch (IOException e ){
            System.out.println("Terjadi kesalahan sistem - ERROR "+e.getMessage());
        }
    }
}
