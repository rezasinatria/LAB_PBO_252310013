package Quiz1;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Remedial {

    public static void main(String[] args) {

        ArrayList<Double> nilai = new ArrayList<>();

        int jumlah = Integer.parseInt(
            JOptionPane.showInputDialog("Masukkan jumlah nilai:")
        );

        double total = 0;

        for (int i = 0; i < jumlah; i++) {

            double angka = Double.parseDouble(
                JOptionPane.showInputDialog(
                    "Masukkan nilai ke-" + (i + 1) + ":"
                )
            );

            nilai.add(angka);
            total += angka;
        }

        double rataRata = total / jumlah;

        JOptionPane.showMessageDialog(
            null,
            "Nilai yang diinput: " + nilai +
            "\nTotal nilai: " + total +
            "\nRata-rata: " + rataRata
        );
    }
}

		
