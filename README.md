Proyek ini adalah aplikasi perpustakaan dan pemutar musik (MP3) sederhana berbasis CLI
menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

##Deskripsi
Aplikasi Sonify menerima input berupa pilihan menu untuk menampilkan semua lagu,
mencari lagu berdasarkan nama artis, atau memilih ID musik tertentu. Output yang
dihasilkan berupa informasi detail dari lagu tersebut (seperti judul, artis, album, kategori
genre musik hasil pemisahan kode ID, dan status rilis track), serta kemampuan untuk
memutar file audio MP3 secara otomatis menggunakan pemutar bawaan sistem operasi.

##Penjelasan Code
1. Class adalah template atau blueprint dari object. Pada kode ini, Lagu, LaguDetail,
MusikLibrary, dan MainSonify adalah contoh dari class.

    public class Lagu { ... }
    public class LaguDetail extends Lagu { ... }
    public class MusikLibrary { ... }
    public class MainSonify { ... }

2. Object adalah instance dari class. Pada kode ini, pembentukan objek array lagu atau
instansiasi library MusikLibrary library = new MusikLibrary(); di kelas Main adalah contoh
pembuatan object.

    MusikLibrary library = new MusikLibrary();
    LaguDetail laguTerpilih = library.cariLaguID(idPilih);

3. Atribut adalah variabel yang ada dalam class. Pada kode ini, idLagu, judul, artis, album,
dan pathFile adalah contoh atribut.

    protected String idLagu;
    protected String judul;
    protected String artis;
    private String album;
    private String pathFile;

4. Constructor adalah method yang pertama kali dijalankan pada saat pembuatan object
untuk inisialisasi awal. Pada kode ini, constructor ada di dalam class Lagu, LaguDetail, dan
MusikLibrary.

    // Constructor Superclass
    public Lagu(String idLagu, String judul, String artis) {
    this.idLagu = idLagu;
    this.judul = judul;
    this.artis = artis;
    }
    // Constructor Subclass dengan super()
    public LaguDetail(String idLagu, String judul, String artis, String album,
    String pathFile){
    super(idLagu, judul, artis);
    this.album = album;
    this.pathFile = pathFile;
    }

5. Mutator atau setter digunakan untuk mengubah nilai dari suatu atribut demi menjaga
fleksibilitas objek. Pada kode ini, setJudul dan setArtis adalah contoh method mutator
formalitas di kelas induk.


    public void setJudul(String judul) {
    this.judul = judul;
    }
    public void setArtis(String artis) {
    this.artis = artis;
    }

6. Accessor atau getter digunakan untuk mengambil nilai dari suatu atribut yang di-
protect/private. Pada kode ini, getIdLagu(), getJudul(), getArtis(), getAlbum(), dan
getPathFile() adalah contoh method accessor.


    public String getIdLagu() {
    return idLagu;
    }
    public String getJudul() {
    return judul;
    }

7. Encapsulation adalah konsep menyembunyikan data dengan membuat atribut menjadi
private atau protected dan hanya bisa diakses aman melalui method getter/setter.


    private String album;
    private String pathFile;
    protected String idLagu;

8. Inheritance adalah konsep di mana sebuah class anak (subclass) bisa mewarisi property
dan method dari class induk (superclass). Pada kode ini, LaguDetail mewarisi atribut kelas
Lagu dengan menggunakan sintaks extends.

    public class LaguDetail extends Lagu {
    ...
    }


9. Polymorphism (Overriding) adalah konsep di mana method di class anak memodifikasi
atau menimpa perilaku method yang bernama sama di class induk. Di kode ini, method
tampilkanInfo() pada LaguDetail melakukan override terhadap method tampilkanInfo()
milik class Lagu.


    @Override
    public void tampilkanInfo(){
    System.out.println("===========================================");
    System.out.println(" DETAIL MUSIK ");
    System.out.println("===========================================");
    ...
    }


10. Seleksi adalah statement kontrol kondisi untuk mengambil keputusan. Pada kode ini,
digunakan seleksi switch-case untuk memfilter rumpun kode ID artis di method
kategoriArtis() dan seleksi if-else pada method statusRilis() serta menu utama.

// Seleksi Switch Case
switch (kodeArtis.toUpperCase()){
  case "PRTR": 
    return "Electronic / Synth-Pop (Porter Robinson);
  case "VLLY": 
    return "Accoustic Cover (Yorushika);
  ...
  }
  // Seleksi If Else
  if (kodeStatus.equalsIgnoreCase("A")){
    return "Official Album Track";
  } else if (kodeStatus.equalsIgnoreCase("S")){
    return "Single / Cover";
  }


11. Perulangan digunakan untuk mengeksekusi blok kode secara berulang. Di dalam kode
ini menggunakan loop while untuk menjaga aplikasi menu tetap berjalan, serta loop for
untuk menjelajahi daftar isi lagu atau mencari nama artis di dalam array library.

  for(int i = 0; i < playlist.length; i++){
  if (playlist[i] != null){
  ...
    }
  }

12. Input Output Sederhana digunakan untuk interaksi data dengan user. Digunakan
objek Scanner untuk memproses ketikan input pilihan user dan perintah System.out.printf
atau println untuk merapikan tabel cetakan manifest lagu ke terminal.

  Scanner input = new Scanner(System.in);
  String pilihan = input.nextLine();
  System.out.printf("%-9s | %-20s | %-15s\n", playlist[i].getIdLagu(), ...);

13. Array adalah struktur data terstruktur linier untuk menampung sekumpulan objek
sejenis. Di sini diwujudkan dalam instansiasi kapasitas data lagu sebanyak 14 slot di dalam
kelas MusikLibrary.

  private LaguDetail[] playlist;
  playlist = new LaguDetail[14];

14. Error Handling digunakan untuk mengantisipasi dan menangani crash/interupsi
runtime sistem agar program tidak mati mendadak. Digunakan blok try-catch bertipe
IOException saat mencoba memanggil modul eksternal OS.

    try {
    File fileMusik = new File(";src/Musik/" + lokasiFile);
    if(fileMusik.exists()){
    Desktop.getDesktop().open(fileMusik);
    }
    } catch (IOException e) {
    System.out.println("Terjadi kesalahan sistem - ERROR " +
    e.getMessage());
    }

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Ahmad Aldy Noor Fadhillah
NPM : 2410010305
