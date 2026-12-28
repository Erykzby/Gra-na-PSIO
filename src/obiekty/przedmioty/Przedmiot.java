package obiekty.przedmioty;

import java.awt.Graphics;

import core.Settings;
import istoty.statystyki.Statystyki;
import obiekty.Obiekt;

public abstract class Przedmiot extends Obiekt {
    public final String nazwa;
    public boolean czyUzyty = false;

    public Przedmiot(int x, int y, String nazwa) {
        super(x, y, Settings.Przedmiot.ROZMIAR, Settings.Przedmiot.ROZMIAR);
        this.nazwa = nazwa;
    }
    
    abstract void uzyj(Statystyki statystyki); // modyfikuje przesłane statystyki po użyciu przedmiotu

    @Override
    public void update() {
        // TODO po najechaniu w sklepie myszką pokazywac info o efekcie przedmiotu
    }

    @Override
    public void rysuj(Graphics g) {
        // TODO sprite, wyswietlanie w sklepie, wyswietlanie w ekwipunku
    }
}
