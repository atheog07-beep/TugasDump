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
public class MyItemLarikTest {//inisialisasi class MyItemLarikTest
    
    public MyItemLarikTest() {//constructor default
    }//tutup kutung kurawal constructor
    
    @BeforeEach//Menandai method setUp agar dijalankan otomatis sebelum setiap method test dieksekusi
    public void setUp() {//deklarasi method setUp()
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test1(){//deklarasi method test1
        // ini pengujian fungsi append
        // buat larik
        MyItemLarik test = new MyItemLarik(5);
        // buat obyek item
        MyItem item1 = new MyItem("Matematika",10);
        MyItem item2 = new MyItem("Teknik Elektro",60);
        MyItem item3 = new MyItem("Informatika",200);
        MyItem item4 = new MyItem("Teknik Mesin",120);
        MyItem item5 = new MyItem("Farmasi",200);
        // tambah item
        test.append(item1, 0);
        test.append(item2, 1);
        test.append(item3, 2);
        test.append(item4, 3);
        test.append(item5, 4);
        // ambil data
        MyItem[] testLarik = test.getData();
        assertEquals("Farmasi",testLarik[4].getItem());
        assertEquals("Teknik Mesin",testLarik[3].getItem());
    }//tutup kurung kurawal method
    
    @Test
    public void test2(){//method untuk mengetes program
        // ini pengujian fungsi ukuran data
        // buat larik
        MyItemLarik test = new MyItemLarik(5);
        // buat obyek item
        MyItem item1 = new MyItem("Matematika",10);
        MyItem item2 = new MyItem("Teknik Elektro",60);
        MyItem item3 = new MyItem("Informatika",200);
        MyItem item4 = new MyItem("Teknik Mesin",120);
        MyItem item5 = new MyItem("Farmasi",200);
        // tambah item
        test.append(item1, 0);
        test.append(item2, 1);
        test.append(item3, 2);
        test.append(item4, 3);
        test.append(item5, 4);
        // ambil data Size
        assertEquals(5,test.getDataSize());
        
        // buat larik
        MyItemLarik test1 = new MyItemLarik(3);
        // buat obyek item
        MyItem item10 = new MyItem("Matematika",6);
        MyItem item20 = new MyItem("Teknik Elektro",12);
        MyItem item30 = new MyItem("Informatika",20);
        // tambah item
        test1.append(item10, 0);
        test1.append(item20, 1);
        test1.append(item30, 2);
        // ambil data Size
        assertEquals(3,test1.getDataSize());
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test3(){//method untuk mengetes program
        // ini pengujian fungsi pencarian/searching
        // buat larik
        MyItemLarik test = new MyItemLarik(5);
        // buat obyek item
        MyItem item1 = new MyItem("Matematika",10);
        MyItem item2 = new MyItem("Teknik Elektro",60);
        MyItem item3 = new MyItem("Informatika",200);
        MyItem item4 = new MyItem("Teknik Mesin",120);
        MyItem item5 = new MyItem("Farmasi",200);
        // tambah item
        test.append(item1, 0);
        test.append(item2, 1);
        test.append(item3, 2);
        test.append(item4, 3);
        test.append(item5, 4);
        // ambil data Size
        assertEquals(2,test.itemSearch("Informatika"));
        
        // buat larik
        MyItemLarik test1 = new MyItemLarik(3);
        // buat obyek item
        MyItem item10 = new MyItem("Matematika",6);
        MyItem item20 = new MyItem("Teknik Elektro",12);
        MyItem item30 = new MyItem("Informatika",20);
        // tambah item
        test1.append(item10, 0);
        test1.append(item20, 1);
        test1.append(item30, 2);
        // ambil data Size
        assertEquals(1,test1.itemSearch("Teknik Elektro"));
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test4(){//method untuk mengetes program
        // ini pengujian fungsi sorting
        // buat larik
        MyItemLarik test = new MyItemLarik(5);
        // buat obyek item
        MyItem item1 = new MyItem("Matematika",10);
        MyItem item2 = new MyItem("Teknik Elektro",60);
        MyItem item3 = new MyItem("Informatika",200);
        MyItem item4 = new MyItem("Teknik Mesin",120);
        MyItem item5 = new MyItem("Farmasi",200);
        // tambah item
        test.append(item1, 0);
        test.append(item2, 1);
        test.append(item3, 2);
        test.append(item4, 3);
        test.append(item5, 4);
        // ambil data Size
        test.itemSort(0);//sortir nama matkul
        MyItem[] testLarik = test.getData();
        assertEquals("Farmasi",testLarik[0].getItem());
        
        // buat larik
        MyItemLarik test1 = new MyItemLarik(3);
        // buat obyek item
        MyItem item10 = new MyItem("Matematika",6);
        MyItem item20 = new MyItem("Teknik Elektro",12);
        MyItem item30 = new MyItem("Informatika",20);
        // tambah item
        test1.append(item10, 2);
        test1.append(item20, 1);
        test1.append(item30, 0);
        // ambil data Size
        test1.itemSort(1);//sortir angka
        MyItem[] testLarik1 = test1.getData();
        assertEquals("Informatika",testLarik1[2].getItem());
        
    }//tutup kurung kurawal method
}//tutup kurung kurawal class MyItemLarikTest
