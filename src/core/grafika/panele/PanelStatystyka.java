package core.grafika.panele;

import core.Settings;
import core.grafika.Ekran;
import core.grafika.PrzyciskWMenu;

import java.awt.*;

public class PanelStatystyka extends UIPanel{
    private Ekran ekran;
    private PrzyciskWMenu przyciskCofnij;

    public PanelStatystyka(Ekran ekran){
        this.ekran = ekran;
        this.przyciskCofnij = new PrzyciskWMenu(30, 700, "Cofnij", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
    }
    @Override
    public void rysuj(Graphics2D g) {
        g.setColor(Color.darkGray);
        g.fillRect(0, 0, Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC);

        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.setColor(Color.WHITE);
        g.drawString("Ilość przeciwników na mapie: " + this.ekran.getMapa().getPrzeciwnicy().size(), 30, 100);
        g.drawString("Prędkość gracza: " + this.ekran.getMapa().getGracz().getgpredkosc(), 30, 200);
        g.drawString("HP gracza: " + this.ekran.getMapa().getGracz().GetHP(), 30, 300);
        this.przyciskCofnij.rysujPrzycisk(g);
    }

    public void sprawdzKlikniecie(int x, int y) {
        if (przyciskCofnij.contains(x, y)) {
            this.ekran.pokazMenu();
            }

    }
}
