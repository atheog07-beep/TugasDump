
package com.sdl.collection.KRS;//nama package

public class MataKuliah {//inisialisasi class MataKuliah
    private String kode;//attribut kode
    private String namaMatkul;//attribut namaMatkul
    
    /**
     * constructor berparameter
     * @param kode
     * @param namaMatkul 
     */
    public MataKuliah(String kode, String namaMatkul) {
        this.kode = kode;
        this.namaMatkul = namaMatkul;
    }
    /**
     * getter kode
     * @return 
     */
    public String getKode() {
        return kode;
    }
    /**
     * setter kode
     * @param kode 
     */
    public void setKode(String kode) {
        this.kode = kode;
    }
    /**
     * getter namaMatkul
     * @return 
     */
    public String getNamaMatkul() {
        return namaMatkul;
    }
    /**
     * setter namaMatkul
     * @param namaMatkul 
     */
    public void setNamaMatkul(String namaMatkul) {
        this.namaMatkul = namaMatkul;
    }
}//tutup kurung kurawal class MataKuliah
