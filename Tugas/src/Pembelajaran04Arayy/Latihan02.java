package Pembelajaran04Arayy;

public class Latihan02 {

    public static void main(String[] args) {

        int[] nilai = new int[5];

        // Mengisi nilai array menggunakan looping
        for (int i = 0; i < nilai.length; i++) {
            nilai[i] = (i + 1) * 10;
        }

        // Mencetak nilai array
        System.out.println("Data Nilai Array:");

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Index ke-" + i + " = " + nilai[i]);
        }
    }
}
