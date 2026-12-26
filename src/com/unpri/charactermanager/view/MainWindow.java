package com.unpri.charactermanager.view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import com.unpri.charactermanager.model.Character;
import javax.swing.Box;
import javax.swing.BoxLayout;
import com.unpri.charactermanager.model.CharacterType;

public class MainWindow extends JFrame {

    private ArrayList<Character> characterList;
    private double averageLevel;
    private static final int HIGH_LEVEL_THRESHOLD = 5;   // batas level tinggi
    private static final String APP_VERSION = "v0.5";   // satu sumber untuk judul dan bar status

    public MainWindow(ArrayList<Character> characterList, double averageLevel) {
        super("Character Manager " + APP_VERSION);
        this.characterList = characterList;
        this.averageLevel = averageLevel;

        initComponents();

        pack();
        setMinimumSize(new Dimension(560, 380));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        getContentPane().setBackground(AppTheme.BG_MAIN);
        setLayout(new BorderLayout());

        add(createNorthPanel(), BorderLayout.NORTH);
        add(createListArea(), BorderLayout.CENTER);
        add(createLegendPanel(), BorderLayout.EAST);
        add(createStatusPanel(), BorderLayout.SOUTH);
    }

    /** NORTH: judul di kiri, jumlah karakter di kanan. */
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BG_MAIN);
        header.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));

        JLabel title = new JLabel("Character Manager");
        title.setFont(AppTheme.FONT_TITLE);
        title.setForeground(AppTheme.TEXT_MAIN);

        JLabel count = new JLabel(characterList.size() + " karakter");
        count.setFont(AppTheme.FONT_BODY);
        count.setForeground(AppTheme.GOLD);

        header.add(title, BorderLayout.WEST);
        header.add(count, BorderLayout.EAST);
        return header;
    }

        /** CENTER: kartu karakter di dalam JScrollPane. */
    private JScrollPane createListArea() {
        JPanel cards = new JPanel(new GridLayout(0, 1, 0, 8));
        cards.setBackground(AppTheme.BG_MAIN);
        for (Character c : characterList) {
            cards.add(createCharacterLabel(c));
        }

        JPanel holder = new JPanel(new BorderLayout());
        holder.setBackground(AppTheme.BG_MAIN);
        holder.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 8));
        holder.add(cards, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(holder);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BG_MAIN);
        scroll.setPreferredSize(new Dimension(460, 280));
        return scroll;
    }

    /** Satu kartu karakter (versi Sprint 4). */
    private JLabel createCharacterLabel(Character c) {
        String info = c.getName() + " | " + c.getType()
                    + " | Lv." + c.getLevel()
                    + " | HP:" + c.getHitPoints()
                    + " | ATK:" + c.getAttackPower();

        JLabel lbl = new JLabel(info);

        boolean highLevel = c.getLevel() >= HIGH_LEVEL_THRESHOLD;
        Color textColor = highLevel ? AppTheme.GOLD : AppTheme.TEXT_LIGHT;

        lbl.setFont(highLevel ? AppTheme.FONT_BODY.deriveFont(Font.BOLD) : AppTheme.FONT_BODY);
        lbl.setForeground(textColor);
        lbl.setBackground(AppTheme.colorFor(c.getType()));
        lbl.setOpaque(true);
        lbl.setBorder(AppTheme.borderFor(c.getType()));
        lbl.setToolTipText("<html>" + AppTheme.describe(c.getType())
                + "<br>HP: " + c.getHitPoints()
                + " | ATK: " + c.getAttackPower() + "</html>");
        lbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return lbl;
    }

        /** EAST: legenda warna per role, ditumpuk vertikal. */
    private JPanel createLegendPanel() {
        JPanel legend = new JPanel();
        legend.setLayout(new BoxLayout(legend, BoxLayout.Y_AXIS));
        legend.setBackground(AppTheme.BG_MAIN);
        legend.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 16));

        JLabel head = new JLabel("Legenda Role");
        head.setFont(AppTheme.FONT_BODY.deriveFont(Font.BOLD));
        head.setForeground(AppTheme.TEXT_MAIN);
        legend.add(head);
        legend.add(Box.createVerticalStrut(8));

        for (CharacterType type : CharacterType.values()) {
            JLabel chip = new JLabel(type.name());
            chip.setOpaque(true);
            chip.setBackground(AppTheme.colorFor(type));
            chip.setForeground(AppTheme.TEXT_LIGHT);
            chip.setFont(AppTheme.FONT_MONO);
            chip.setBorder(AppTheme.CARD_BORDER);
            chip.setToolTipText(AppTheme.describe(type));
            legend.add(chip);
            legend.add(Box.createVerticalStrut(6));
        }
        legend.add(Box.createVerticalGlue());
        return legend;
    }

            /** SOUTH: teks status di kiri, versi aplikasi di kanan. */
    private JPanel createStatusPanel() {
        JPanel status = new JPanel(new BorderLayout());
        status.setBackground(AppTheme.BG_STATUS);
        status.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));

        JLabel lbl = new JLabel("Total: " + characterList.size() + " karakter  |  Rata-rata Level: "
                + String.format("%.1f", averageLevel) + "  |  Siap");
        lbl.setFont(AppTheme.FONT_MONO);
        lbl.setForeground(AppTheme.TEXT_MUTED);

        JLabel version = new JLabel(APP_VERSION);
        version.setFont(AppTheme.FONT_MONO);
        version.setForeground(AppTheme.TEXT_MUTED);

        status.add(lbl, BorderLayout.WEST);
        status.add(version, BorderLayout.EAST);
        return status;
    }

        /** NORTH: header di atas, panel statistik 2x2 di bawahnya. */
    private JPanel createNorthPanel() {
        JPanel north = new JPanel(new BorderLayout());
        north.setBackground(AppTheme.BG_MAIN);
        north.add(createHeaderPanel(), BorderLayout.NORTH);
        north.add(createStatsPanel(), BorderLayout.CENTER);
        return north;
    }

    /** Panel statistik GridLayout 2x2: total dan jumlah karakter per role. */
    private JPanel createStatsPanel() {
        JPanel stats = new JPanel(new GridLayout(2, 2, 8, 8));
        stats.setBackground(AppTheme.BG_MAIN);
        stats.setBorder(BorderFactory.createEmptyBorder(0, 16, 8, 16));

        stats.add(createStatChip("Total: " + characterList.size(), AppTheme.BG_STATUS));
        for (CharacterType type : CharacterType.values()) {
            stats.add(createStatChip(type.name() + ": " + countByType(type),
                                     AppTheme.colorFor(type)));
        }
        return stats;
    }

    /** Satu kotak statistik. */
    private JLabel createStatChip(String text, Color background) {
        JLabel chip = new JLabel(text, SwingConstants.CENTER);
        chip.setOpaque(true);
        chip.setBackground(background);
        chip.setForeground(AppTheme.TEXT_LIGHT);
        chip.setFont(AppTheme.FONT_MONO);
        chip.setBorder(AppTheme.CARD_BORDER);
        return chip;
    }

    /** Menghitung karakter per role, hanya untuk ditampilkan. */
    private int countByType(CharacterType type) {
        int total = 0;
        for (Character c : characterList) {
            if (c.getType() == type) {
                total++;
            }
        }
        return total;
    }
}