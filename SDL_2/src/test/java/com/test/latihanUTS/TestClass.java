import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestClass {

    ClassMethod cm = new ClassMethod();

    // ===================== TEST REKURSIF =====================

    @Test
    public void testFaktorial() {
        assertEquals(1,   cm.faktorial(0));  // 0! = 1
        assertEquals(1,   cm.faktorial(1));  // 1! = 1
        assertEquals(6,   cm.faktorial(3));  // 3! = 6
        assertEquals(120, cm.faktorial(5));  // 5! = 120
        assertEquals(720, cm.faktorial(6));  // 6! = 720
    }

    @Test
    public void testFibonacci() {
        assertEquals(0,  cm.fibonacci(0));  // fib(0) = 0
        assertEquals(1,  cm.fibonacci(1));  // fib(1) = 1
        assertEquals(1,  cm.fibonacci(2));  // fib(2) = 1
        assertEquals(5,  cm.fibonacci(5));  // fib(5) = 5
        assertEquals(8,  cm.fibonacci(6));  // fib(6) = 8
        assertEquals(13, cm.fibonacci(7));  // fib(7) = 13
    }

    // ===================== TEST SORTING =====================

    @Test
    public void testBubbleSort() {
        assertArrayEquals(
            new int[]{1, 3, 5, 8},
            cm.bubbleSort(new int[]{5, 3, 8, 1})
        );
        assertArrayEquals(
            new int[]{2, 4, 6, 9},
            cm.bubbleSort(new int[]{9, 4, 2, 6})
        );
        assertArrayEquals(
            new int[]{1, 2, 3},
            cm.bubbleSort(new int[]{1, 2, 3})  // sudah terurut
        );
        assertArrayEquals(
            new int[]{1},
            cm.bubbleSort(new int[]{1})         // 1 elemen
        );
    }

    @Test
    public void testSelectionSort() {
        assertArrayEquals(
            new int[]{1, 3, 5, 8},
            cm.selectionSort(new int[]{5, 3, 8, 1})
        );
        assertArrayEquals(
            new int[]{2, 4, 6, 9},
            cm.selectionSort(new int[]{9, 4, 2, 6})
        );
        assertArrayEquals(
            new int[]{1, 2, 3},
            cm.selectionSort(new int[]{3, 2, 1})  // terbalik
        );
        assertArrayEquals(
            new int[]{5},
            cm.selectionSort(new int[]{5})          // 1 elemen
        );
    }

    

    // ===================== TEST SEARCHING =====================

    @Test
    public void testSequentialSearch() {
        int[] arr = {5, 3, 8, 1, 9, 2};

        assertEquals(0,  cm.sequentialSearch(arr, 5));  // ada di index 0
        assertEquals(2,  cm.sequentialSearch(arr, 8));  // ada di index 2
        assertEquals(5,  cm.sequentialSearch(arr, 2));  // ada di index 5
        assertEquals(-1, cm.sequentialSearch(arr, 7));  // tidak ada
        assertEquals(-1, cm.sequentialSearch(arr, 99)); // tidak ada
    }

    @Test
    public void testBinarySearch() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13}; // HARUS terurut

        assertEquals(0,  cm.binarySearch(arr, 1));   // index 0
        assertEquals(3,  cm.binarySearch(arr, 7));   // index 3
        assertEquals(6,  cm.binarySearch(arr, 13));  // index 6
        assertEquals(-1, cm.binarySearch(arr, 4));   // tidak ada
        assertEquals(-1, cm.binarySearch(arr, 99));  // tidak ada
    }

    
}
