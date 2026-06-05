
package com.sdl.collection.KRS;//nama package

public class RencanaStudi {//inisialisasi class RencanaStudi
    private Mahasiswa idSiswa;//attribut idSiswa
    private MataKuliah idMatkul;//attribut idMatkul
    /**
     * constructor berparameter
     * @param idSiswa
     * @param idMatkul 
     */
    public RencanaStudi(Mahasiswa idSiswa, MataKuliah idMatkul) {
        this.idSiswa = idSiswa;
        this.idMatkul = idMatkul;
    }
    /**
     * getter idSiswa
     * @return 
     */
    public Mahasiswa getIdSiswa() {
        return idSiswa;
    }
    /**
     * setter idSiswa
     * @param idSiswa 
     */
    public void setIdSiswa(Mahasiswa idSiswa) {
        this.idSiswa = idSiswa;
    }
    /**
     * getter idMatkul
     * @return 
     */
    public MataKuliah getIdMatkul() {
        return idMatkul;
    }
    /**
     * setter idMatkul
     * @param idMatkul 
     */
    public void setIdMatkul(MataKuliah idMatkul) {
        this.idMatkul = idMatkul;
    }
}//tutup kurung kurawal class RencanaStudi
