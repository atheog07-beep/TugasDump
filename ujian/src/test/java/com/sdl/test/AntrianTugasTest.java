
package com.sdl.test;//nama package

import com.sdl.ujian.AntrianTugas;//import class AntrianTugas
import com.sdl.ujian.Tugas;//import class Tugas
import com.sdl.ujian.TugasNode;//import class TugasNode
import org.junit.jupiter.api.BeforeEach;//mengimpor annotation @BeforeEach dari JUnit5
import org.junit.jupiter.api.Test;//Mengimpor annotation @Test dari JUnit5 untuk menandai method sebagai unit test
import static org.junit.jupiter.api.Assertions.*;//mengimport semua method assertion dari JUnit5

public class AntrianTugasTest {//inisialisasi class AntrianTugasTest
    
    public AntrianTugasTest() {//constructor default
    }
    
    @BeforeEach//Menandai method setUp agar dijalankan otomatis sebelum setiap method test dieksekusi
    public void setUp() {//deklarasi method setUp()
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test1(){//method test1
        //buat antrian baru, dan masukan antrian
        AntrianTugas antrian = new AntrianTugas();
        antrian.buatAntrianBaru();
       
        int noAntrian = antrian.getNoAntrianTerakhir();//ambil antrian terakhir
        assertEquals(1,noAntrian);//verifikasi apakah antrian terakhir = 1
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test2(){//method test2
        //buat antrian baru, dan masukan antrian
        AntrianTugas antrian = new AntrianTugas();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        
        int noAntrian = antrian.getNoAntrianTerakhir();//ambil antrian terakhir
        assertEquals(3,noAntrian);//verifikasi apakah antrian terakhir = 3
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test3(){//method test3
        AntrianTugas antrian = new AntrianTugas();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        
        int noAntrian = antrian.getNoAntrianTerakhir();
        assertEquals(3,noAntrian);
        
        antrian.updateStatusTugas(1,"T1",1);
        TugasNode node = antrian.getFirst();
        Tugas tugas = node.getData();
        int status = tugas.getStatus();
        assertEquals(1,status);
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test4(){//method test4
        AntrianTugas antrian = new AntrianTugas();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        
        int noAntrian = antrian.getNoAntrianTerakhir();
        assertEquals(3,noAntrian);
        
        antrian.updateStatusTugas(1,"T1",2);
        TugasNode node = antrian.getFirst();
        Tugas tugas = node.getData();
        int status = tugas.getStatus();
        assertEquals(2,status);
    }//tutup kurung kurawal method
  
    
    @Test//method untuk mengetes program
    public void test5(){//method test5
        AntrianTugas antrian = new AntrianTugas();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        
        int noAntrian = antrian.getNoAntrianTerakhir();
        assertEquals(3,noAntrian);
        
        antrian.updateStatusTugas(1,"T1",2);
        TugasNode node = antrian.getFirst();
        Tugas tugas = node.getData();
        int status = node.getData().getStatus();
        assertEquals(2,status);
        
        AntrianTugas antrian1 = antrian.cariAntrian();
        TugasNode node1 = antrian1.getFirst();
        Tugas tugas1 = node1.getData();
        int status1 = tugas1.getStatus();
        int noAntrian1 = tugas1.getNoAntian();
        assertEquals(0,status1);
        assertEquals(2,noAntrian1);
    }//tutup kurung kurawal method
    
    @Test//method untuk mengetes program
    public void test6(){//method test6
        AntrianTugas antrian = new AntrianTugas();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        antrian.buatAntrianBaru();
        
        int noAntrian = antrian.getNoAntrianTerakhir();
        assertEquals(3,noAntrian);
        
       
        antrian.updateStatusTugas(1,"T1",2);
        TugasNode node = antrian.getFirst();
        Tugas tugas = node.getData();
        int status = node.getData().getStatus();
        assertEquals(2,status);
        
        AntrianTugas antrian1 = antrian.cariAntrian();
        TugasNode node1 = antrian1.getLast();
        Tugas tugas1 = node1.getData();
        int status1 = tugas1.getStatus();
        int noAntrian1 = tugas1.getNoAntian();
        assertEquals(0,status1);
        assertEquals(3,noAntrian1);
    }//tutup kurung kurawal method

}//tutup kurung kurawal class AntrianTugasTest
