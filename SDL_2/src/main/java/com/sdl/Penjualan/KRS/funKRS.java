<<<<<<< HEAD
package com.sdl.Penjualan.KRS;//nama package

public class funKRS {//inisialisasi clss KRSMain
    public static void main(String[] args) {  //titik awal atau entry program    
        ListTransaksi<Siswa> siswa = new ListTransaksi<Siswa>();//membuat list transaksi untuk menyimpan data siswa
        
        //buat objek, dan node siswa, lalu tambahkan node siswa ke akhir list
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
        
        ListTransaksi<MataKuliah> matkul = new ListTransaksi<MataKuliah>();//membuat list transaksi untuk menyimpan data matakuliah
        
        //buat objek, dan node mata kuliah, lalu tambahkan node mata kuliah ke akhir list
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
        
        
        ListTransaksi<KRS> krs = new ListTransaksi<KRS>();//membuat list transaksi untuk menyimpan data KRS
        
        //buat objek, dan node krs, lalu tambahkan node krs ke akhir list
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
        
        KRSnode<MataKuliah> nodeMK = matkul.getFirst();//ambil node pertama dari list mata kuliah
        
        while(nodeMK != null) {//looping selama node mata kuliah tidak null
            MataKuliah mk = nodeMK.getData();//ambil data mata kuliah dari node
            //tampilan judul
            System.out.println("============================================");
            System.out.println("Mata Kuliah: " + mk.getID()+ " - " + mk.getNama());//
            System.out.println("============================================");
            System.out.printf("%-5s %s%n", "No", "Nama Siswa");
            System.out.println("============================================");
            KRSnode<KRS> nKRS = krs.getFirst();//ambil node pertama dari list KRS
            while (nKRS != null) {//looping semua data KRS
                KRS k = nKRS.getData();//ambil data KRS dari node
                if(k.getIdMatkul().equals(mk.getID())) {//cek apakah id mata kuliah pada KRS sama dengan mata kuliah saat ini
                    KRSnode<Siswa> nSiswa = siswa.getFirst();//ambil node pertama dari list siswa
                    while (nSiswa != null) {//looping data siswa
                        Siswa s = nSiswa.getData();//ambil data siswa dari node
                        if(s.getNomor() == k.getNoSiswa()) {//cek apakah nomor siswa sama dengan nomor siswa pada data KRS
                            System.out.printf("%-5d %s%n", s.getNomor(), s.getNama());//menampilkan nomor dan nama siswa
                            break;//berhenti loop
                        }//tutup kurung kurawal if                   
                        nSiswa = nSiswa.getNext();//pindah ke node siswa berikutnya
                    }//tutup kurung kurawal loop
                }//tutup kurung kurawal if
                nKRS = nKRS.getNext();//pindah ke node KRS berikutnya
            }//tutup kurung kurawal loop
            System.out.println();//beri jarak antar output mata kuliah
            nodeMK = nodeMK.getNext();//pindah ke node mata kuliah berikutnya
        }//tutup kurung kurawal loop
        
        System.out.println("");
        System.out.println("##".repeat(30));
        System.out.println("");
        /**
         * Implementasi getSize
         */
        System.out.println("============================================");
        System.out.println("IMPLEMENTASI getSize");
        System.out.println("============================================");
        int jumlahSiswa = siswa.getSize();//menghitung jumlah siswa dalam list
        System.out.println("Jumlah siswa terdaftar : " + jumlahSiswa);//menampilkan jumlah siswa
        int jumlahMatkul = matkul.getSize();//menghitung jumlah mata kuliah dalam list
        System.out.println("Jumlah mata kuliah     : " + jumlahMatkul);//menampilkan jumlah mata kuliah
        int jumlahKRS = krs.getSize();//menghitung jumlah entri KRS dalam list
        System.out.println("Jumlah entri KRS       : " + jumlahKRS);//menampilkan jumlah entri KRS
        System.out.println();

        /**
         * implementasi deleteFist & deleteLast
         */
        System.out.println("============================================");
        System.out.println("IMPLEMENTASI deleteFirst & deleteLast");
        System.out.println("============================================");
        Siswa dihapusPertama = siswa.deleteFirst();//menghapus dan mengambil siswa pertama dari list
        System.out.println("Siswa dihapus (deleteFirst) : " + dihapusPertama.getNomor() + " : " + dihapusPertama.getNama());//menampilkan siswa yang dihapus dari depan
        Siswa dihapusTerakhir = siswa.deleteLast();//menghapus dan mengambil siswa terakhir dari list
        System.out.println("Siswa dihapus (deleteLast)  : " + dihapusTerakhir.getNomor() + " : " + dihapusTerakhir.getNama());//menampilkan siswa yang dihapus dari belakang
        System.out.println("Sisa jumlah siswa           : " + siswa.getSize());//menampilkan sisa siswa setelah penghapusan
        System.out.println();

        MataKuliah mkDihapusPertama = matkul.deleteFirst();//menghapus dan mengambil mata kuliah pertama dari list
        System.out.println("MataKuliah dihapus (deleteFirst) : " + mkDihapusPertama.getID() + " : " + mkDihapusPertama.getNama());//menampilkan mata kuliah yang dihapus dari depan
        MataKuliah mkDihapusTerakhir = matkul.deleteLast();//menghapus dan mengambil mata kuliah terakhir dari list
        System.out.println("MataKuliah dihapus (deleteLast)  : " + mkDihapusTerakhir.getID() + " : " + mkDihapusTerakhir.getNama());//menampilkan mata kuliah yang dihapus dari belakang
        System.out.println("Sisa jumlah mata kuliah          : " + matkul.getSize());//menampilkan sisa mata kuliah setelah penghapusan
        System.out.println();

        /**
         * implementasi search
         */
        System.out.println("============================================");
        System.out.println("IMPLEMENTASI search");
        System.out.println("============================================");
        //pencarian data KRS berdasarkan representasi string "noSiswa:idMatkul"
        KRS cariKRS = new KRS(2, "PBO_A");//objek KRS yang akan dicari
        ListTransaksi<KRS> hasilCari = krs.search(cariKRS);//melakukan pencarian di list KRS
        System.out.println("Mencari KRS dengan data : " + cariKRS);//menampilkan data yang dicari
        if (!hasilCari.isEmpty()) {//cek apakah hasil pencarian tidak kosong
            System.out.println("Data ditemukan! Jumlah hasil : " + hasilCari.getSize());//menampilkan jumlah hasil yang ditemukan
            KRSnode<KRS> nodeHasil = hasilCari.getFirst();//ambil node pertama dari hasil pencarian
            while (nodeHasil != null) {//looping semua hasil pencarian
                System.out.println("  => " + nodeHasil.getData());//menampilkan setiap hasil yang ditemukan
                nodeHasil = nodeHasil.getNext();//pindah ke node berikutnya
            }//tutup kurung kurawal loop
        } else {//jika tidak ditemukan
            System.out.println("Data tidak ditemukan.");//menampilkan pesan tidak ditemukan
        }//tutup kurung kurawal if-else
        System.out.println();

        KRS cariTidakAda = new KRS(5, "SDL_A");//objek KRS yang tidak ada dalam list
        ListTransaksi<KRS> hasilTidakAda = krs.search(cariTidakAda);//melakukan pencarian data yang tidak ada
        System.out.println("Mencari KRS dengan data : " + cariTidakAda);//menampilkan data yang dicari
        if (!hasilTidakAda.isEmpty()) {//cek apakah hasil pencarian tidak kosong
            System.out.println("Data ditemukan! Jumlah hasil : " + hasilTidakAda.getSize());//menampilkan jumlah hasil yang ditemukan
        } else {//jika tidak ditemukan
            System.out.println("Data tidak ditemukan.");//menampilkan pesan tidak ditemukan
        }//tutup kurung kurawal if-else

    }//tutup kurung kurawal void main
=======
package com.sdl.Penjualan.KRS;//nama package

public class funKRS {//inisialisasi clss KRSMain
    public static void main(String[] args) {  //titik awal atau entry program    
        ListTransaksi<Siswa> siswa = new ListTransaksi<Siswa>();//membuat list transaksi untuk menyimpan data siswa
        
        //buat objek, dan node siswa, lalu tambahkan node siswa ke akhir list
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
        
        ListTransaksi<MataKuliah> matkul = new ListTransaksi<MataKuliah>();//membuat list transaksi untuk menyimpan data matakuliah
        
        //buat objek, dan node mata kuliah, lalu tambahkan node mata kuliah ke akhir list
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
        
        
        ListTransaksi<KRS> krs = new ListTransaksi<KRS>();//membuat list transaksi untuk menyimpan data KRS
        
        //buat objek, dan node krs, lalu tambahkan node krs ke akhir list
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
        
        KRSnode<MataKuliah> nodeMK = matkul.getFirst();//ambil node pertama dari list mata kuliah
        
        while(nodeMK != null) {//looping selama node mata kuliah tidak null
            MataKuliah mk = nodeMK.getData();//ambil data mata kuliah dari node
            //tampilan judul
            System.out.println("============================================");
            System.out.println("Mata Kuliah: " + mk.getID()+ " - " + mk.getNama());//
            System.out.println("============================================");
            System.out.printf("%-5s %s%n", "No", "Nama Siswa");
            System.out.println("============================================");
            KRSnode<KRS> nKRS = krs.getFirst();//ambil node pertama dari list KRS
            while (nKRS != null) {//looping semua data KRS
                KRS k = nKRS.getData();//ambil data KRS dari node
                if(k.getIdMatkul().equals(mk.getID())) {//cek apakah id mata kuliah pada KRS sama dengan mata kuliah saat ini
                    KRSnode<Siswa> nSiswa = siswa.getFirst();//ambil node pertama dari list siswa
                    while (nSiswa != null) {//looping data siswa
                        Siswa s = nSiswa.getData();//ambil data siswa dari node
                        if(s.getNomor() == k.getNoSiswa()) {//cek apakah nomor siswa sama dengan nomor siswa pada data KRS
                            System.out.printf("%-5d %s%n", s.getNomor(), s.getNama());//menampilkan nomor dan nama siswa
                            break;//berhenti loop
                        }//tutup kurung kurawal if                   
                        nSiswa = nSiswa.getNext();//pindah ke node siswa berikutnya
                    }//tutup kurung kurawal loop
                }//tutup kurung kurawal if
                nKRS = nKRS.getNext();//pindah ke node KRS berikutnya
            }//tutup kurung kurawal loop
            System.out.println();//beri jarak antar output mata kuliah
            nodeMK = nodeMK.getNext();//pindah ke node mata kuliah berikutnya
        }//tutup kurung kurawal loop
        
        System.out.println("");
        System.out.println("##".repeat(30));
        System.out.println("");
        /**
         * Implementasi getSize
         */
        System.out.println("============================================");
        System.out.println("IMPLEMENTASI getSize");
        System.out.println("============================================");
        int jumlahSiswa = siswa.getSize();//menghitung jumlah siswa dalam list
        System.out.println("Jumlah siswa terdaftar : " + jumlahSiswa);//menampilkan jumlah siswa
        int jumlahMatkul = matkul.getSize();//menghitung jumlah mata kuliah dalam list
        System.out.println("Jumlah mata kuliah     : " + jumlahMatkul);//menampilkan jumlah mata kuliah
        int jumlahKRS = krs.getSize();//menghitung jumlah entri KRS dalam list
        System.out.println("Jumlah entri KRS       : " + jumlahKRS);//menampilkan jumlah entri KRS
        System.out.println();

        /**
         * implementasi deleteFist & deleteLast
         */
        System.out.println("============================================");
        System.out.println("IMPLEMENTASI deleteFirst & deleteLast");
        System.out.println("============================================");
        Siswa dihapusPertama = siswa.deleteFirst();//menghapus dan mengambil siswa pertama dari list
        System.out.println("Siswa dihapus (deleteFirst) : " + dihapusPertama.getNomor() + " : " + dihapusPertama.getNama());//menampilkan siswa yang dihapus dari depan
        Siswa dihapusTerakhir = siswa.deleteLast();//menghapus dan mengambil siswa terakhir dari list
        System.out.println("Siswa dihapus (deleteLast)  : " + dihapusTerakhir.getNomor() + " : " + dihapusTerakhir.getNama());//menampilkan siswa yang dihapus dari belakang
        System.out.println("Sisa jumlah siswa           : " + siswa.getSize());//menampilkan sisa siswa setelah penghapusan
        System.out.println();

        MataKuliah mkDihapusPertama = matkul.deleteFirst();//menghapus dan mengambil mata kuliah pertama dari list
        System.out.println("MataKuliah dihapus (deleteFirst) : " + mkDihapusPertama.getID() + " : " + mkDihapusPertama.getNama());//menampilkan mata kuliah yang dihapus dari depan
        MataKuliah mkDihapusTerakhir = matkul.deleteLast();//menghapus dan mengambil mata kuliah terakhir dari list
        System.out.println("MataKuliah dihapus (deleteLast)  : " + mkDihapusTerakhir.getID() + " : " + mkDihapusTerakhir.getNama());//menampilkan mata kuliah yang dihapus dari belakang
        System.out.println("Sisa jumlah mata kuliah          : " + matkul.getSize());//menampilkan sisa mata kuliah setelah penghapusan
        System.out.println();

        /**
         * implementasi search
         */
        System.out.println("============================================");
        System.out.println("IMPLEMENTASI search");
        System.out.println("============================================");
        //pencarian data KRS berdasarkan representasi string "noSiswa:idMatkul"
        KRS cariKRS = new KRS(2, "PBO_A");//objek KRS yang akan dicari
        ListTransaksi<KRS> hasilCari = krs.search(cariKRS);//melakukan pencarian di list KRS
        System.out.println("Mencari KRS dengan data : " + cariKRS);//menampilkan data yang dicari
        if (!hasilCari.isEmpty()) {//cek apakah hasil pencarian tidak kosong
            System.out.println("Data ditemukan! Jumlah hasil : " + hasilCari.getSize());//menampilkan jumlah hasil yang ditemukan
            KRSnode<KRS> nodeHasil = hasilCari.getFirst();//ambil node pertama dari hasil pencarian
            while (nodeHasil != null) {//looping semua hasil pencarian
                System.out.println("  => " + nodeHasil.getData());//menampilkan setiap hasil yang ditemukan
                nodeHasil = nodeHasil.getNext();//pindah ke node berikutnya
            }//tutup kurung kurawal loop
        } else {//jika tidak ditemukan
            System.out.println("Data tidak ditemukan.");//menampilkan pesan tidak ditemukan
        }//tutup kurung kurawal if-else
        System.out.println();

        KRS cariTidakAda = new KRS(5, "SDL_A");//objek KRS yang tidak ada dalam list
        ListTransaksi<KRS> hasilTidakAda = krs.search(cariTidakAda);//melakukan pencarian data yang tidak ada
        System.out.println("Mencari KRS dengan data : " + cariTidakAda);//menampilkan data yang dicari
        if (!hasilTidakAda.isEmpty()) {//cek apakah hasil pencarian tidak kosong
            System.out.println("Data ditemukan! Jumlah hasil : " + hasilTidakAda.getSize());//menampilkan jumlah hasil yang ditemukan
        } else {//jika tidak ditemukan
            System.out.println("Data tidak ditemukan.");//menampilkan pesan tidak ditemukan
        }//tutup kurung kurawal if-else

    }//tutup kurung kurawal void main
>>>>>>> d7b91cc (Tambah package KRS)
}//tutup kurung kurawal class main