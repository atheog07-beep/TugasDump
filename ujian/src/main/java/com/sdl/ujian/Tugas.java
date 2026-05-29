/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.sdl.ujian;

/**
 *
 * @author puspa
 */
public class Tugas {
    private int noAntian;
    private String kodePetugas;
    private int status;
    
    public Tugas(int noAntian, int status) {
        this.noAntian = noAntian;
        this.status = status;
    }

    public int getNoAntian() {
        return noAntian;
    }

    public void setNoAntian(int noAntian) {
        this.noAntian = noAntian;
    }

    public String getKodePetugas() {
        return kodePetugas;
    }

    public void setKodePetugas(String kodePetugas) {
        this.kodePetugas = kodePetugas;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
    
    
}
