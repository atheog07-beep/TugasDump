
package com.sdl.Penjualan;//nama package

public class BarangNode {//inisialisasi class BarangNode
    private Barang data;//attribut data
    private BarangNode next;//attribut next
    
    public BarangNode() {//constructor default
    }//tutup kurung constructor
    /**
     * constructor berparameter
     * @param data
     * @param next 
     */
    public BarangNode(Barang data, BarangNode next) {
        this.data = data;
        this.next = next;
    }
    /**
     * getter data
     * @return 
     */
    public Barang getData() {
        return data;
    }
    /**
     * setter data
     * @param data 
     */
    public void setData(Barang data) {
        this.data = data;
    }
    /**
     * getter next
     * @return 
     */
    public BarangNode getNext() {
        return next;
    }
    /**
     * setter next
     * @param next 
     */
    public void setNext(BarangNode next) {
        this.next = next;
    }
}//tutup kurung kurawal class BarangNode
