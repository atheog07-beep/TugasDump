
package com.sdl.Penjualan.KRS;//nama package

public class MataKuliah {//inisialisasi class MataKuliah
    private String ID;//attribut ID beripe String
    private String nama;//attribut nama bertipe String
    
    /**
     * constrcutor berparameter ID, nama
     * @param ID
     * @param nama 
     */
    public MataKuliah(String ID, String nama) {
        this.ID = ID;
        this.nama = nama;
    }
    /**
     * getter ID
     * @return 
     */
    public String getID() {
        return ID;
    }
    /**
     * setter ID
     * @param ID 
     */
    public void setID(String ID) {
        this.ID = ID;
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
    
    
}
