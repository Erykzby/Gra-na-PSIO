package core.grafika.overlay;

import Efekty.Efekty;
import Efekty.EfektyObserwator;
import obiekty.przedmioty.Ekwipunek;
import Efekty.Efekt;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class UIGracza extends JPanel implements EfektyObserwator {
    private final PanelEkwipunku panelEkwipunku;
    private final Efekty efekty;
    private JProgressBar HPgracza;
    private final int maxHP;
    private int aktualneHP;
    private JPanel panelEfektow;
    private Map<String, ImageIcon> ikonyEfektow = new HashMap<>();
    private JPanel dolnyPasek;

    public UIGracza(int hpgracza, Efekty efekty, Ekwipunek ekwipunek) {
        this.aktualneHP = hpgracza;
        this.maxHP = hpgracza;
        this.panelEkwipunku = new PanelEkwipunku(ekwipunek);

        this.efekty = efekty;
        this.efekty.dodajObserwatora(this);

        setLayout(new BorderLayout()); // potrzebne by mieć kontrolę nad tym gdzie będą się znajdowały poszczegółne
                                       // elementy UI
        setOpaque(false); // przezroczystość ui
        dolnyPasek = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 5)); // deklaracja paska z danymi, ustawienie go by
                                                                         // dodawał dane (HP, ilość przeciwnokow itp) od
                                                                         // lewej do prawej

        panelEfektow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 5));
        dolnyPasek.add(panelEfektow);
        dolnyPasek.add(this.panelEkwipunku);

        dolnyPasek.setOpaque(false); // przezroczystość paska (tak, każdy element musi mieć to powiedziane osobno)
        panelEfektow.setOpaque(false);

        add(dolnyPasek, BorderLayout.SOUTH); // dodanie ustawienie paska na dół ekranu

        dodajPasekHP();
        aktualizuj(hpgracza);
        zaladujIkony();
    }

    public void aktualizuj(int hpgracza) {
        this.aktualneHP = hpgracza;
        this.HPgracza.setString("HP: " + hpgracza + " / " + maxHP);
        this.HPgracza.setValue(aktualneHP);

        double procent = (double) hpgracza / maxHP;
        if (procent > 0.6) {
            HPgracza.setForeground(new Color(0x00D000)); // zielony
        } else if (procent > 0.3) {
            HPgracza.setForeground(new Color(0xC5C500)); // żółty
        } else {
            HPgracza.setForeground(new Color(0xD00000)); // czerwony
        }

        this.panelEkwipunku.aktualizuj();
    }

    @Override
    public void zmienionoEfekt(Efekty efekty) {
        panelEfektow.removeAll();

        for (Efekt efekt : efekty.getAktywneEfekty()) {
            String nazwa = efekt.getClass().getSimpleName();
            ImageIcon ikona = ikonyEfektow.get(nazwa);

            if (ikona != null) {
                JLabel labelIkony = new JLabel(ikona);
                labelIkony.setToolTipText(nazwa); // po najechaniu na ikone wyświetla ten tekst
                panelEfektow.add(labelIkony);
            }
        }
        panelEfektow.revalidate();
        panelEfektow.repaint();
        ;
    }

    private void zaladujIkony() {
        dodajIkone("Spowolnienie", "src/core/grafika/images/efekty/spowolnienie.png");
    }

    public void dodajIkone(String nazwaEfektu, String droga) {
        BufferedImage ikona = pobierzObrazek(droga);
        Image ikonaFormatowana = ikona.getScaledInstance(80, 40, Image.SCALE_SMOOTH);
        ikonyEfektow.put(nazwaEfektu, new ImageIcon(ikonaFormatowana));
    }

    public BufferedImage pobierzObrazek(String droga) {
        try {
            return ImageIO.read(new File(droga));
        } catch (IOException e) {
            System.err.println("błąd");
            return null;
        }
    }

    private void dodajPasekHP() {
        this.HPgracza = new JProgressBar(0, maxHP);
        this.HPgracza.setStringPainted(true);
        this.HPgracza.setBorderPainted(true);
        this.HPgracza.setPreferredSize(new Dimension(200, 50));
        this.HPgracza.setBackground(Color.DARK_GRAY);
        this.HPgracza.setString("HP: " + this.aktualneHP + " / " + maxHP);
        dolnyPasek.add(HPgracza);
    }
}
