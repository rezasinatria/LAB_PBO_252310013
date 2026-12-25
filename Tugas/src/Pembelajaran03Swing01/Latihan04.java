package Pembelajaran03Swing01;



import javax.swing.JOptionPane;

public class Latihan04 {

    public static void main(String[] args) {

        Biodata data = new Biodata();

        // Perulangan utama aplikasi
        while (true) {

            String nama;
            String usiaInput;
            String alamat;
            int usia;

            // Input Fullname
            while (true) {

                nama = JOptionPane.showInputDialog(
                        "Masukkan Nama Lengkap:");

                if (nama == null) {

                    int pilihan = JOptionPane.showConfirmDialog(
                            null,
                            "Apakah anda ingin keluar ?",
                            "Konfirmasi",
                            JOptionPane.YES_NO_OPTION);

                    if (pilihan == JOptionPane.YES_OPTION) {
                        return;
                    }

                    continue;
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

            // Input Usia
            while (true) {

                usiaInput = JOptionPane.showInputDialog(
                        "Masukkan Usia:");

                if (usiaInput == null) {

                    int pilihan = JOptionPane.showConfirmDialog(
                            null,
                            "Apakah anda ingin keluar ?",
                            "Konfirmasi",
                            JOptionPane.YES_NO_OPTION);

                    if (pilihan == JOptionPane.YES_OPTION) {
                        return;
                    }

                    continue;
                }

                if (usiaInput.trim().isEmpty()) {

                    JOptionPane.showMessageDialog(null,
                            "Field usia tidak boleh kosong",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                } else {

                    try {
                        usia = Integer.parseInt(usiaInput.trim());
                        break;

                    } catch (NumberFormatException e) {

                        JOptionPane.showMessageDialog(null,
                                "Isian usia harus angka",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }

            // Input Alamat
            while (true) {

                alamat = JOptionPane.showInputDialog(
                        "Masukkan Alamat:");

                if (alamat == null) {

                    int pilihan = JOptionPane.showConfirmDialog(
                            null,
                            "Apakah anda ingin keluar ?",
                            "Konfirmasi",
                            JOptionPane.YES_NO_OPTION);

                    if (pilihan == JOptionPane.YES_OPTION) {
                        return;
                    }

                    continue;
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

            // Menyimpan data
            data.simpanData(nama, usia, alamat);

            // Menampilkan seluruh biodata
            JOptionPane.showMessageDialog(null,
                    "BIODATA DIRI\n\n"
                    + "Nama Lengkap : " + data.Fullname + "\n"
                    + "Usia         : " + data.Usia + " Tahun\n"
                    + "Alamat       : " + data.Alamat,
                    "Informasi Biodata",
                    JOptionPane.INFORMATION_MESSAGE);

            // Konfirmasi keluar setelah menampilkan biodata
            int pilihan = JOptionPane.showConfirmDialog(
                    null,
                    "Apakah anda ingin keluar ?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);

            if (pilihan == JOptionPane.YES_OPTION) {
                break;
            }

            // Jika NO, perulangan utama dimulai kembali
        }
    }
}

