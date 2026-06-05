
package com.sdl.collection;//nama package
import java.util.LinkedList;//import library linked list
import java.util.ListIterator;//import library list iterator
import java.util.ArrayList;//import library arraylist
import com.sdl.latihan.MyItem;//import class MyItem

public class MyFirstCollection {//inisialisasi class MyFirstCollection
    public static void main(String[] args) {//titik awal atau entry program
        
        System.out.println("LinkedList");
        LinkedList<String> myList = new LinkedList();//buat linked list baru
        //tambah data
        String test1 = "Puspa";
        String test2 = "Adi";
        //tambah ke linked list
        myList.add(test1);
        myList.add(test2);
        //buat iterator
        ListIterator iterator =  myList.listIterator();
        //cetak isi iterator
        while(iterator.hasNext()) {
            System.out.println("text = " + iterator.next());
        }
        
        System.out.println("");
        System.out.println("ArrayList");
        //buat arraylist
        ArrayList list = new ArrayList();
        //tambah ke arraylist
        list.add(test1);
        list.add(test2);
        //cetak array arraylist
        for (int i = 0; i < list.size(); i++) {
            System.out.println("text = " + list.get(i));
        }
        System.out.println("");
        System.out.println("ArrayList MyItem");
        //buat arraylist
        ArrayList list1 = new ArrayList();
        //buat objek myItem
        MyItem item1 = new MyItem("Puspa", 1);
        MyItem item2 = new MyItem("Adi", 2);
        //tambah item ke arraylist
        list1.add(item1);
        list1.add(item2);
        //cetak arraylist
        for (int i = 0; i < list1.size(); i++) {
            System.out.println("text = " + list1.get(i).toString());
        }
        
        System.out.println("");
        System.out.println("ArrayList generic MyItem");
        //tambah ke arraylist
        ArrayList<MyItem> list2 = new ArrayList();
        //buat objek myItem
        MyItem item10 = new MyItem("Puspa", 1);
        MyItem item20 = new MyItem("Adi", 2);
        //tambah item ke arraylist
        list2.add(item1);
        list2.add(item2);
        //cetak arraylist
        for (int i = 0; i < list2.size(); i++) {
            System.out.println("text = " + list2.get(i).toString());
        }
        
        System.out.println("Latihan");
        /**
         * Latihannnn
         */
        System.out.println("");
        System.out.println("ArrayList");
        //buat arraylist baru
        ArrayList list3 = new ArrayList();
        //buat data
        String s1 = "Ahong";
        String s2 = "theo";
        //tambah data ke arraylist
        list3.add(s1);
        list3.add(s2);
        //cetak arraylist
        for (int i = 0; i < list3.size(); i++) {
            System.out.println("text = " + list3.get(i));
        }
        
        System.out.println("");
        System.out.println("ArrayList MyItem");
        //buat arraylist
        ArrayList list4 = new ArrayList();
        //buat objek myItem
        MyItem it1 = new MyItem("Ahong", 118);
        MyItem it2 = new MyItem("Theo", 120);
        //tambah item ke arraylist
        list4.add(it1);
        list4.add(it2);
        //cetak arrayList
        for (int i = 0; i < list4.size(); i++) {
            System.out.println("text = " + list4.get(i).toString());
        }
    }//tutup kurung kurawal void main
}//tutup kurung kurawal class MyFirstCollection
