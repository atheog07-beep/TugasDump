/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.test.latihan;//nama pckage


import org.junit.jupiter.api.BeforeEach;//mengimpor annotation @BeforeEach dari JUnit5
import org.junit.jupiter.api.Test;//Mengimpor annotation @Test dari JUnit5 untuk menandai method sebagai unit test
import static org.junit.jupiter.api.Assertions.*;//mengimport semua method assertion dari JUnit5
import com.sdl.latihan.*;//mengimpor kemampuan dari kelas latihan

/**
 *
 * @author puspa
 */
public class MyItemLarikTest1 {//inisialisasi class MyItemLarikTest1
    
    public MyItemLarikTest1() {//constructor default
    }//tutup kurung kurawal constructor
    
     
    @BeforeEach//Menandai method setUp agar dijalankan otomatis sebelum setiap method test dieksekusi
    public void setUp() {//deklarasi method setUp()
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test1(){//deklarasi method test1
        // ini pengujian fungsi append
        // buat larik
        MyItemLarik test = new MyItemLarik(5);
        // buat obyek item
        MyItem item1 = new MyItem("Indomie",150);
        MyItem item2 = new MyItem("Mie Sedap",60);
        MyItem item3 = new MyItem("Indomie",200);
        MyItem item4 = new MyItem("Mie Sedap",120);
        MyItem item5 = new MyItem("Sarimi",20);
        // tambah item
        test.append(item1, 0);
        test.append(item2, 1);
        test.append(item3, 2);
        test.append(item4, 3);
        test.append(item5, 4);
        // buat data jumlahan pada item yang sama
        MyItemLarik testSum = test.getItemSum();
        testSum.itemSort(1);//sortir angka
        //ambil data
        assertEquals("Sarimi",testSum.getData()[0].getItem());
        assertEquals("Indomie",testSum.getData()[2].getItem());
        assertEquals(350,testSum.getData()[2].getNumbers());
    }//tutup kruung kurawal method
}//tutup kurung kurawal class MyItemLarikTest1
