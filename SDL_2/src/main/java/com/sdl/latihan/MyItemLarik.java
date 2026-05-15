/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.latihan;

/**
 *
 * @author user
 */
public class MyItemLarik {
    // larik penyimpan data bertipe Student
    private MyItem[] data;

    /**
     * Konstruktor
     */
    public MyItemLarik() {
    }

    /**
     * Konstruktor
     * @param data 
     */
    public MyItemLarik(MyItem[] data) {
        this.data = data;
    }
    
    /**
     * Konstruktor
     * @param size 
     */
    public MyItemLarik(int size) {
        this.data = new MyItem[size];
    }

    /**
     * @return the data
     */
    public MyItem[] getData() {
        return data;
    }

    /**
     * @param data the data to set
     */
    public void setData(MyItem[] data) {
        this.data = data;
    }
    
    /**
     * Fungsi untuk menambah item ke atribut data sesuai indeks yang ada di parameter
     * @param item 
     * @param indeks
     */
    public void append(MyItem item, int indeks){
        this.data[indeks]= item;
        this.data[indeks] = item;
    }
    
    /**
     * Fungsi untuk menghitung ukuran Array/Larik
     * @return 
     */
    public int getDataSize(){
        return data.length;
    }
    
    /**
     * Fungsi untuk mencari posisi item. Luaran fungsi adalah indeks item. Jika tidak ada, luarannya -1.
     * @param item
     * @return 
     */
    public int itemSearch(String item){
        for (int i = 0; i < data.length; i++) {
            if (data[i] != null && data[i].getItem().equals(item)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Fungsi sorting berdasarkan masukan tipe.
     * tipe = 0, sorting berdasar String item secara ascending (kecil ke besar)
     * tipe = 1, sorting berdasar int numerik; secara ascending (kecil ke besar)
     * @param type 
     */
    public void itemSort(int type){
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - i - 1; j++) {
                
                if ( type == 0) {
                    if (data[j].getItem().compareTo(data[j+1].getItem()) > 0)
                    getChangeData(data, j , j+1);
                }else if (type == 1) {
                    if (data[j].getNumbers() > data[j+1].getNumbers())
                    getChangeData(data, j , j+1);
                }
            }   
          }
    }
    
    /**
     * Fungsi untuk menghitung jumlahan dari atribut numbers pada item yang sama
     * @return 
     */
    public MyItemLarik getItemSum(){
        MyItemLarik testSum = new MyItemLarik(data.length);
        int idx = 0;
        for (int i = 0; i < data.length; i++) {
            String nama = data[i].getItem();
            int num = data[i].getNumbers();
            
            boolean ketemu = false;
            for (int j = 0; j < idx; j++) {
                if (testSum.getData()[j].getItem().equals(nama)) {
                    testSum.getData()[j].setNumbers(testSum.getData()[j].getNumbers() + num);
                    ketemu = true;
                    break;
                }
            }
            if (!ketemu) {
                testSum.getData()[idx] = new MyItem(nama, num);
                idx++;
            }
        
        }
        MyItemLarik arrBaru = new MyItemLarik(idx);
        for (int i = 0; i < idx; i++) {
            arrBaru.getData()[i] = testSum.getData()[i];
        }

        return arrBaru;
    }
    /**
     * Method untuk pertukaran data
     * @param data
     * @param indeks_a
     * @param indeks_b 
     */
    public void getChangeData(MyItem[] data, int indeks_a, int indeks_b){
        MyItem temp = data[indeks_a];
        data[indeks_a] = data[indeks_b];
        data[indeks_b] = temp;

    }
    /**
     * Fungsi untuk menghitung jumlahan dari atribut numbers pada item yang sama (berparameter)
     * @param data
     * @return 
     */
     public MyItemLarik getItemSum2(MyItem[] data){
        MyItemLarik testSum = new MyItemLarik(data.length);
        int idx = 0;
        for (int i = 0; i < data.length; i++) {
            String nama = data[i].getItem();
            int num = data[i].getNumbers();

            boolean ketemu = false;
            for (int j = 0; j < idx; j++) {
                if (testSum.getData()[j].getItem().equals(nama)) {
                    testSum.getData()[j].setNumbers(testSum.getData()[j].getNumbers() + num);
                    ketemu = true;
                    break;
                }
            }
            if (!ketemu) {
                testSum.getData()[idx] = new MyItem(nama, num);
                idx++;
            }
            
        }
        MyItemLarik arrBaru = new MyItemLarik(idx);
        for (int i = 0; i < idx; i++) {
            arrBaru.getData()[i] = testSum.getData()[i];
        }

        return arrBaru;
    }
}
