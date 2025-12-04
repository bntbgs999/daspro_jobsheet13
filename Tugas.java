import java.util.Scanner;

public class Tugas {

    // Fungsi rekursif untuk menjumlahkan array angka
    static int sumRekursif(int[] data, int index) {
        if (index == data.length) {
            return 0;   // base case
        } else {
            return data[index] + sumRekursif(data, index + 1); // recursion call
        }
    }

    // Fungsi iteratif untuk menjumlahkan array angka
    static int sumIteratif(int[] data) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int N = sc.nextInt();

        int[] data = new int[N];

        // Input angka dari user
        for (int i = N - 1; i >= 0; i--) {
            System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
            data[i] = sc.nextInt();
        }

        // Hitung total (rekursif)
        int totalRekursif = sumRekursif(data, 0);

        // Output sesuai contoh
        System.out.println("Total dari " + N + " angka yang dimasukkan adalah: " + totalRekursif);
    }
}
