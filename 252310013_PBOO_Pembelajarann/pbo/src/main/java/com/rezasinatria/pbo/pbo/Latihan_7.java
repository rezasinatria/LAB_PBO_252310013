package com.rezasinatria.pbo.pbo;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Latihan_7 extends JFrame {

    private static final String BTN_HELLO = "สวัสดี";
    private static final String BTN_EVERYONE = "ทุกคน";
    private static final String BTN_IBIK = "IBIK";

    public Latihan_7() {
        setTitle("Latihan 01");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel atas: dua button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnHello = new JButton(BTN_HELLO);
        JButton btnEveryone = new JButton(BTN_EVERYONE);
        topPanel.add(btnHello);
        topPanel.add(btnEveryone);

        // Panel bawah: button IBIK
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnIbik = new JButton(BTN_IBIK);
        bottomPanel.add(btnIbik);

        add(topPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.CENTER);

        // Event handler
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String source = ((JButton) e.getSource()).getText();
                String pesan;

                switch (source) {
                    case BTN_HELLO:
                        pesan = BTN_HELLO + " is a word for 'Hello'";
                        break;
                    case BTN_EVERYONE:
                        pesan = BTN_EVERYONE + " is a word for 'Everyone'";
                        break;
                    case BTN_IBIK:
                        pesan = "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'";
                        break;
                    default:
                        pesan = "Tidak dikenal";
                }

                JOptionPane.showMessageDialog(
                        Latihan_7.this,
                        pesan,
                        "You just click " + source,
                        JOptionPane.PLAIN_MESSAGE
                );
            }
        };

        btnHello.addActionListener(listener);
        btnEveryone.addActionListener(listener);
        btnIbik.addActionListener(listener);

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan_7().setVisible(true));
    }
}