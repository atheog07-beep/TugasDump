/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.Penjualan.KRS;

/**
 *
 * @author ath07
 */
public class KRS {
    private int noSiswa;
    private String idMatkul;

    public KRS(int noSiswa, String idMatkul) {
        this.noSiswa = noSiswa;
        this.idMatkul = idMatkul;
    }

    public int getNoSiswa() {
        return noSiswa;
    }

    public void setNoSiswa(int noSiswa) {
        this.noSiswa = noSiswa;
    }

    public String getIdMatkul() {
        return idMatkul;
    }

    public void setIdMatkul(String idMatkul) {
        this.idMatkul = idMatkul;
    }
    
}
