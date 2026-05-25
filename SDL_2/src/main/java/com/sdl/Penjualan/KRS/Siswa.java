/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.Penjualan.KRS;

/**
 *
 * @author ath07
 */
public class Siswa {
      private int nomor;//attribut nomor bertipe int
    private String nama;//attribut nama bertipe String

    public Siswa() {//constructor kosong
    }
    /**
     * constructor berparameter nomor & nama
     * @param nomor
     * @param nama 
     */
    public Siswa(int nomor, String nama) {
        this.nomor = nomor;
        this.nama = nama;
    }

    /**
     * @return the nomor
     */
    public int getNomor() {
        return nomor;
    }

    /**
     * @param nomor the nomor to set
     */
    public void setNomor(int nomor) {
        this.nomor = nomor;
    }

    /**
     * @return the nama
     */
    public String getNama() {
        return nama;
    }

    /**
     * @param nama the nama to set
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "nomor=" + nomor + ", nama=" + nama;
    }
    
}
