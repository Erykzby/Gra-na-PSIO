package core;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;

import core.grafika.PanelGry;
import core.grafika.PanelMenu;
import core.grafika.SilnikGraficzny;
import core.grafika.UIGracza;
import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Pocisk;

public class Mapa extends JPanel {
    protected Gracz gracz;
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    private ArrayList<Przeciwnik> przeciwnicy = new ArrayList<>();
    private SilnikFizyczny silnikfizyczny = new SilnikFizyczny();
    private SilnikGraficzny silnikgraficzny = new SilnikGraficzny();
    private Timer timer;
    private UIGracza UI;
    private PanelGry panelGry;
    private boolean czyGraAktywna = false;
    private PanelMenu panelMenu;

    public Mapa() {
        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setBackground(Color.LIGHT_GRAY);
        this.setLayout(new BorderLayout());

        gracz = new Gracz(200, 200, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP, new Pistolet());

        UI = new UIGracza(gracz.GetHP());
        this.add(UI, BorderLayout.CENTER);
        UI.setVisible(false);

        for (int i = 0; i < 2; i++) {
            przeciwnicy.add(new Przeciwnik(
                    400 + i * 50,
                    200,
                    Settings.Gunner.ROZMIAR,
                    Settings.Gunner.ROZMIAR,
                    10,
                    new Pistolet(),
                    10
            ));
            this.addMouseListener(new Mysz(silnikgraficzny));
        }

        this.setFocusable(true);
        this.addKeyListener(gracz);
        this.addMouseListener(gracz);

        panelMenu = new PanelMenu(this::startGry);
        panelGry = new PanelGry(gracz, przeciwnicy, pociski);
        this.silnikgraficzny.dodajPanel("gra", panelGry);
        this.silnikgraficzny.dodajPanel("menu", panelMenu);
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