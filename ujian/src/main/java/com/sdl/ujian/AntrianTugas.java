
package com.sdl.ujian;//nama package

public class AntrianTugas {//inisialisasi class AntrianTugas
    private TugasNode first;//attribut first bertipe TugasNode
    private TugasNode last;//attribut last bertipe TugasNode
    private int noAntrianTerakhir;//attribut noAntianTerakhir bertipe int
    /**
     * constructor default
     */
    public AntrianTugas() {
        first = null;
        last = null;
        noAntrianTerakhir = 0;
    }
    /**
     * constructor berparameter first, last, noAntrianAkhir
     * @param first
     * @param last
     * @param noAntrianAkhir 
     */
    public AntrianTugas(TugasNode first, TugasNode last, int noAntrianAkhir) {
        this.first = first;
        this.last = last;
        this.noAntrianTerakhir = noAntrianAkhir;
    }
    /**
     * getter first
     * @return 
     */
    public TugasNode getFirst() {
        return first;
    }
    /**
     * setter first
     * @param first 
     */
    public void setFirst(TugasNode first) {
        this.first = first;
    }
    /**
     * getter last
     * @return 
     */
    public TugasNode getLast() {
        return last;
    }
    /**
     * setter last
     * @param last 
     */
    public void setLast(TugasNode last) {
        this.last = last;
    }
    /**
     * setter noAntrianAkhir
     * @param noAntrianAkhir 
     */
    public void setNoAntrianAkhir(int noAntrianAkhir) {
        this.noAntrianTerakhir = noAntrianAkhir;
    }
    /**
     * method addLast untuk menambah node di akhir list
     * @param tugas 
     */        
    public void addLast(TugasNode tugas) {
       if (isEmpty()){
            first = tugas;
            last = tugas;
        } else{
            last.setNext(tugas);
            last = tugas;
        }
    }
    /**
     * method untuk membuat antrian baru
     */
    public void buatAntrianBaru() {
        noAntrianTerakhir++;                             
        Tugas tgs  = new Tugas(noAntrianTerakhir, 0);
        TugasNode node = new TugasNode(tgs);
 
        if (first == null) {                             
            first = node;
            last  = node;
        } else {
            last.setNext(node);
            last = node;
        }   
    }
    /**
     * method untuk meng-update status tugas
     * @param noAntrian
     * @param kodePetugas
     * @param statusBaru 
     */
    public void updateStatusTugas(int noAntrian, String kodePetugas, int statusBaru) {
        TugasNode temp = first;
        while (temp != null) {
            Tugas tgs = temp.getData();
            if(tgs.getNoAntian() == noAntrian) {
                tgs.setKodePetugas(kodePetugas);
                tgs.setStatus(statusBaru);
                
            }
            temp = temp.getNext();
        }
    }
    /**
     * method untuk mencari antrian
     * @return 
     */
    public AntrianTugas cariAntrian() {
        AntrianTugas hasil = new AntrianTugas();
        TugasNode bantu = first;
        while(bantu!= null) {
            
            Tugas tgs = bantu.getData();
            if (tgs.getStatus() == 0) {
                Tugas copy = new Tugas(tgs.getNoAntian(), tgs.getStatus());
                copy.setKodePetugas(tgs.getKodePetugas());
                TugasNode hehe = new TugasNode(copy);
                hasil.addLast(hehe);
            }
            bantu = bantu.getNext();
        }
        return hasil;
    }
    /**
     * getter noAntrianTerakhir
     * @return 
     */
    public int getNoAntrianTerakhir() {
        if (last == null) {
            return 0;
        } else {
            return last.getData().getNoAntian();
        }
        
    }
    /**
     * helper cek apakah list kosong
     * @return 
     */
    public boolean isEmpty() {
        if ((this.first == null) && (this.last == null))
            return true;
        else
            return false;
    }
}//tutup kurung kurawal class AntrianTugas





