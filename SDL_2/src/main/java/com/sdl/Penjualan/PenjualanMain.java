package com.sdl.Penjualan;//nama package
public class PenjualanMain {//inisialisasi class PenjualanMain
    public static void main(String[] args) {//titik awal atau entry program
        ListTransaksi listTransaksi = new ListTransaksi();
        
        //buat list barang dan transaksi
        //disini, dibuat duplikat item 1 dan 2
        Barang b1 = new Barang("1", "Aqua 550ml", 3000);
        BarangNode bn1 = new BarangNode(b1, null);
        listTransaksi.getListBarang().add(bn1);
        
        Transaksi t1 = new Transaksi("1", 10);
        TransaksiNode tn1 = new TransaksiNode(t1, null);
        listTransaksi.add(tn1);
        
        Barang b2 = new Barang("2", "Teh pucuk 550 ml", 5000);
        BarangNode bn2 = new BarangNode(b2, null);
        listTransaksi.getListBarang().add(bn2);
        
        Transaksi t2 = new Transaksi("2", 5);
        TransaksiNode tn2 = new TransaksiNode(t2, null);
        listTransaksi.add(tn2);
        
        Barang b3 = new Barang("1", "Aqua 550ml", 3000);
        BarangNode bn3 = new BarangNode(b3, null);
        listTransaksi.getListBarang().add(bn3);
        
        Transaksi t3 = new Transaksi("1", 20);
        TransaksiNode tn3 = new TransaksiNode(t3, null);
        listTransaksi.add(tn3);
        
        Barang b4 = new Barang("2", "Teh pucuk 550 ml", 3000);
        BarangNode bn4 = new BarangNode(b4, null);
        listTransaksi.getListBarang().add(bn4);
        
        Transaksi t4 = new Transaksi("2", 15);
        TransaksiNode tn4 = new TransaksiNode(t4, null);
        listTransaksi.add(tn4);
        
        
        
        ListTransaksi hasil = listTransaksi.getSumOfNumbersOfDistinctData();//hitung jumlah barang unik (yang sama)
        
        //cetak tabel transaksi barang
        System.out.println("============== Tabel Transaksi Barang ==============");
        System.out.printf("%-12s %-20s %-18s %-10s %s%n",
            "Kode Barang", "Nama Barang", "Harga Satuan", "Jumlah", "Subtotal");
        System.out.println("-----------------------------------------------------------------------");
        
        TransaksiNode transaksi = hasil.getFirst();//ambul node pertama dalam list yang sudah di update
        while (transaksi != null) {//loop utama transaksi
            BarangNode barang = listTransaksi.getListBarang().getFirst();//cari dari node pertama barang
            while (barang != null) {//inner loop (cari semua node barang)
                if (barang.getData().getKode().equals(transaksi.getData().getKode())) {//cek apakah kode barang = kode transaksi
                    int subtotal = barang.getData().getHargaSatuan() * transaksi.getData().getJumlah();//hitung subtotal
                    System.out.printf("%-12s %-20s %-18d %-10d %d%n",//cetak data transaksi
                        transaksi.getData().getKode(),
                        barang.getData().getNama(),
                        barang.getData().getHargaSatuan(),
                        transaksi.getData().getJumlah(),
                        subtotal);
                    break;//keluar dr loop
                }//tutup kruung kurawal if
                barang = barang.getNext();//kalau tdk cocok, pindah node selanjutnya
            }//tutup kurung kurawal inner loop
            transaksi = transaksi.getNext();//setelah satu transaksi selesai, pindah selanjutnya
        }//tutup kurung kurawal outer loop
        
        //cetak total transaksi
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Total Transaksi: " + listTransaksi.getTotalTransaksi());
        System.out.println();
    }//tutup kurung kurawal boid main
}//tutup kurung kurawal class PenjualanMain
