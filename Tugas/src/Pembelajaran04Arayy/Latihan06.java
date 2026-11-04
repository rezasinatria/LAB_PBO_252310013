
package Pembelajaran04Arayy;

import javax.swing.JOptionPane;

public class Latihan06 {

    public static void main(String[] args) {

        // Membuat dua matriks berordo 2x2
        int[][] matriksA = new int[2][2];
        int[][] matriksB = new int[2][2];

        // Input nilai matriks A
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                String input = JOptionPane.showInputDialog(
                    "Masukkan nilai Matriks A [" + i + "][" + j + "]:"
                );

                matriksA[i][j] = Integer.parseInt(input);
            }
        }

        // Input nilai matriks B
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                String input = JOptionPane.showInputDialog(
                    "Masukkan nilai Matriks B [" + i + "][" + j + "]:"
                );

                matriksB[i][j] = Integer.parseInt(input);
            }
        }

        // Menampilkan hasil matriks
        String hasil = "Matriks A:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksA[i][j] + "\t";
            }
            hasil += "\n";
        }

        hasil += "\nMatriks B:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksB[i][j] + "\t";
            }
            hasil += "\n";
        }

        // Menampilkan hasil menggunakan JOptionPane
        JOptionPane.showMessageDialog(null, hasil);
    }
}

