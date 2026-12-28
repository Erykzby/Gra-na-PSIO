package obiekty.przedmioty;

import java.awt.Graphics;

import core.Settings;
import istoty.statystyki.Statystyki;
import istoty.statystyki.TypStatystyk;
import obiekty.Obiekt;

public abstract class Przedmiot extends Obiekt {
    public final String nazwa;
    public final TypStatystyk statystykaKtorejDotyczy;
    public final int wartosc;
    private boolean czyUzyty = false;

    public Przedmiot(int x, int y, String nazwa, TypStatystyk statystyka, int wartosc) {
        super(x, y, Settings.Przedmiot.ROZMIAR, Settings.Przedmiot.ROZMIAR);
        this.nazwa = nazwa;
        this.statystykaKtorejDotyczy = statystyka;
        this.wartosc = wartosc;
    }
    
    public boolean czyUzyty() {
        return this.czyUzyty;
    }

    void uzyj(Statystyki statystyki) {
        statystyki.zwiekszWartoscStatystyki(statystykaKtorejDotyczy, wartosc);
        this.czyUzyty = true;
    }

    @Override
    public void update() {
        // TODO po najechaniu w sklepie myszką pokazywac info o efekcie przedmiotu
    }

    @Override
    public void rysuj(Graphics g) {
        // TODO sprite, wyswietlanie w sklepie, wyswietlanie w ekwipunku
    }
}
