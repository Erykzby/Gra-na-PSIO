package core.grafika;

import core.Settings;

import java.awt.*;

public class PanelMenu extends UIPanel {
    private PrzyciskWMenu przyciskGraj;
    private PrzyciskWMenu przyciskWyjdz;

    //kiedy naciskamy na "graj" wyłowuje funcke startGry
    private Runnable naStart;

    public PanelMenu(Runnable naStart) {
        this.naStart = naStart;
        int srodekX = (Settings.Mapa.SZEROKOSC - Settings.PrzyciskWMenu.szerPrzycisku) / 2;

        przyciskGraj = new PrzyciskWMenu(srodekX, 240, "Graj", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
        przyciskWyjdz = new PrzyciskWMenu(srodekX, 420, "Wyjdź", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
    }


    @Override
    public void rysuj(Graphics2D g) {;
        g.setColor(Color.darkGray);
        g.fillRect(0, 0, Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC);

        przyciskGraj.rysujPrzycisk(g);
        przyciskWyjdz.rysujPrzycisk(g);
    }

    public void sprawdzKlikniecie(int x, int y) {
        if (przyciskGraj.contains(x, y)) {
            naStart.run();
        } else if (przyciskWyjdz.contains(x, y)) {
            System.exit(0);
        }
    }

}