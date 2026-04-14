public class ClassMethod {

    // ===================== REKURSIF =====================

    // Faktorial: n! = n * (n-1) * ... * 1
    // faktorial(5) = 120
    public int faktorial(int n) {
        if (n == 0) return 1;
        else
            return n * faktorial(n-1);
    }

    // Fibonacci ke-n (0, 1, 1, 2, 3, 5, 8, ...)
    // fibonacci(6) = 8
    public int fibonacci(int n) {
        // TODO: isi di sini
        if (n == 0 ) return 0;
        if (n == 1 ) return 1;
            
        else
            return fibonacci(n-2)+fibonacci(n-1);
    }

    // ===================== SORTING =====================

    // Bubble Sort - urutkan array ascending
    public int[] bubbleSort(int[] arr) {
        // TODO: isi di sini
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }

    // Selection Sort - urutkan array ascending
    public int[] selectionSort(int[] arr) {
        int minIdx = 0;
        for (int i = 0; i < arr.length -1; i++) {
            minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if  (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
                
            }
            int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
        }
        return arr;
    }

    // Insertion Sort - urutkan array ascending
    public int[] insertionSort(int[] arr) {
        // TODO: isi di sini
        return arr;
    }

    // ===================== SEARCHING =====================

    // Sequential Search - kembalikan index elemen, -1 jika tidak ditemukan
    public int sequentialSearch(int[] arr, int target) {
        // TODO: isi di sini
        for (int i = 0; i < arr.length; i++) {
            double d = arr[i];
            if (d == target) {
                return i;
            }
        }
        return -1;
    }

    // Binary Search - array HARUS terurut, kembalikan index, -1 jika tidak ditemukan
    public int binarySearch(int[] arr, int target) {
        // TODO: isi di sini
        int awal = 0;
        int akhir = arr.length - 1;
        while (awal <= akhir) {
            int mid = (awal + akhir) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                akhir = mid- 1;
            } else {
                awal = mid + 1;
            }
        }
                
        return -1;
    }

    // Interpolation Search - array HARUS terurut & merata, kembalikan index, -1 jika tidak ditemukan
    public int interpolationSearch(int[] arr, int target) {
        // TODO: isi di sini
        return -1;
    }
}
