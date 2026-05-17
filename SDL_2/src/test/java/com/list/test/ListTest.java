package com.list.test;//nama package

import com.sdl.list.*;//import semua class dalam package list
import org.junit.jupiter.api.BeforeEach;//mengimpor annotation @BeforeEach dari JUnit5
import org.junit.jupiter.api.Test;//Mengimpor annotation @Test dari JUnit5 untuk menandai method sebagai unit test
import static org.junit.jupiter.api.Assertions.*;//mengimport semua method assertion dari JUnit5

public class ListTest {//inisialisasi class ListTest
    
    public ListTest() {//constructor default
    }//tutup kurung kurawal constructor
    
    @BeforeEach//Menandai method setUp agar dijalankan otomatis sebelum setiap method test dieksekusi
    public void setUp() {//deklarasi method setUp()
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test1(){//method test1
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        List list = new List();//buat list
        assertEquals(0,list.getSize());//verifikasi ukuran list
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test2(){//method test2
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(0,list.getSize());//verifikasi ukuran list
        list.addFirst(node1);//tambahkan node1 ke list
        assertEquals(1,list.getSize());//verifikasi ukuran list
        assertEquals(false,list.isEmpty());//verifikasi apakah list kosong
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test3(){//method test3
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(0,list.getSize());//verifikasi ukuran list
        list.addFirst(node1);//tambahkan node1 ke list
        assertEquals(1,list.getSize());//verifikasi ukuran list
        assertEquals("A = 4",list.toString());//verifikasi output harus "A = 4"
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test4(){//method test4
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(0,list.getSize());//verifikasi ukuran list
        list.addFirst(node1);//tambahkan node1 ke list
        assertEquals(1,list.getSize());//verifikasi ukuran list
        assertEquals("A = 4",list.toString());//verifikasi output harus "A = 4"
        
        list.addLast(node4);//tambahkan node4 ke akhir list
        assertEquals(2,list.getSize());//verifikasi ukuran list
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test5(){//method test5
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(0,list.getSize());//verifikasi ukuran list
        list.addFirst(node1);//tambahkan node1 ke list
        assertEquals(1,list.getSize());//verifikasi ukuran list
        assertEquals("A = 4",list.toString());//verifikasi output harus "A = 4"
        
        list.addLast(node4);//tambahkan node4 ke akhir list
        assertEquals(2,list.getSize());//verifikasi ukuran list
        
        ListNode node10 = list.getFirst();//mengambil node pertama dari list
        assertEquals("A = 4",node10.getData().toString());//verifikasi output harus "A = 4"
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test6(){//method test6
       //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(0,list.getSize());//verifikasi ukuran list
        list.addFirst(node1);//tambahkan node1 ke list
        assertEquals(1,list.getSize());//verifikasi ukuran list
        assertEquals("A = 4",list.toString());//verifikasi output harus "A = 4"
        
        list.addLast(node4);//tambahkan node4 ke akhir list
        assertEquals(2,list.getSize());//verifikasi ukuran list
        
        ListNode node40 = list.deleteLast();//menghapus node paling akhir dari list
        assertEquals("D = 1",node40.getData().toString());//verifikasi output harus "D = 1"
        assertEquals(1,list.getSize());//verifikasi ukuran list
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test7(){//method test7
       //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(0,list.getSize());//verifikasi ukuran list
        list.addFirst(node1);//tambahkan node1 ke list
        assertEquals(1,list.getSize());//verifikasi ukuran list
        assertEquals("A = 4",list.toString());//verifikasi output harus "A = 4"
        
        list.addLast(node4);//tambahkan node4 ke akhir list
        assertEquals(2,list.getSize());//verifikasi ukuran list
        
        ListNode node40 = list.deleteLast();//menghapus node paling akhir dari list
        assertEquals("D = 1",node40.getData().toString());//verifikasi output harus "D = 1"
        assertEquals(1,list.getSize());//verifikasi ukuran list
        
        ListNode node10 = list.deleteFirst();//menghapus node paling depan dari list
        assertEquals("A = 4",node10.getData().toString());//verifikasi output harus "A = 4"
        assertEquals(true,list.isEmpty());//verifikasi apakah list kosong
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test8(){//method test8
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(true,list.isEmpty());//verifikasi apakah list kosong
        
        //tambakan sisa node ke list
        list.addFirst(node1);
        list.addFirst(node2);
        list.addFirst(node3);
        list.addFirst(node4);

        assertEquals(false,list.isEmpty());//verifikasi apakah list kosong
        assertEquals(4,list.getSize());//verifikasi ukuran list
        
        ListNode first = list.deleteFirst();//menghapus node paling depan dari list
        assertEquals("D = 1",first.getData().toString());//verifikasi output harus "D = 1"
    }//tutup kurung kurawal method
    
        @Test//method untuk mengetes program
    public void test9(){//method test9
       //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(true,list.isEmpty());//verifikasi apakah list kosong
        //tambahkan sisa node
        list.addFirst(node1);
        list.addFirst(node2);
        list.addFirst(node3);
        list.addFirst(node4);

        assertEquals(false,list.isEmpty());//verifikasi apakah list kosong
        assertEquals(4,list.getSize());//verifikasi ukuran list
        
        ListNode last = list.deleteLast();//menghapus node paling akhir dari list
        assertEquals("A = 4",last.getData().toString());//verifikasi output harus "A = 4"    
    }//tutup kurung kurawal method

    @Test//method untuk mengetes program
    public void test10(){//method test10
        //buat node
        ListNode node1 = new ListNode("A",4);
        ListNode node2 = new ListNode("B",3);
        ListNode node3 = new ListNode("C",2);
        ListNode node4 = new ListNode("D",1);
        
        //buat list
        List list = new List();
        assertEquals(true,list.isEmpty());//verifikasi apakah list kosong
        
        //tambahkan sisa node
        list.addFirst(node1);
        list.addFirst(node2);
        list.addFirst(node3);
        list.addFirst(node4);

        assertEquals(10,list.getSumOfTotalNumbers());//verifikasi total seluruh isi number     
    }//tutup kurung kurawal method
}//tutup kurung kurawal class ListTest
