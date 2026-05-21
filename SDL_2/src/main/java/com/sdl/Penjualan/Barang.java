 package com.sdl.Penjualan;//nmaa package

public class Barang {//inisialisasi class Barang
    private String kode;//attribut kode
    private String nama;//attribut nama
    private int hargaSatuan;//attribut hargaSatuam
    
    /**
     * constructor Barang
     * @param kode
     * @param nama
     * @param hargaSatuan 
     */
    public Barang(String kode, String nama, int hargaSatuan) {
        this.kode = kode;
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
    }
    
    /**
     * getter Kode
     * @return 
     */
    public String getKode() {
        return kode;
    }
    
    /**
     * setter Kode
     * @param kode 
     */
    public void setKode(String kode) {
        this.kode = kode;
    }
    
    /**
     * getter Nama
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
    /**
     * getter hargaSatuan
     * @return 
     */
    public int getHargaSatuan() {
        return hargaSatuan;
    }
    /**
     * setter hargaSatuan
     * @param hargaSatuan 
     */
    public void setHargaSatuan(int hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }
    
}//tutup kruung kurawal class Barang
