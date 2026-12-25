package com.rezasinatria.pbo.pbo;

import java.awt.Font;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

public class Latihan07 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnHello;
	private JButton btnEveryone;
	private JButton btnIbik;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Latihan07 frame = new Latihan07();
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
	public Latihan07() {
		setTitle("Latihan 07");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 494, 359);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		Font fontJepang = new Font("Yu Gothic UI", Font.PLAIN, 14);
		Font fontThai = new Font("Leelawadee UI", Font.PLAIN, 14);
		UIManager.put("OptionPane.messageFont", fontThai);
		UIManager.put("OptionPane.buttonFont", fontThai);

		btnHello = new JButton("ハロー");
		btnHello.setFont(fontJepang);
		btnHello.setBounds(77, 41, 134, 42);
		contentPane.add(btnHello);

		btnEveryone = new JButton("ทุกคน");
		btnEveryone.setFont(fontThai);
		btnEveryone.setBounds(258, 44, 140, 36);
		contentPane.add(btnEveryone);


	;

		btnIbik = new JButton("IBIK");
		btnIbik.setBounds(167, 122, 134, 36);
		contentPane.add(btnIbik);
	

		// Event klik
		btnHello.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        JLabel pesan = new JLabel("ハロー is a word for 'Hello'");
		        pesan.setFont(fontJepang);
		        JOptionPane.showMessageDialog(Latihan07.this,
		                pesan,
		                "You just click ハロー",
		                JOptionPane.PLAIN_MESSAGE);
		    }
		});

		btnEveryone.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(
						Latihan07.this,
						"ทุกคน is a word for 'Everyone'",
						"You just click ทุกคน",
						JOptionPane.PLAIN_MESSAGE);
			}
		});

		btnIbik.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(
						Latihan07.this,
						"IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
						"You just click IBIK",
						JOptionPane.PLAIN_MESSAGE);
			}
		});

	}

}