
package com.sdl.collection.KRS;//nama package

public class Mahasiswa {//inisialisasi class Mahasiswa
    private String nim;//attribut nim
    private String nama;//attribut nama

    /**
     * constrctor berparameter
     * @param nim
     * @param nama 
     */
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }
    /**
     * getter nim
     * @return 
     */
    public String getNim() {
        return nim;
    }
    
    /*8
    setter nim
    */
    public void setNim(String nim) {
        this.nim = nim;
    }
    /**
     * getter nama
     * @return 
     */
    public String getNama() {
        return nama;
    }
    /**
     * setter nama
     * @param nama 
     */
    public void setNama(String nama) {
        this.nama = nama;
    }
}//tutup kurung kurawal class Mahasiswa
