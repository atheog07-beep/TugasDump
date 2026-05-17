package com.list.test;//nama package

import com.sdl.list.ListNode;//import class ListNode
import com.sdl.queue.Queue;//import class Queue
import org.junit.jupiter.api.BeforeEach;//mengimpor annotation @BeforeEach dari JUnit5
import org.junit.jupiter.api.Test;//Mengimpor annotation @Test dari JUnit5 untuk menandai method sebagai unit test
import static org.junit.jupiter.api.Assertions.*;//mengimport semua method assertion dari JUnit5

public class QueueTest {//inisialsisasi class QueueTest
    
    public QueueTest() {//constrcutor default
    }//tutup kurung kurawal constructor
    
    @BeforeEach//Menandai method setUp agar dijalankan otomatis sebelum setiap method test dieksekusi
    public void setUp() {//deklarasi method setUp()
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test1(){//method test1
        //nuat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        //buat queue
        Queue queue = new Queue();
        assertEquals(true,queue.isEmpty());//verifikasi apakah queue kosong
        queue.enqueue(node1);//tambah node1 ke queue
        assertEquals(false,queue.isEmpty());//verifikasi apakah queue kosong
        assertEquals(1,queue.getSize());//verifikasi ukuran queue
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test2(){//method test2
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        //buat queue
        Queue queue = new Queue();
        assertEquals(true,queue.isEmpty());//verifikasi apakah queue kosong
        queue.enqueue(node1);//tambah node1 ke queue
        assertEquals(false,queue.isEmpty());//verifikasi apakah queue kosong
        assertEquals(1,queue.getSize());//verifikasi ukuran queue
        
        //tambahkan sisa node ke queue
        queue.enqueue(node2);
        queue.enqueue(node3);
        queue.enqueue(node4);
        assertEquals(4,queue.getSize());//verifikasi ukuran 
        
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test3(){//method test3
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        //buat queue
        Queue queue = new Queue();
        assertEquals(true,queue.isEmpty());//verifikasi apakah queue kosong
        queue.enqueue(node1);//tambah node1 ke queue
        assertEquals(false,queue.isEmpty());//verifikasi apakah queue kosong
        assertEquals(1,queue.getSize());//verifikasi ukuran queue
        //tambahkan sisa node ke queue
        queue.enqueue(node2);
        queue.enqueue(node3);
        queue.enqueue(node4);
        assertEquals(4,queue.getSize());//verifikasi ukuran queue
        ListNode node10 = queue.dequeue();//mengeluarkan antrian terdepan
        assertEquals("A = 4",node10.getData().toString());//verifikasi output harus "A = 4"
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test4(){//method test4
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        //buat queue abaru
        Queue queue = new Queue();
        assertEquals(true,queue.isEmpty());//verifikasi apakah queue kosong
        queue.enqueue(node1);//tambah node1 ke queue
        assertEquals(false,queue.isEmpty());//verifikasi apakah queue kosong
        assertEquals(1,queue.getSize());//verifikasi ukuran queue
        //tambahkan sisa node
        queue.enqueue(node2);
        queue.enqueue(node3);
        queue.enqueue(node4);
        assertEquals(4,queue.getSize());//verifikasi ukuran queue
        
        ListNode node10 = queue.dequeue();//mengeluarkan antrian terdepan
        assertEquals("A = 4",node10.getData().toString());//verifikasi output harus "A = 4"
        assertEquals(6,queue.getSumOfTotalNumbers());//verifikasi total seluruh isi number
    }//tutup kurung kurawal method
}//tutup kurung kurawal class QueueTest
