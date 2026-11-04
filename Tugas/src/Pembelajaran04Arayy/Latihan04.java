package Pembelajaran04Arayy;

import javax.swing.JOptionPane;

public class Latihan04 {

    public static void main(String[] args) {

        // Input jumlah array
        String jumlah = JOptionPane.showInputDialog(
            "Masukkan jumlah array:"
        );

        int n = Integer.parseInt(jumlah);

        int[] nilai = new int[n];

        // Input nilai array
        for (int i = 0; i < nilai.length; i++) {

            String input = JOptionPane.showInputDialog(
                "Masukkan nilai array index ke-" + i + ":"
            );

            nilai[i] = Integer.parseInt(input);
        }

        // Menentukan nilai terbesar dan terkecil
        int terbesar = nilai[0];
        int terkecil = nilai[0];

        for (int i = 1; i < nilai.length; i++) {

            if (nilai[i] > terbesar) {
                terbesar = nilai[i];
            }

            if (nilai[i] < terkecil) {
                terkecil = nilai[i];
            }
        }

        // Menampilkan hasil array
        String hasil = "Hasil Nilai Array:\n";

        for (int i = 0; i < nilai.length; i++) {
            hasil += "Index ke-" + i + " = " + nilai[i] + "\n";
        }

        hasil += "\nNilai Terbesar = " + terbesar;
        hasil += "\nNilai Terkecil = " + terkecil;

        JOptionPane.showMessageDialog(null, hasil);
    }
}
