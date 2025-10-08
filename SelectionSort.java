package src;
public class SelectionSort {

    // Method selectionSort menerima array dan jumlah iterasi maksimal
    public int[] selectionSort(int[] arr, int maxIterations) {
        // Jika jumlah iterasi negatif, kembalikan array tanpa diubah
        if (maxIterations < 0) {
            return arr;
        }

        int n = arr.length;

        // Loop untuk setiap iterasi selection sort
        for (int i = 0; i < n - 1 && i < maxIterations; i++) {
            int minIndex = i; // Menyimpan indeks elemen terkecil

            // Loop untuk mencari elemen terkecil di sisa array
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // Update indeks elemen terkecil
                }
            }

            // Tukar posisi elemen terkecil dengan elemen ke-i
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        // Mengembalikan array setelah proses selection sort selesai
        return arr;
    }
}

