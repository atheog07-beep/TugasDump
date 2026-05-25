/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.Penjualan.KRS;

/**
 *
 * @author ath07
 */
public class KRSMain {
    public static void main(String[] args) {      
        ListTransaksi<Siswa> siswa = new ListTransaksi<Siswa>();
        Siswa s1 = new Siswa(1, "Ahong");
        KRSnode<Siswa> n1 = new KRSnode<Siswa>(s1);
        siswa.addLast(n1);
        
        Siswa s2 = new Siswa(2, "Theo");
        KRSnode<Siswa> n2 = new KRSnode<Siswa>(s2);
        siswa.addLast(n2);
        
        Siswa s3 = new Siswa(3, "Edgar");
        KRSnode<Siswa> n3 = new KRSnode<Siswa>(s3);
        siswa.addLast(n3);
        
        Siswa s4 = new Siswa(4, "Yudha");
        KRSnode<Siswa> n4 = new KRSnode<Siswa>(s4);
        siswa.addLast(n4);
        
        Siswa s5 = new Siswa(5, "Toni");
        KRSnode<Siswa> n5 = new KRSnode<Siswa>(s5);
        siswa.addLast(n5);
        
        ListTransaksi<MataKuliah> matkul = new ListTransaksi<MataKuliah>();
        MataKuliah mtk1a = new MataKuliah("SDL_A", "SDL Kelas A");
        KRSnode<MataKuliah> mtkn1a = new KRSnode<MataKuliah>(mtk1a);
        matkul.addLast(mtkn1a);
        
        MataKuliah mtk1b = new MataKuliah("SDL_B", "SDL Kelas B");
        KRSnode<MataKuliah> mtkn1b = new KRSnode<MataKuliah>(mtk1b);
        matkul.addLast(mtkn1b);
        
        MataKuliah mtk2a = new MataKuliah("PBO_A", "PBO Kelas A");
        KRSnode<MataKuliah> mtkn2a = new KRSnode<MataKuliah>(mtk2a);
        matkul.addLast(mtkn2a);
        
        MataKuliah mtk2b = new MataKuliah("PBO_B", "PBO Kelas B");
        KRSnode<MataKuliah> mtkn2b = new KRSnode<MataKuliah>(mtk2b);
        matkul.addLast(mtkn2b);
        
        ListTransaksi<KRS> krs = new ListTransaksi<KRS>();
        KRS krs1 = new KRS(1, "SDL_A");
        KRSnode<KRS> krsn1 = new KRSnode<KRS>(krs1);
        krs.addLast(krsn1);

        KRS krs2 = new KRS(1, "PBO_A");
        KRSnode<KRS> krsn2 = new KRSnode<KRS>(krs2);
        krs.addLast(krsn2);

        KRS krs3 = new KRS(2, "PBO_A");
        KRSnode<KRS> krsn3 = new KRSnode<KRS>(krs3);
        krs.addLast(krsn3);

        KRS krs4 = new KRS(2, "SDL_B");
        KRSnode<KRS> krsn4 = new KRSnode<KRS>(krs4);
        krs.addLast(krsn4);

        KRS krs5 = new KRS(3, "PBO_B");
        KRSnode<KRS> krsn5 = new KRSnode<KRS>(krs5);
        krs.addLast(krsn5);

        KRS krs6 = new KRS(3, "SDL_B");
        KRSnode<KRS> krsn6 = new KRSnode<KRS>(krs6);
        krs.addLast(krsn6);

        KRS krs7 = new KRS(4, "SDL_A");
        KRSnode<KRS> krsn7 = new KRSnode<KRS>(krs7);
        krs.addLast(krsn7);
        
        KRS krs8 = new KRS(4, "PBO_B");
        KRSnode<KRS> krsn8 = new KRSnode<KRS>(krs8);
        krs.addLast(krsn8);
        
        KRSnode<MataKuliah> nodeMK = matkul.getFirst();
        while(nodeMK != null) {
            MataKuliah mk = nodeMK.getData();
            System.out.println("============================================");
            System.out.println("Mata Kuliah: " + mk.getID()+ " - " + mk.getNama());
            System.out.println("============================================");
            System.out.printf("%-5s %s%n", "No", "Nama Siswa");
            System.out.println("============================================");
            KRSnode<KRS> nKRS = krs.getFirst();
            while (nKRS != null) {
                KRS k = nKRS.getData();
                if(k.getIdMatkul().equals(mk.getID())) {
                    KRSnode<Siswa> nSiswa = siswa.getFirst();
                    while (nSiswa != null) {
                        Siswa s = nSiswa.getData();
                        if(s.getNomor() == k.getNoSiswa()) {
                            System.out.printf("%-5d %s%n", s.getNomor(), s.getNama());
                            break;
                        }
                        nSiswa = nSiswa.getNext();
                    }
                }
                nKRS = nKRS.getNext();
            }
            System.out.println();
            nodeMK = nodeMK.getNext();
        }
        
    }
}
