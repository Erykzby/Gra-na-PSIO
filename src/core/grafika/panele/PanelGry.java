package core.grafika.panele;

import core.Settings;
import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pocisk;

import java.awt.*;
import java.util.ArrayList;

public class PanelGry extends UIPanel {
    private Gracz gracz;
    private ArrayList<Przeciwnik> przeciwnicy;
    private ArrayList<Pocisk> pociski;

    public PanelGry(Gracz gracz, ArrayList<Przeciwnik> przeciwnicy, ArrayList<Pocisk> pociski) {
        this.gracz = gracz;
        this.przeciwnicy = przeciwnicy;
        this.pociski = pociski;
    }

    @Override
    public void rysuj(Graphics2D g) {
        Graphics2D g2d = (Graphics2D) g.create(); //bez tego nie działa UIGracza

        rysujTlo(g2d);
        gracz.rysuj(g2d);

        for (Przeciwnik przeciwnik : przeciwnicy) {
            przeciwnik.rysuj(g2d);
        }

        for (Pocisk p : pociski) {
            p.rysuj(g2d);
        }

        g2d.dispose();
    }

    private void rysujTlo(Graphics2D g2d) {
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(0, 0, Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC);
    }
}