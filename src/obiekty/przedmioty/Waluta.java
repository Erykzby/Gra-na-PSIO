package obiekty.przedmioty;

import java.awt.Color;
import java.awt.Graphics;

import core.Settings;
import obiekty.Obiekt;

public class Waluta extends Obiekt {
    public final int ilosc;

    public Waluta(int x, int y, int ilosc) {
        super(x, y, Settings.Przedmiot.ROZMIAR_WALUTY, Settings.Przedmiot.ROZMIAR_WALUTY);
        this.ilosc = ilosc;
    }

    @Override
    public void rysuj(Graphics g) {
        // TODO podpiac sprite, ewentualnie animacje do tego
        g.setColor(Color.MAGENTA);
        g.fillRect(x, y, szerokosc, wysokosc);
    }

    @Override
    public void update() {
    } // nic nie robi, czeka na zebranie
}
