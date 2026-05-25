
package com.sdl.Penjualan.KRS;//nama package

public class ListTransaksi<T> {//inisialisasi class generic ListTransaksi
      private  KRSnode<T> first;//node pertama dari linked list
    private  KRSnode<T> last;//node terakhir dari linked list
    
    
    public  ListTransaksi() {//constructor default
        this.first=null;
        this.last=null;
    }
    /**
    * getter first
    * @return 
    */
    public KRSnode<T> getFirst() {
        return first;
    }
    /**
     * setter first
     * @param first 
     */
    public void setFirst(KRSnode<T> first) {
        this.first = first;
    }
    
    /**
     * method isEmpty() untuk mengeecek apakah list kosong
     * @return 
     */
    public boolean isEmpty() {
        if (this.first == null &&  this.last == null) {
            return true;
        } else {
            return false;
        }
    }
    /**
     * method untuk menambahkan elemen di posisi pertama linked list
     * @param node 
     */
    public void addFirst(T node){
         KRSnode<T> tmp = new  KRSnode<T>(node);
        if (isEmpty()){
            first = tmp;
            last = tmp;
        } else{
            tmp.setNext(first);
            first = tmp;
        }
    }
    /**
     * method menambahkan elemen di posisi terakhir
     * @param node 
     */
    public void addLast(KRSnode<T> node){
        if (isEmpty()){
            first = node;
            last = node;
        } else{
            last.setNext(node);
            last = node;
        }
    }
     /**
      * method untuk menghapus & mengembalikan elemen pertama dari linked list
      * @return 
      */
    public T deleteFirst(){
        // isi senarai baru 1
        if(!isEmpty()){
            // isi senarai baru 1
            if(first == last){
                T temp = first.getData();
                first = null;
                last = null;
                return temp;
            } else{
                // isi senarai lebih 1
                T temp = first.getData();
                first = first.getNext();
                return temp;
            }
        } else{
            // senarai kosong
            return null;
        }
    }
    /**
     * method untuk menghapus & mengembalikan elemen terakhir dari linked list
     * @return 
     */
     public T deleteLast(){
         // isi senarai baru 1
        if(!isEmpty()){
            // isi senarai baru 1
            if(first == last){
                T temp = first.getData();
                first = null;
                last = null;
                return temp;
            } else{
                KRSnode<T> temp = first;
                while(temp.getNext() != last) {
                    temp = temp.getNext();
                }
                T data = last.getData();
                temp.setNext(null);
                last = temp;
                return data;
            }
        } else{
            // senarai kosong
            return null;
        }
    }
     
     /**
      *method untuk mencari elemen dalam linked list yang cocok dengan data yang diberikan
      * menggunakan String.matches()
      * @param data
      * @return 
      */
     public ListTransaksi<T> search(T data) {
        ListTransaksi<T> hasil = new ListTransaksi<T>();
        KRSnode<T> temp = first;
        
        while(temp!= null) {
            String temp1 = temp.getData().toString();
            String temp2 = data.toString();
            if (temp1.matches(temp2))
            {   
                hasil.addFirst(data);
            }
            temp = temp.getNext();
        }
        return hasil;
     }
     /**
      * method untuk menghitung & mengembalikan jumlah elemen dalam linked list
      * @return 
      */
     public int getSize() {
         int hasil =  0;
         KRSnode<T> temp = first;
         while(temp != null) {
             hasil++;
             temp = temp.getNext();
         }
         return hasil;
     }
}//tutup kurung kurawal class
