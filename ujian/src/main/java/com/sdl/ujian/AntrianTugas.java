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
public class AntrianTugas {
    private TugasNode first;
    private TugasNode last;
    private int noAntrianTerakhir;

    public AntrianTugas() {
        first = null;
        last = null;
        noAntrianTerakhir = 0;
    }
    
    public AntrianTugas(TugasNode first, TugasNode last, int noAntrianAkhir) {
        this.first = first;
        this.last = last;
        this.noAntrianTerakhir = noAntrianAkhir;
    }

    public TugasNode getFirst() {
        return first;
    }

    public void setFirst(TugasNode first) {
        this.first = first;
    }

    public TugasNode getLast() {
        return last;
    }

    public void setLast(TugasNode last) {
        this.last = last;
    }

    

    public void setNoAntrianAkhir(int noAntrianAkhir) {
        this.noAntrianTerakhir = noAntrianAkhir;
    }
            
    public void addLast(TugasNode tugas) {
       if (isEmpty()){
            first = tugas;
            last = tugas;
        } else{
            last.setNext(tugas);
            last = tugas;
        }
    }
    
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

    public int getNoAntrianTerakhir() {
        if (last == null) {
            return 0;
        } else {
            return last.getData().getNoAntian();
        }
        
    }
    
    public boolean isEmpty() {
        if ((this.first == null) && (this.last == null))
            return true;
        else
            return false;
    }
}





