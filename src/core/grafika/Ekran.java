package core.grafika;

import core.Mapa;
import core.Mysz;
import core.grafika.overlay.UIGracza;
import core.grafika.panele.PanelGry;
import core.grafika.panele.PanelMenu;
import core.grafika.panele.PanelStatystyka;
import core.grafika.panele.UIPanel;
import istoty.Gracz;
import core.Klawiatura;

import javax.swing.*;
import java.awt.*;

public class Ekran extends JPanel {
    private final Mapa mapa;
    private final SilnikGraficzny silnikGraficzny = new SilnikGraficzny();
    private final UIGracza UI;
    private volatile boolean Dziala;
    private int rozmiarX = getWidth();
    private int rozmiarY = getHeight();
    public Ekran() {
        this.mapa = new Mapa();

        this.setBackground(Color.BLACK);
        this.setPreferredSize(new Dimension(1200, 800));
        this.setLayout(new BorderLayout());
        this.setFocusable(true);

        this.addKeyListener(mapa.getGracz());
        this.addMouseListener(mapa.getGracz());
        this.addMouseListener(new Mysz(silnikGraficzny));
        this.addKeyListener(new Klawiatura(this));
        this.addMouseMotionListener(mapa.getGracz());
        this.addMouseWheelListener(mapa.getGracz());

        UIPanel panelMenu = new PanelMenu(this);
        UIPanel panelGry = new PanelGry(mapa.getGracz(), mapa.getPrzeciwnicy(), mapa.getPociski(), mapa.getPrzeszkody());
        UIPanel panelStatystyki = new PanelStatystyka(this);

        silnikGraficzny.dodajPanel("gra", panelGry);
        silnikGraficzny.dodajPanel("menu", panelMenu);
        silnikGraficzny.dodajPanel("statystyka", panelStatystyki);
        silnikGraficzny.zmienPanel("menu");

        UI = new UIGracza(mapa.getGracz().statystyki.getHP(), mapa.getGracz().getEfekty(), mapa.getGracz().ekwipunek);
        this.add(UI, BorderLayout.CENTER);
        UI.setVisible(false);
        Dziala = true;
        new Thread(this::start).start();


    }
    //nowy trochę lepszy timer niż ten wbudowany, ale też bardziej obciązający procka, naiwyżej się wytnie
    public void start(){
        double KlatkaDlug = 1000000000.0/60.0;
        double czyklatka = 0;
        double PoprzedniaKlatka = System.nanoTime();
        while (Dziala){
            double teraz = System.nanoTime();
            czyklatka = (teraz-PoprzedniaKlatka)/KlatkaDlug;
            if(czyklatka >=1){
                repaint();
                mapa.update();
                sprawdzStanGry();
                PoprzedniaKlatka +=KlatkaDlug;
            }

        }
    }

    private void sprawdzStanGry() {
        if (!mapa.czyCzyGraAktywna()) {
            return;
        }

        Gracz gracz = mapa.getGracz();
        UI.aktualizuj(gracz.statystyki.getHP());

        if (mapa.czyPrzegrana()) {
            Dziala = false;
            JOptionPane.showMessageDialog(this, "Game Over, you died");
        } else if (mapa.czyWygrana()) {
            Dziala = false;
            JOptionPane.showMessageDialog(this, "You won");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        rozmiarX = getWidth();
        rozmiarY = getHeight();
        super.paintComponent(g);
        silnikGraficzny.rysuj((Graphics2D) g, rozmiarX, rozmiarY);
        Toolkit.getDefaultToolkit().sync();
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