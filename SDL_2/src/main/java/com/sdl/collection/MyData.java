/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.collection;//nama package
import java.util.ArrayList;//import library ArrayList
import com.sdl.latihan.MyItem;//iport class MyItem
/**
 *
 * @author Ath07 & puspa
 */
public class MyData implements Comparable<MyData>{//inisialisasi class MyData, implements interface Comparable
    private int nomor;//attribut nomor

    public MyData(int nomor) {//constructor berparameter MyData
        this.nomor = nomor;
    }
    
    /**
     * getter nomor
     * @return 
     */
    public int getNomor() {
        return nomor;
    }
    /**
     * setter nomor
     * @param nomor 
     */
    public void setNomor(int nomor) {
        this.nomor = nomor;
    }
    /**
     * toString class
     * @return 
     */
    @Override
    public String toString() {
        return "MyData{" + "nomor=" + nomor + '}';
    }
    /**
     * method comapreTo
     * @param o
     * @return 
     */
    @Override
    public int compareTo(MyData o) {
       if (this.nomor == o.getNomor()) {
            return 0;
        } else {
            return this.nomor - o.getNomor();
        }
    }
    
    public static void main(String[] args) {
        ArrayList<MyData> list = new ArrayList();//buat arraylist baru
        //buat objek MyData
        MyData data1 = new MyData(10);
        MyData data2 = new MyData(1);
        MyData data3 = new MyData(5);
        MyData data4 = new MyData(10);
        MyData data5 = new MyData(20);
        MyData data6 = new MyData(15);
        
        list.add(data1);list.add(data2);list.add(data3);list.add(data4);list.add(data5);list.add(data6);//tambah objek ke arraylist
        
        list.sort(null);//sortir arraylist
              
        System.out.println(list.toString());//cetak arraylist
               
        ArrayList<MyItem> list1 = new ArrayList();//buat arraylist baru
        //buat objek MyITem
        MyItem item1 = new MyItem("Ahong",118);
        MyItem item2 = new MyItem("Theo",120);
        MyItem item3 = new MyItem("Taruna",119);
        list1.add(item1);list1.add(item2);list1.add(item3);//tambah objek ke arraylist
        
        list1.sort(null);//sortir arraylist
        
        System.out.println(list1.toString());//cetak arraylist
    }//tutup kurung kurawal void main
}//tutup kurung kurawal class MyData
