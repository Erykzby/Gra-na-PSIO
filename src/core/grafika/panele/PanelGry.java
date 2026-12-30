package core.grafika.panele;

import core.Settings;
import istoty.Gracz;
import istoty.przeciwnicy.Przeciwnik;
import obiekty.bronie.Pocisk;
import obiekty.przeszkody.Przeszkoda;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class PanelGry implements UIPanel {
    private Gracz gracz;
    private ArrayList<Przeciwnik> przeciwnicy;
    private ArrayList<Pocisk> pociski;
    private ArrayList<Przeszkoda> przeszkody;
    private BufferedImage tlo;


    public PanelGry(Gracz gracz, ArrayList<Przeciwnik> przeciwnicy, ArrayList<Pocisk> pociski, ArrayList<Przeszkoda> przeszkody) {
        this.gracz = gracz;
        this.przeciwnicy = przeciwnicy;
        this.pociski = pociski;
        this.przeszkody = przeszkody;

        getTlo();

    }

    @Override
    public void rysuj(Graphics2D g, int rozmiarEkranuX, int rozmiarEkranuY) {
        gracz.aktualizujRozmiarEkranu(rozmiarEkranuX, rozmiarEkranuY);
        Graphics2D g2d = (Graphics2D) g.create(); //bez tego nie działa UIGracza
        int kameraX = gracz.getSrodekX() , kameraY = gracz.getSrodekY() ;
        g2d.translate(rozmiarEkranuX/2,  rozmiarEkranuY/2);
        g2d.scale(gracz.getZoom(),gracz.getZoom() );
        g2d.translate(-kameraX, -kameraY);



        rysujTlo(g2d);
        gracz.rysuj(g2d);

        for (Przeciwnik przeciwnik : przeciwnicy) {
            przeciwnik.pobierzPozycjeGracza(gracz.getX(), gracz.getY());
            przeciwnik.rysuj(g2d);
        }

        for (Pocisk p : pociski) {
            p.rysuj(g2d);
        }
        for (Przeszkoda przeszkoda : przeszkody){
            przeszkoda.rysuj(g2d);
        }

        g2d.dispose();


    }

    @Override
    public void sprawdzKlikniecie(int x, int y) {
    }

    private void rysujTlo(Graphics2D g2d) {

        if (tlo != null) {
            g2d.drawImage(tlo, 0, 0, Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC, null);
        } else {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.fillRect(0, 0, Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC);
        }
    }

    public void getTlo(){
        try{
            this.tlo = ImageIO.read(new File("src/core/grafika/images/tlo_gry.jpg"));
        }catch (IOException e){
            e.getMessage();
        }
    }
}