
package com.sdl.ujian;//nama package

public class Tugas {//inisialisasi class Tugas
    private int noAntian;//attribut noAntrian bertipe int
    private String kodePetugas;//attribut kodePetugas bertipe String
    private int status;//attribut status bertipe integer
    /**
     * constructor berparameter noAntian, status
     * @param noAntian
     * @param status 
     */
    public Tugas(int noAntian, int status) {
        this.noAntian = noAntian;
        this.status = status;
    }
    /**
     * getter noAntian
     * @return 
     */
    public int getNoAntian() {
        return noAntian;
    }
    /**
     * setter noAntian
     * @param noAntian 
     */
    public void setNoAntian(int noAntian) {
        this.noAntian = noAntian;
    }
    /**
     * getter kodePetugas
     * @return 
     */
    public String getKodePetugas() {
        return kodePetugas;
    }
    /**
     * setter kodePetugas
     * @param kodePetugas 
     */
    public void setKodePetugas(String kodePetugas) {
        this.kodePetugas = kodePetugas;
    }
    /**
     * getter status
     * @return 
     */
    public int getStatus() {
        return status;
    }
    /**
     * setter status
     * @param status 
     */
    public void setStatus(int status) {
        this.status = status;
    }
    
}//tutup kurung kurawal class Tugas
