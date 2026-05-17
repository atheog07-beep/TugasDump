
package com.sdl.Penjualan;//nama package
public class TransaksiNode {//inisialisasi class TransaksiNode
    private Transaksi data;//attribut data
    private TransaksiNode next;//attribut nexr
    /**
     * constructor berparameter
     * @param data
     * @param next 
     */
    public TransaksiNode(Transaksi data, TransaksiNode next) {
        this.data = data;
        this.next = next;
    }
    /**
     * getter data
     * @return 
     */
    public Transaksi getData() {
        return data;
    }
    /**
     * setter data
     * @param data 
     */
    public void setData(Transaksi data) {
        this.data = data;
    }
    /**
     * getter next
     * @return 
     */
    public TransaksiNode getNext() {
        return next;
    }
    /**
     * setter next
     * @param next 
     */
    public void setNext(TransaksiNode next) {
        this.next = next;
    }
}//tutup kurung kurawal class TransaksiNode
