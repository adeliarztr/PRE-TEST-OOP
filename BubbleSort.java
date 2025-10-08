package src;
public class BubbleSort {

    // Method bubbleSort menerima array dan jumlah iterasi maksimal
    public int[] bubbleSort(int[] arr, int maxIterations) {
        // Jika jumlah iterasi negatif, kembalikan array tanpa diubah
        if (maxIterations < 0) {
            return arr;
        }

        int n = arr.length;

        // Loop untuk setiap iterasi Bubble Sort
        for (int i = 0; i < n - 1 && i < maxIterations; i++) {
            // Loop untuk membandingkan elemen berdekatan
            for (int j = 0; j < n - i - 1; j++) {
                // Tukar posisi jika elemen kiri lebih besar dari kanan
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Mengembalikan array setelah iterasi selesai
        return arr;
    }
}
