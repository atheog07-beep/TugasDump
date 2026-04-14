package com.test.latihan;//nama package
import com.sdl.latihan.MyItem;//import kemampuan class MyItem
import com.sdl.latihan.MyItemLarik;//import kemampuan class MyItemLarik

public class MyItemLarikTestMain {//inisialisasi class MyItemLarikTestMain
    public static void main(String[] args) {//titik awal atau entry program
        // buat larik
        MyItemLarik test = new MyItemLarik(5);
        // buat obyek item
        MyItem it1 = new MyItem("Ronaldo", 970);
        MyItem it2 = new MyItem("Messi", 900);
        MyItem it3 = new MyItem("Pele", 780);
        MyItem it4 = new MyItem("Maradona", 570);
        MyItem it5 = new MyItem("Lewandoski", 730);
       // tambah item
        test.append(it1, 0);
        test.append(it2, 1);
        test.append(it3, 2);
        test.append(it4, 3);
        test.append(it5, 4);
        //ambil data
        MyItemLarik hasil = test.getItemSum2(test.getData());
        //sortir data String A-Z
        hasil.itemSort(0);
        //cetak data tersortir
        for (int i = 0; i < hasil.getDataSize(); i++) {
            System.out.println(
                hasil.getData()[i].getItem() + " = " +
                hasil.getData()[i].getNumbers()
            );
        }//tutup kurung kurawal perulangan
        //sortir data integer
        hasil.itemSort(1);
        //cetak data tersortir
        for (int i = 0; i < hasil.getDataSize(); i++) {
            System.out.println(
                hasil.getData()[i].getItem() + " = " +
                hasil.getData()[i].getNumbers()
            );
        }//tutup kurung kurawal perulangan
    }//tutup kurung kurawal void main
}//tutup kurung kurawal class Main
