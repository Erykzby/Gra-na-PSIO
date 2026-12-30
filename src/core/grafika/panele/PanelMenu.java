package core.grafika.panele;

import core.Mapa;
import core.Settings;
import core.grafika.Ekran;
import core.grafika.PrzyciskWMenu;

import java.awt.*;

public class PanelMenu implements UIPanel {
    private PrzyciskWMenu przyciskGraj;
    private PrzyciskWMenu przyciskWyjdz;
    private PrzyciskWMenu przyciskStatystyka;
    private Ekran ekran;

    public PanelMenu(Ekran ekran) {
        this.ekran = ekran;

        przyciskGraj = new PrzyciskWMenu(30, 140, "Graj", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
        przyciskStatystyka = new PrzyciskWMenu(30, 230, "Statystyka", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
        przyciskWyjdz = new PrzyciskWMenu(30, 320, "Wyjdź", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
    }

    @Override
    public void rysuj(Graphics2D g, int rozmiarEkranuX, int rozmiarEkranuY) {;
        g.setColor(Color.darkGray);
        g.fillRect(0, 0, rozmiarEkranuX, rozmiarEkranuY);

        przyciskGraj.rysujPrzycisk(g);
        przyciskStatystyka.rysujPrzycisk(g);
        przyciskWyjdz.rysujPrzycisk(g);

        rysujNapis(g);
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

    public void rysujNapis(Graphics2D g){
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.setColor(Color.WHITE);
        g.drawString("Mateusz", Settings.Mapa.SZEROKOSC/2, Settings.Mapa.WYSOKOSC/2);
    }

}