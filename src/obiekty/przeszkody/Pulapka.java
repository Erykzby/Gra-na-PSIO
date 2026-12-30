package obiekty.przeszkody;

import core.Settings;
import istoty.Gracz;

import java.awt.*;

public abstract class Pulapka extends Przeszkoda{
    private int czasOdnowienia;
    private long czasOstatniejAktywacji = 0;

    public Pulapka(int x, int y, int szerokosc, int wysokosc,String droga, int czasOdnowienia) {
        super(x, y, szerokosc, wysokosc, droga);
        this.czasOdnowienia = czasOdnowienia;
    }

    public void zastosujEfekt(Gracz gracz){
        long teraz = System.currentTimeMillis();
        if(teraz - this.czasOstatniejAktywacji >= this.czasOdnowienia){
            aktywujEfekt(gracz);
            this.czasOstatniejAktywacji = teraz;
        }
    }

    public void usunEfekt(Gracz gracz){
        zdejmijEfekt(gracz);
    }

    abstract void zdejmijEfekt(Gracz gracz);

    abstract void aktywujEfekt(Gracz gracz);

    public void rysuj(Graphics2D g) {
    }

    public void setCzasOdnowienia(int czasOdnowienia) {
        this.czasOdnowienia = czasOdnowienia;
    }

    public void setCzasOstatniejAktywacji(long czasOstatniejAktywacji) {
        this.czasOstatniejAktywacji = czasOstatniejAktywacji;
    }
}
