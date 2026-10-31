package Pembelajaran03Swing01;



import javax.swing.JOptionPane;

public class Latihan03 {

    public static void main(String[] args) {

        // Membuat objek Biodata
        Biodata data = new Biodata();

        String nama;
        String usiaInput;
        String alamat;
        int usia;

        // Validasi Fullname
        while (true) {
            nama = JOptionPane.showInputDialog("Masukkan Nama Lengkap:");

            if (nama == null) {
                return;
            }

            if (nama.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Field fullname tidak boleh kosong",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                break;
            }
        }

        // Validasi Usia
        while (true) {
            usiaInput = JOptionPane.showInputDialog("Masukkan Usia:");

            if (usiaInput == null) {
                return;
            }

            if (usiaInput.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Field usia tidak boleh kosong",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    usia = Integer.parseInt(usiaInput);
                    break;

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null,
                            "Isian usia harus angka",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        // Validasi Alamat
        while (true) {
            alamat = JOptionPane.showInputDialog("Masukkan Alamat:");

            if (alamat == null) {
                return;
            }

            if (alamat.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Field alamat tidak boleh kosong",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

            } else if (alamat.trim().length() < 10) {
                JOptionPane.showMessageDialog(null,
                        "Masukan alamat minimum 10 karakter",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                break;
            }
        }

        // Menyimpan data ke class Biodata
        data.simpanData(nama, usia, alamat);

        // Menampilkan hasil biodata
        JOptionPane.showMessageDialog(null,
                "BIODATA DIRI\n\n"
                + "Nama Lengkap : " + data.Fullname + "\n"
                + "Usia         : " + data.Usia + " Tahun\n"
                + "Alamat       : " + data.Alamat,
                "Informasi Biodata",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

