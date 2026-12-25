
package Pembelajaran04Arayy;

import javax.swing.JOptionPane;

public class Latihan05 {

    public static void main(String[] args) {

        // Membuat field array
        String field[] = {
            "Nama Lengkap",
            "Alamat",
            "No Telp"
        };

        // Membuat array untuk menyimpan data
        String data[] = new String[field.length];

        // Input data berdasarkan field
        for (int i = 0; i < field.length; i++) {

            data[i] = JOptionPane.showInputDialog(
                "Masukkan " + field[i] + ":"
            );
        }

        // Menampilkan hasil input
        String hasil = "Data Biodata:\n\n";

        for (int i = 0; i < field.length; i++) {

            hasil += field[i] + " : " + data[i] + "\n";
        }

        JOptionPane.showMessageDialog(null, hasil);
    }
}

