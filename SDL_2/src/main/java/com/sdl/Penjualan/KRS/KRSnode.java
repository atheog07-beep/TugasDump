/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.Penjualan.KRS;//nama package

/**
 *
 * @author ath07
 */
public class KRSnode<T> {//inisialisasi class generic KRSnode
      private T data;//attribut data bertipe T
    private KRSnode<T> next;//attribut next bertipe GenericNode            

    public KRSnode(T item) {//constructor berparameter
        this.data = item;
    }
    /**
     * method getter next
     * @return 
     */
     public KRSnode<T> getNext() {
        return next;
    }

    /**
     * @param next the next to set
     */
    public void setNext(KRSnode<T> next) {
        this.next = next;
    }
    /**
     * getter data
     * @return 
     */
    public T getData() {
        return data;
    }
}//tutup kurung kurawal class
