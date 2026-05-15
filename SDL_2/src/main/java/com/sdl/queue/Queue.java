
package com.sdl.queue;//nama package

import com.sdl.list.List;//import class list
import com.sdl.list.ListNode;//import class ListNode

/**
 *
 * @author user
 */
public class Queue {//inisialisasi class Queue
    private List antrian;

    /**
     * Konstruktor
     */
    public Queue() {
        this.antrian = new List();
    }

    /**
     * Konstruktor
     * @param antrian 
     */
    public Queue(List antrian) {
        this.antrian = antrian;
    }
    
    /**
     * Fungsi menambah antrian
     * @param node 
     */
    public void enqueue(ListNode node){
        antrian.addLast(node);
    }
    
    /**
     * Fungsi untuk mengeluarkan antrian
     * @return 
     */
    public ListNode dequeue(){
        return antrian.deleteFirst();
    }
    
    /**
     * Fungsi untuk memeriksa antrian kosong
     * @return 
     */
    public boolean isEmpty(){
        return antrian.isEmpty();
    }
    
    /**
     * Fungsi untuk menghitung jumlah node
     * @return 
     */
    public int getSize(){
        return antrian.getSize();
    }
    
    /**
     * Fungsi penghitung jumlah atribut numbers
     * @return 
     */
    public int getSumOfTotalNumbers(){
        return antrian.getSumOfTotalNumbers();
    }
}//tutup kurung kurawal class Queue
