
package com.sdl.ujian;//nama package

public class TugasNode {//inisialisasi class TugasNode
    private Tugas data;//attribut data bertipe Tugas
    private TugasNode next;//attribut next bertipe TugasNode
    /**
     * constructor berparameter data
     * @param data 
     */
    public TugasNode(Tugas data) {
    this.data = data;
    this.next = null;
    
    }
    /**
     * constructor berparameter data, next
     * @param data
     * @param next 
     */
    public TugasNode(Tugas data, TugasNode next) {
        this.data = data;
        this.next = next;
    }
    /**
     * getter data
     * @return 
     */
    public Tugas getData() {
        return data;
    }
    /**
     * setter data
     * @param data 
     */
    public void setData(Tugas data) {
        this.data = data;
    }
    /**
     * getter next
     * @return 
     */
    public TugasNode getNext() {
        return next;
    }
    /**
     * setter next
     * @param next 
     */
    public void setNext(TugasNode next) {
        this.next = next;
    }
    
}//tutup kurung kurawal class TugasNode
