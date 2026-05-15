
package com.sdl.list;//nama package
import com.sdl.latihan.MyItem;//import class MyItem


public class ListNode {//inisialisasi class ListNode
    private MyItem data;//attribut data bertipe MyItem
    private ListNode next;//attribut next bertipe ListNode

    /**
     * Konstruktor
     */
    public ListNode() {
    }

    /**
     * Konstruktor
     * @param data
     * @param next 
     */
    public ListNode(MyItem data, ListNode next) {
       
        this.data = data;
        this.next = next;
    }

    /**
     * Konstruktor
     * @param item
     * @param numbers 
     */
    public ListNode(String item, int numbers){
        this.data = new MyItem();
        this.data.setItem(item);
        this.data.setNumbers(numbers);
        this.next=null;
    }
    /**
     * @return the data
     */
    public MyItem getData() {
        return data;
    }

    /**
     * @param data the data to set
     */
    public void setData(MyItem data) {
        this.data = data;
    }

    /**
     * @return the next
     */
    public ListNode getNext() {
        return next;
    }

    /**
     * @param next the next to set
     */
    public void setNext(ListNode next) {
        this.next = next;
    }
    
}//tutup kurung kurawal class ListNode
