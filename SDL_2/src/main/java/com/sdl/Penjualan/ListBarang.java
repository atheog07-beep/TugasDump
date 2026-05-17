
package com.sdl.Penjualan;//nama package

public class ListBarang {//inisialisasi class ListBarang
    private BarangNode first;//attribut first
    private BarangNode last;//attribut last

    public ListBarang() {//constructor default
    }//tutup kurung kurawal constructor
    
    /**
     * constructor berparameter
     * @param first
     * @param last 
     */
    public ListBarang(BarangNode first, BarangNode last) {
        this.first = first;
        this.last = last;
    }
    /**
     * getter first
     * @return 
     */
    public BarangNode getFirst() {
        return first;
    }
    /**
     * setter first
     * @param first 
     */
    public void setFirst(BarangNode first) {
        this.first = first;
    }
    /**
     * getter last
     * @return 
     */
    public BarangNode getLast() {
        return last;
    }
    /**
     * setter last
     * @param last 
     */
    public void setLast(BarangNode last) {
        this.last = last;
    }
    /**
     * method untuk menambah node
     * @param node 
     */
    public void add(BarangNode node) {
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
    public BarangNode delete() {
        if (!isEmpty()) {
            if (first == last) {
                BarangNode node = first;
                first = null;
                last = null;
                return node;
            } else {
                BarangNode node = first;
                first = first.getNext();
                return node;
            }
        }
        return null;
    }
    /**\
     * method isEmpty untuk mengecek apakah list empty atau tidak
     * @return 
     */
    public boolean isEmpty() {
         if ((this.first == null) && (this.last == null))
            return true;
        else
            return false;
    }
    /**
     * method untuk mencetak tabel barang
     */
    public void cetakData() {
        System.out.println("===================== Tabel Barang =====================");
        System.out.printf("%-12s %-20s %s%n", "Kode Barang", "Nama Barang", "Harga Satuan");
        System.out.println("--------------------------------------------------");
        BarangNode temp = first;
        while (temp != null) {
            System.out.printf("%-12s %-20s %d%n",
                temp.getData().getKode(),
                temp.getData().getNama(),
                temp.getData().getHargaSatuan());
            temp = temp.getNext();
        }
        System.out.println();
    }

}//tutup kurung kurawal class ListBarang
