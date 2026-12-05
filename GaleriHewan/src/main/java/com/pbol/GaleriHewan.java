package com.pbol;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class GaleriHewan extends JFrame {
    public GaleriHewan() {
        super("Galeri Hewan");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        JPanel areaKonten = new JPanel(new BorderLayout(12, 12));
        areaKonten.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel areaTengah = new JPanel(new GridLayout(1, 3, 12, 12));
        areaTengah.setBackground(Color.WHITE);
        areaTengah.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        areaTengah.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk","Guk Guk!"));
        areaTengah.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow","Meow Meow!"));
        areaTengah.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt","Ciittt Cittt!"));

        areaKonten.add(areaTengah, BorderLayout.CENTER);
        add(areaKonten, BorderLayout.CENTER);

        JButton tombolSapaMereka = new JButton("Sapa Mereka!");

        tombolSapaMereka.setFont(tombolSapaMereka.getFont().deriveFont(Font.BOLD, 16f));
        tombolSapaMereka.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        tombolSapaMereka.addActionListener(event -> JOptionPane.showMessageDialog(this,
                "Halo teman-teman kecil!\n" + "Anjing: Guk Guk!\n" + "Kucing: Meow Meow!\n" + "Hamster: Ciittt Cittt!",
                "Sapaan Terkirim",
                JOptionPane.INFORMATION_MESSAGE));
        add(tombolSapaMereka, BorderLayout.SOUTH);

        setJMenuBar(buatMenuBar());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                konfirmasiKeluar();
            }
        });

        setSize(new Dimension(750, 480));
        setLocationRelativeTo(null);
    }

    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        JPanel kartu = new JPanel(new GridBagLayout());
        kartu.setBackground(Color.WHITE);

        JLabel labelGambar = new JLabel();
        labelGambar.setHorizontalAlignment(JLabel.CENTER);
        labelGambar.setVerticalAlignment(JLabel.CENTER);
        labelGambar.setPreferredSize(new Dimension(190, 190));
        labelGambar.setBackground(new Color(238, 238, 238));
        labelGambar.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));

        URL lokasiGambar = getClass().getResource("/" + namaFile);

        if (lokasiGambar == null) {
            labelGambar.setOpaque(true);
            labelGambar.setText("[" + namaFile + " tidak ditemukan]");
        } else {
            try {
                BufferedImage gambarAsli = ImageIO.read(lokasiGambar);

                if (gambarAsli == null) {
                    labelGambar.setOpaque(true);
                    labelGambar.setText("[" + namaFile + " tidak ditemukan]");
                } else {
                    int lebarAsli = gambarAsli.getWidth();
                    int tinggiAsli = gambarAsli.getHeight();

                    double faktorSkala = Math.min(
                            190.0 / lebarAsli,
                            190.0 / tinggiAsli
                    );

                    int lebarBaru = (int) Math.round(lebarAsli * faktorSkala);
                    int tinggiBaru = (int) Math.round(tinggiAsli * faktorSkala);

                    Image gambarSkala = gambarAsli.getScaledInstance(
                            lebarBaru,
                            tinggiBaru,
                            Image.SCALE_SMOOTH
                    );

                    labelGambar.setIcon(new ImageIcon(gambarSkala));
                }
            } catch (IOException exception) {
                labelGambar.setOpaque(true);
                labelGambar.setText("[" + namaFile + " tidak ditemukan]");
            }
        }

        JLabel labelSuara = new JLabel(suara, JLabel.CENTER);
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD, 16f));
        Color warnaAwal = labelSuara.getForeground();

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                labelGambar.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(suara + "!");
                labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent event) {
                labelGambar.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
                labelSuara.setForeground(warnaAwal);
                labelSuara.setText(suara);
                labelGambar.setCursor(Cursor.getDefaultCursor());
            }

            @Override
            public void mouseClicked(MouseEvent event) {
                JOptionPane.showMessageDialog(
                        GaleriHewan.this,
                        namaHewan + " berkata: " + sapaan,
                        "Sapa " + namaHewan,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 10, 0);
        kartu.add(labelGambar, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        kartu.add(labelSuara, gbc);

        return kartu;
    }

    private JMenuBar buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        JMenuItem itemSapaSemuaHewan = new JMenuItem("Sapa Semua Hewan");

        itemSapaSemuaHewan.addActionListener(event -> JOptionPane.showMessageDialog(
                this,
                "Semua hewan senang disapa olehmu!",
                "Message",
                JOptionPane.INFORMATION_MESSAGE));

        JMenuItem itemKeluar = new JMenuItem("Keluar");

        itemKeluar.addActionListener(event -> konfirmasiKeluar());
        menuFile.add(itemSapaSemuaHewan);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");

        itemCaraInteraksi.addActionListener(event -> JOptionPane.showMessageDialog(
                this,
                "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE));
        menuBantuan.add(itemCaraInteraksi);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        return menuBar;
    }

    private void konfirmasiKeluar() {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (pilihan == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception exception) {
                System.err.println("Look and Feel sistem tidak dapat diterapkan: " + exception.getMessage());
            }
            new GaleriHewan().setVisible(true);
        });
    }
}
