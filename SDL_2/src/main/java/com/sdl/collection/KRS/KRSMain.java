
package com.sdl.collection.KRS;//nama package
import java.util.ArrayList;//import library ArrayList

public class KRSMain {//inisialisasi class KRSMain
    public static void main(String[] args) {//titik awal atau entry program
        ArrayList<RencanaStudi> list = new ArrayList();//buat arraylist
        //buat objek Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("118", "Ahong");
        Mahasiswa mhs2 = new Mahasiswa("119", "Bintang");
        Mahasiswa mhs3 = new Mahasiswa("120", "VTheo");
        Mahasiswa mhs4 = new Mahasiswa("126", "Bila");
        Mahasiswa mhs5 = new Mahasiswa("130", "Fani");
        //buat objek Matakuliah
        MataKuliah mk1 = new MataKuliah("SDL_A", "SDL kelas A");
        MataKuliah mk2 = new MataKuliah("PBO_A", "PBO kelas A");
        
        //buat objek RencanaStudi
        RencanaStudi krs1 = new RencanaStudi(mhs1, mk1);
        RencanaStudi krs2 = new RencanaStudi(mhs2, mk1);
        RencanaStudi krs3 = new RencanaStudi(mhs3, mk1);
        RencanaStudi krs4 = new RencanaStudi(mhs4, mk1);
        RencanaStudi krs5 = new RencanaStudi(mhs5, mk1);
        RencanaStudi krs6 = new RencanaStudi(mhs1, mk2);
        RencanaStudi krs7 = new RencanaStudi(mhs2, mk2);
        RencanaStudi krs8 = new RencanaStudi(mhs3, mk2);
        RencanaStudi krs9 = new RencanaStudi(mhs4, mk2);
        RencanaStudi krs10 = new RencanaStudi(mhs5, mk2);
        
        //tambahkan objek RencanStudi ke ArrayList
        list.add(krs1);
        list.add(krs2);
        list.add(krs3);
        list.add(krs4);
        list.add(krs5);
        list.add(krs6);
        list.add(krs7);
        list.add(krs8);
        list.add(krs9);
        list.add(krs10);

        //tampilan isi list
        for (int i = 0; i < list.size(); i++) {
            RencanaStudi rs = list.get(i);
            System.out.println(rs.getIdSiswa().getNim() + " - " + rs.getIdSiswa().getNama() + " | " +rs.getIdMatkul().getKode()+ " - " +rs.getIdMatkul().getNamaMatkul());
        }
         // Tampilkan isi list RencanaStudi mahasiswa tertentu
        System.out.println("\n=== KRS Mahasiswa Ahong ===");
        for (int i = 0; i < list.size(); i++) {
            RencanaStudi rs = list.get(i);
            if (rs.getIdSiswa().getNim().equals("118")) {//jika nim mahasiswa = 118
                System.out.println(rs.getIdMatkul().getKode() + " - " +rs.getIdMatkul().getNamaMatkul());
            }
        }

        // Tampilkan mahasiswa yang mengambil mk1
        System.out.println("\n=== Mahasiswa yang mengambil SDL_A ===");
        for (int i = 0; i < list.size(); i++) {
            RencanaStudi rs = list.get(i);
            if (rs.getIdMatkul().getKode().equals("SDL_A")) {//jika kode matkul = SDL_A
                System.out.println(rs.getIdSiswa().getNim() + " - " + rs.getIdSiswa().getNama());
            }
        }
    }//tutup kurung kurawal void main
}//tutup kurung kurawal class KRSMain
