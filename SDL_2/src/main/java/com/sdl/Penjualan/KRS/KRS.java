/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.Penjualan.KRS;//nama package


public class KRS {//inisialisasi class KRS
    private int noSiswa;//attribut noSiswa bertipe int
    private String idMatkul;//attribut idMatkul bertipe String
    
    /**
     * constructor berparameter noSiswa, idMatkul
     * @param noSiswa
     * @param idMatkul 
     */
    public KRS(int noSiswa, String idMatkul) {
        this.noSiswa = noSiswa;
        this.idMatkul = idMatkul;
    }
    /**
     * getter noSiswa
     * @return 
     */
    public int getNoSiswa() {
        return noSiswa;
    }
    /**
     * setter noSiswa
     * @param noSiswa 
     */
    public void setNoSiswa(int noSiswa) {
        this.noSiswa = noSiswa;
    }
    /**
     * getteridMatkul
     * @return 
     */
    public String getIdMatkul() {
        return idMatkul;
    }
    /**
     * setter idMatkul
     * @param idMatkul 
     */
    public void setIdMatkul(String idMatkul) {
        this.idMatkul = idMatkul;
    }
    /**
    * tostring untuk output
    */
    @Override
    public String toString() {
        return noSiswa + ":" + idMatkul;
    }

    
}//tutup kurung kurawal class
