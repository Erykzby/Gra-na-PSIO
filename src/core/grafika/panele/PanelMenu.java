package core.grafika.panele;

import core.Mapa;
import core.Settings;
import core.grafika.Ekran;
import core.grafika.PrzyciskWMenu;

import java.awt.*;

public class PanelMenu extends UIPanel {
    private PrzyciskWMenu przyciskGraj;
    private PrzyciskWMenu przyciskWyjdz;
    private PrzyciskWMenu przyciskStatystyka;

    private Ekran ekran;

    //kiedy naciskamy na "graj" wyłowuje funcke startGry

    public PanelMenu(Ekran ekran) {
        int srodekX = (Settings.Mapa.SZEROKOSC - Settings.PrzyciskWMenu.szerPrzycisku) / 2;

        this.ekran = ekran;

        przyciskGraj = new PrzyciskWMenu(srodekX, 140, "Graj", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
        przyciskStatystyka = new PrzyciskWMenu(srodekX, 380, "Statystyka", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
        przyciskWyjdz = new PrzyciskWMenu(srodekX, 620, "Wyjdź", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
    }

    @Override
    public void rysuj(Graphics2D g) {;
        g.setColor(Color.darkGray);
        g.fillRect(0, 0, Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC);

        przyciskGraj.rysujPrzycisk(g);
        przyciskStatystyka.rysujPrzycisk(g);
        przyciskWyjdz.rysujPrzycisk(g);
    }

    public void sprawdzKlikniecie(int x, int y) {
        if (przyciskGraj.contains(x, y)) {
            this.ekran.startGry();
        } else if (przyciskWyjdz.contains(x, y)) {
            this.ekran.getMapa().setCzyGraAktywna(false);
            System.exit(0);
        } else if (przyciskStatystyka.contains(x, y)){
            this.ekran.getSilnikGraficzny().zmienPanel("statystyka");
        }
    }

}