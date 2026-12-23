package core.grafika;

import core.Mapa;
import core.Mysz;
import core.Settings;
import core.grafika.panele.PanelGry;
import core.grafika.panele.PanelMenu;
import core.grafika.panele.PanelStatystyka;
import core.grafika.panele.UIPanel;
import core.Klawiatura;

import javax.swing.*;
import java.awt.*;

public class Ekran extends JPanel {
    private final Mapa mapa;
    private final SilnikGraficzny silnikGraficzny = new SilnikGraficzny();
    private final UIGracza UI;
    private final Timer timer;

    public Ekran() {
        this.mapa = new Mapa();

        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setLayout(new BorderLayout());
        this.setFocusable(true);

        this.addKeyListener(mapa.getGracz());
        this.addMouseListener(mapa.getGracz());
        this.addMouseListener(new Mysz(silnikGraficzny));
        this.addKeyListener(new Klawiatura(this));

        UIPanel panelMenu = new PanelMenu(this);
        UIPanel panelGry = new PanelGry(mapa.getGracz(), mapa.getPrzeciwnicy(), mapa.getPociski(), mapa.getPrzeszkody());
        UIPanel panelStatystyki = new PanelStatystyka(this);

        silnikGraficzny.dodajPanel("gra", panelGry);
        silnikGraficzny.dodajPanel("menu", panelMenu);
        silnikGraficzny.dodajPanel("statystyka", panelStatystyki);
        silnikGraficzny.zmienPanel("menu");

        timer = new Timer(16, e -> {
            mapa.update();
            sprawdzStanGry();
            repaint();
        });
        timer.start();

        UI = new UIGracza(mapa.getGracz().GetHP());
        this.add(UI, BorderLayout.CENTER);
        UI.setVisible(false);

    }

    private void sprawdzStanGry() {
        if (!mapa.czyCzyGraAktywna()) {
            return;
        }

        UI.aktualizuj(mapa.getGracz().GetHP());

        if (mapa.czyPrzegrana()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over, you died");
        } else if (mapa.czyWygrana()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "You won");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        silnikGraficzny.rysuj((Graphics2D) g);
    }

    public void startGry() {
        mapa.setCzyGraAktywna(true);
        UI.setVisible(true);
        silnikGraficzny.zmienPanel("gra");
        repaint();
    }

    public void pokazMenu() {
        mapa.setCzyGraAktywna(false);
        UI.setVisible(false);
        silnikGraficzny.zmienPanel("menu");
        repaint();
    }

    public SilnikGraficzny getSilnikGraficzny() {
        return silnikGraficzny;
    }

    public Mapa getMapa() {
        return mapa;
    }
}