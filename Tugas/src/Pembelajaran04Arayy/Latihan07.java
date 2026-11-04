
package Pembelajaran04Arayy;

import javax.swing.JOptionPane;

public class Latihan07 {

    public static void main(String[] args) {

        // Membuat tiga matriks berordo 2x2
        int[][] matriksA = new int[2][2];
        int[][] matriksB = new int[2][2];
        int[][] matriksC = new int[2][2];

        // Input nilai Matriks A
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                String input = JOptionPane.showInputDialog(
                    "Masukkan nilai Matriks A [" + i + "][" + j + "]:"
                );

                matriksA[i][j] = Integer.parseInt(input);
            }
        }

        // Input nilai Matriks B
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                String input = JOptionPane.showInputDialog(
                    "Masukkan nilai Matriks B [" + i + "][" + j + "]:"
                );

                matriksB[i][j] = Integer.parseInt(input);
            }
        }

        // Perhitungan Matriks C = A + B
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                matriksC[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }

        // Menampilkan hasil Matriks A
        String hasil = "Matriks A:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksA[i][j] + "\t";
            }
            hasil += "\n";
        }

        // Menampilkan hasil Matriks B
        hasil += "\nMatriks B:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksB[i][j] + "\t";
            }
            hasil += "\n";
        }

        // Menampilkan hasil Matriks C
        hasil += "\nMatriks C = A + B:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksC[i][j] + "\t";
            }
            hasil += "\n";
        }

        JOptionPane.showMessageDialog(null, hasil);
    }
}
