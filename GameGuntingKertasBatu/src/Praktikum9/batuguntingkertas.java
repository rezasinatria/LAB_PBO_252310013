package Praktikum9;

import java.awt.EventQueue;

import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class batuguntingkertas extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    // Variabel skor
    private int skorPlayer = 0;
    private int skorComputer = 0;

    
    private JLabel lblSkorPlayer;
    private JLabel lblSkorComputer;
    private JLabel lblPilihanPlayer;
    private JLabel lblPilihanComputer;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					batuguntingkertas frame = new batuguntingkertas();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public batuguntingkertas() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 647, 443);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 128, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel Judul = new JLabel("SUIT BERHADIAH");
		Judul.setFont(new Font("SimSun-ExtB", Font.BOLD, 30));
		Judul.setForeground(new Color(0, 0, 255));
		Judul.setBounds(195, 10, 232, 78);
		contentPane.add(Judul);
		
		JLabel Player = new JLabel("PLAYER");
		Player.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Player.setBounds(55, 89, 78, 12);
		contentPane.add(Player);
		
		JLabel Computer = new JLabel("COMPUTER");
		Computer.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Computer.setBounds(479, 89, 78, 12);
		contentPane.add(Computer);
		
		
		// Button Guntinggg
		JButton btnGunting = new JButton("Gunting");

		btnGunting.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        mainkan("Gunting");

		    }
		});

		btnGunting.setBounds(41, 124, 84, 20);
		contentPane.add(btnGunting);
		
		
		// Button Batuu
		JButton btnBatu = new JButton("Batu");

		btnBatu.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        mainkan("Batu");

		    }
		});

		btnBatu.setBounds(41, 167, 84, 20);
		contentPane.add(btnBatu);
		
		// Button Kertass
		JButton btnKertas = new JButton("Kertas");

		btnKertas.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        mainkan("Kertas");

		    }
		});

		btnKertas.setBounds(41, 216, 84, 20);
		contentPane.add(btnKertas);
		
		JLabel Skor = new JLabel("SKOR");
		Skor.setForeground(new Color(0, 0, 255));
		Skor.setFont(new Font("Tahoma", Font.PLAIN, 16));
		Skor.setBounds(283, 285, 56, 12);
		contentPane.add(Skor);
		
		lblSkorPlayer = new JLabel("0");
		lblSkorPlayer.setFont(new Font("Arial Black", Font.BOLD, 30));
		lblSkorPlayer.setBounds(145, 329, 78, 43);
		contentPane.add(lblSkorPlayer);
		
		lblSkorComputer = new JLabel("0");
		lblSkorComputer.setFont(new Font("Arial Black", Font.BOLD, 30));
		lblSkorComputer.setBounds(433, 329, 78, 43);
		contentPane.add(lblSkorComputer);
		
		lblPilihanPlayer = new JLabel("Your Choice");
		lblPilihanPlayer.setForeground(new Color(0, 128, 0));
		lblPilihanPlayer.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblPilihanPlayer.setBounds(195, 143, 104, 65);
		contentPane.add(lblPilihanPlayer);
		
		lblPilihanComputer = new JLabel("Computer Choice");
		lblPilihanComputer.setForeground(new Color(0, 128, 0));
		lblPilihanComputer.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblPilihanComputer.setBounds(363, 148, 148, 60);
		contentPane.add(lblPilihanComputer);
		
		
		
		

	}

private void mainkan(String pilihanPlayer) {

    // 1. Menyiapkan pilihan komputer
    String[] pilihan = {"Batu", "Kertas", "Gunting"};

    // 2. Mengacak pilihan komputer
    Random random = new Random();
    String pilihanComputer = pilihan[random.nextInt(3)];

    // 3. Menampilkan pilihan
    lblPilihanPlayer.setText(pilihanPlayer);
    lblPilihanComputer.setText(pilihanComputer);

    // 4. Menentukan pemenang
    String hasil;

    if (pilihanPlayer.equals(pilihanComputer)) {

        hasil = "PERMAINAN SERI!";

    } else if (
        (pilihanPlayer.equals("Batu") && pilihanComputer.equals("Gunting")) ||
        (pilihanPlayer.equals("Kertas") && pilihanComputer.equals("Batu")) ||
        (pilihanPlayer.equals("Gunting") && pilihanComputer.equals("Kertas"))
    ) {

        hasil = "PLAYER MENANG!";
        skorPlayer++;

    } else {

        hasil = "COMPUTER MENANG!";
        skorComputer++;

    }

    // 5. Memperbarui skor
    lblSkorPlayer.setText(String.valueOf(skorPlayer));
    lblSkorComputer.setText(String.valueOf(skorComputer));

    // 6. Menampilkan hasil
    JOptionPane.showMessageDialog(
        this,
        hasil,
        "HASIL PERMAINAN",
        JOptionPane.INFORMATION_MESSAGE
    );

}

	
}
