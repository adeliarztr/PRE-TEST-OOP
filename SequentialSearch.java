package src;
public class SequentialSearch {

    // Method sequentialSearch menerima array dan nilai target yang akan dicari
    public int[] sequentialSearch(int[] arr, int target) {
        int steps = 0; // Variabel untuk menghitung jumlah langkah pencarian

        // Melakukan pencarian elemen satu per satu
        for (int i = 0; i < arr.length; i++) {
            steps++; // Menambah jumlah langkah setiap kali perbandingan dilakukan

            // Jika elemen ditemukan
            if (arr[i] == target) {
                // Mengembalikan indeks elemen yang ditemukan dan jumlah langkah yang telah dilakukan
                return new int[] { i, steps };
            }
        }

        // Jika elemen tidak ditemukan, mengembalikan -1 dan jumlah langkah yang telah dilakukan
        return new int[] { -1, arr.length };
    }
}
