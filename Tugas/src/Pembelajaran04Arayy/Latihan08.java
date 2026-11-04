
package Pembelajaran04Arayy;

import javax.swing.JOptionPane;

public class Latihan08 {

    public static void main(String[] args) {

        // Membuat array multidimensi
        String[][] data = {
            {"Septian Cahyadi", "Dramaga cantik residence II, Bogor", "+62 899-9506-210"},
            {"Isnan Mulia", "Jl.Manunggal, Bogor", "+62 819-3208-0875"},
            {"Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384"}
        };

        // Membuat field atau judul kolom
        String field[] = {
            "Nama Lengkap",
            "Alamat",
            "No Telp"
        };

        // Menampilkan data array
        String hasil = "DATA BIODATA\n\n";

        for (int i = 0; i < data.length; i++) {

            hasil += "Data ke-" + (i + 1) + "\n";

            for (int j = 0; j < data[i].length; j++) {

                hasil += field[j] + " : " + data[i][j] + "\n";
            }

            hasil += "\n";
        }

        // Menampilkan hasil menggunakan JOptionPane
        JOptionPane.showMessageDialog(null, hasil);
    }
}
