package Pembelajaran04Arayy;



import javax.swing.JOptionPane;

public class Latihan03	 {

    public static void main(String[] args) {

        // Input jumlah array
        String jumlah = JOptionPane.showInputDialog(
            "Masukkan jumlah array:"
        );

        int n = Integer.parseInt(jumlah);

        // Membuat array sesuai jumlah yang diinput
        int[] nilai = new int[n];

        // Input nilai array
        for (int i = 0; i < nilai.length; i++) {

            String input = JOptionPane.showInputDialog(
                "Masukkan nilai array index ke-" + i + ":"
            );

            nilai[i] = Integer.parseInt(input);
        }

        // Menampilkan hasil array
        String hasil = "Hasil Nilai Array:\n";

        for (int i = 0; i < nilai.length; i++) {
            hasil += "Index ke-" + i + " = " + nilai[i] + "\n";
        }

        JOptionPane.showMessageDialog(null, hasil);
    }
}
