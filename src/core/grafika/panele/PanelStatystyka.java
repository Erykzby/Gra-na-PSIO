package core.grafika.panele;

import core.Settings;
import core.grafika.Ekran;
import core.grafika.PrzyciskWMenu;

import java.awt.*;

public class PanelStatystyka implements UIPanel{
    private Ekran ekran;
    private PrzyciskWMenu przyciskCofnij;

    public PanelStatystyka(Ekran ekran){
        this.ekran = ekran;
        this.przyciskCofnij = new PrzyciskWMenu(30, 700, "Cofnij", Color.MAGENTA, Settings.PrzyciskWMenu.zaokrąglenie);
    }
    @Override
    public void rysuj(Graphics2D g,int rozmiarEkranuX, int rozmiarEkranuY) {
        g.setColor(Color.darkGray);
        g.fillRect(0, 0, rozmiarEkranuX, rozmiarEkranuY);

        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.setColor(Color.WHITE);
        g.drawString("Ilość przeciwników na mapie: " + this.ekran.getMapa().getPrzeciwnicy().size(), 30, 100);
        g.drawString("Prędkość gracza: " + this.ekran.getMapa().getGracz().statystyki.getPredkosc(), 30, 200);
        g.drawString("HP gracza: " + this.ekran.getMapa().getGracz().statystyki.getHP(), 30, 300);
        this.przyciskCofnij.rysujPrzycisk(g);
    }

    public void sprawdzKlikniecie(int x, int y) {
        if (przyciskCofnij.contains(x, y)) {
            this.ekran.pokazMenu();
            }

    }
}
