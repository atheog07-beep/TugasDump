
package com.sdl.Penjualan;//nama package

public class PenjualanMain {//inisialisasi class PenjualanMain
    public static void main(String[] args) {//titik awal atau entry program
        ListTransaksi listTransaksi = new ListTransaksi();//buat objek ListTransaksi
        listTransaksi.getListBarang().add(new BarangNode(new Barang("1","Aqua 550ml", 3000), null));//mengambil listBarang dari listTransaksi, lalu menambahkan 2 node barang
        listTransaksi.getListBarang().add(new BarangNode(new Barang("2", "Teh pucuk 550 ml", 5000), null));//mengambil listBarang dari listTransaksi, lalu menambahkan 2 node barang
        
        listTransaksi.getListBarang().cetakData();//cetal tabel barang
        //tambahkan 4 data transaksi ke listTransaksi
        listTransaksi.add(new TransaksiNode(new Transaksi("1", 3), null));//kode barang + jumlah beli
        listTransaksi.add(new TransaksiNode(new Transaksi("2", 6), null));
        listTransaksi.add(new TransaksiNode(new Transaksi("1", 7), null));
        listTransaksi.add(new TransaksiNode(new Transaksi("2", 18), null));
        
        //cetak tabel transaksi barang
        System.out.println("============== Tabel Transaksi Barang ==============");
        System.out.printf("%-12s %-20s %-18s %-10s %s%n",
            "Kode Barang", "Nama Barang", "Harga Satuan", "Jumlah", "Subtotal");
        System.out.println("-----------------------------------------------------------------------");
 
        TransaksiNode transaksi = listTransaksi.getFirst();//ambul node pertama dalam list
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
