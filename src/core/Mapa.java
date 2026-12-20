package core;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;

import core.grafika.*;
import core.grafika.panele.PanelGry;
import core.grafika.panele.PanelMenu;
import core.grafika.panele.PanelStatystyka;
import core.grafika.panele.UIPanel;
import istoty.*;
import obiekty.bronie.*;

public class Mapa extends JPanel {
    private boolean czyGraAktywna = false;
    protected Gracz gracz;
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    private ArrayList<Przeciwnik> przeciwnicy;
    private SilnikFizyczny silnikfizyczny = new SilnikFizyczny();
    private SilnikGraficzny silnikgraficzny = new SilnikGraficzny();
    private Timer timer;
    private UIGracza UI;
    private UIPanel panelGry;
    private UIPanel panelMenu;
    private UIPanel panelStatystyki;
    private KonstruktorIstot konstruktorIstot;

    public Mapa() {
        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setBackground(Color.LIGHT_GRAY);
        this.setLayout(new BorderLayout());

        this.konstruktorIstot = new KonstruktorIstot();

        this.gracz = konstruktorIstot.stworzGracza();
        this.przeciwnicy = konstruktorIstot.stworzSnajpera(3);
        this.przeciwnicy.addAll(konstruktorIstot.stworzStrzelca(1));

        UI = new UIGracza(gracz.GetHP());
        this.add(UI, BorderLayout.CENTER);
        UI.setVisible(false);

        this.setFocusable(true);


        this.addKeyListener(gracz);
        this.addMouseListener(gracz);
        this.addMouseListener(new Mysz(silnikgraficzny));

        panelMenu = new PanelMenu(this::startGry);
        panelGry = new PanelGry(gracz, przeciwnicy, pociski);
        panelStatystyki = new PanelStatystyka();
        this.silnikgraficzny.dodajPanel("gra", panelGry);
        this.silnikgraficzny.dodajPanel("menu", panelMenu);
        this.silnikgraficzny.dodajPanel("statystyka", panelStatystyki);
        this.silnikgraficzny.zmienPanel("menu"); // startujemy w menu

        timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        silnikgraficzny.rysuj(g);
    }

    public void update() {

        if (!czyGraAktywna) {
            return;
        }

        if(gracz.CzyZyje && przeciwnicy.size() > 0) {//pętla korekt ruchu przeciwnika
            silnikfizyczny.update(gracz, przeciwnicy);

            Pocisk p = gracz.pobierzPociskDoWystrzelenia();
            if (p != null) { // jakiś pocisk został wystrzelony
                pociski.add(p);
            }

            for (Przeciwnik przeciwnik : przeciwnicy) {
                przeciwnik.update(gracz);

                Pocisk p2 = przeciwnik.pobierzPociskDoWystrzelenia();
                if (p2 != null) { // jakiś pocisk został wystrzelony
                    pociski.add(p2);
                }
            }

            silnikfizyczny.updatePociski(pociski, gracz, przeciwnicy);
            if (gracz.GetHP() <= 0) {
                gracz.CzyZyje = false;
            }
            UI.aktualizuj(gracz.GetHP());

        } else if (!gracz.CzyZyje) {

            timer.stop();
            JOptionPane.showMessageDialog(null, "Game Over, you died");
        } else {
            timer.stop();
            JOptionPane.showMessageDialog(null, "You won");
        }
    }
    public void startGry() {
        czyGraAktywna = true;
        UI.setVisible(true);
        silnikgraficzny.zmienPanel("gra");
        requestFocusInWindow();
        repaint();
    }

    public void pokazMenu() {
        czyGraAktywna = false;
        UI.setVisible(false);
        silnikgraficzny.zmienPanel("manu");
        repaint();
    }

}