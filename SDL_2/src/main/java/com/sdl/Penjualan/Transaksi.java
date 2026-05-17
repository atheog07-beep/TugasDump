
package com.sdl.Penjualan;//nama package

public class Transaksi {//inisialisasi class Transaksi
    private String kode;//attribut kode
    private int jumlah;//attribut jumlah
    /**
     * constructor berparameter
     * @param kode
     * @param jumlah 
     */
    public Transaksi(String kode, int jumlah) {
        this.kode = kode;
        this.jumlah = jumlah;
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
     * getter jumlah
     * @return 
     */
    public int getJumlah() {
        return jumlah;
    }
    /**
     * setter jumlah
     * @param jumlah 
     */
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
}//tutup kurung kurawal class Transaksi
