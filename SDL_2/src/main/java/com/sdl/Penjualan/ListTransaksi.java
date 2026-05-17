
package com.sdl.Penjualan;//nama package

public class ListTransaksi {//inisialisasi class ListTransaksi
    private TransaksiNode first;//attribut first
    private TransaksiNode last;//attribut last
    private ListBarang listBarang;//attribut listBarang
    /**
     * constructor 
     */
    public ListTransaksi() {
        this.listBarang = new ListBarang(); 
    }
    
    /**
     * getter first
     * @return 
     */
    public TransaksiNode getFirst() {
        return first;
    }
    /**
     * setter first
     * @param first 
     */
    public void setFirst(TransaksiNode first) {
        this.first = first;
    }
    /**
     * getter last
     * @return 
     */
    public TransaksiNode getLast() {
        return last;
    }
    /**
     * setter last
     * @param last 
     */
    public void setLast(TransaksiNode last) {
        this.last = last;
    }
    /**
     * getter listBarang
     * @return 
     */
    public ListBarang getListBarang() {
        return listBarang;
    }
    /**
     * setter listBarang
     * @param listBarang 
     */
    public void setListBarang(ListBarang listBarang) {
        this.listBarang = listBarang;
    }
    /**
     * method untuk menambah node
     * @param node 
     */
    public void add(TransaksiNode node) {
          if (isEmpty()) {
            first = node;
            last = node;
        } else {
            node.setNext(first);
            first = node;
        }
    }
    /**
     * method untuk menghapus node
     * @return 
     */
    public TransaksiNode delete() {
         if (!isEmpty()) {
            if (first == last) {
                TransaksiNode node = first;
                first = null;
                last = null;
                return node;
            } else {
                TransaksiNode node = first;
                first = first.getNext();
                return node;
            }
        }
        return null;
    }
    /**
     * method isEmpty untuk mengecek apakah list kosong
     * @return 
     */
    public boolean isEmpty()  {
         if ((this.first == null) && (this.last == null))
            return true;
        else
            return false;
    }
    /**
     * method untuk menghitung total transaksi
     * jika kode transaksi = kode barang
     * hitung total
     * @return 
     */
    public int getTotalTransaksi() {
        int total = 0;
        TransaksiNode transaksi = first;
        while (transaksi != null) {
            BarangNode temp = listBarang.getFirst();
            while(temp !=null) {
                if(temp.getData().getKode().equals(transaksi.getData().getKode())) {
                total += temp.getData().getHargaSatuan() * transaksi.getData().getJumlah();
                break;
                }
                temp = temp.getNext();
            }
            transaksi = transaksi.getNext();
            
        }
        return total;
    }
}//tutup kurung kurawal class ListTransaksi

