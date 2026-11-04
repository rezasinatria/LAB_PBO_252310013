
package Pembelajaran04Arayy;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan10 {

    public static void main(String[] args) {

        // Membuat field array
        String field[] = {
            "Nama Lengkap",
            "Alamat",
            "No Telp"
        };

        // Membuat ArrayList
        ArrayList<String> data = new ArrayList<>();

        // Input data menggunakan JOptionPane
        for (int i = 0; i < field.length; i++) {

            String input = JOptionPane.showInputDialog(
                "Masukkan " + field[i] + ":"
            );

            data.add(input);
        }

        // Menampilkan hasil input
        String hasil = "DATA BIODATA:\n\n";

        for (int i = 0; i < data.size(); i++) {

            hasil += field[i] + " : " + data.get(i) + "\n";
        }

        // Menampilkan hasil menggunakan JOptionPane
        JOptionPane.showMessageDialog(null, hasil);
    }
}
