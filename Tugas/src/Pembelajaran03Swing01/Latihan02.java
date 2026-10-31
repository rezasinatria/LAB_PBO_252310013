package Pembelajaran03Swing01;


import javax.swing.JOptionPane;

public class Latihan02 {

    public static void main(String[] args) {

        // Membuat objek Biodata
        Biodata data = new Biodata();

        // Input data menggunakan JOptionPane
        String nama = JOptionPane.showInputDialog("Masukkan Nama Lengkap:");

        String usiaInput = JOptionPane.showInputDialog("Masukkan Usia:");
        int usia = Integer.parseInt(usiaInput);

        String alamat = JOptionPane.showInputDialog("Masukkan Alamat:");

        // Memanggil method simpanData
        data.simpanData(nama, usia, alamat);

        // Menampilkan hasil biodata
        JOptionPane.showMessageDialog(null,
                "BIODATA DIRI\n\n"
                + "Nama Lengkap : " + data.Fullname + "\n"
                + "Usia         : " + data.Usia + " Tahun\n"
                + "Alamat       : " + data.Alamat);

    }
}