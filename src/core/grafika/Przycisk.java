package core.grafika;

import java.awt.*;

public abstract class Przycisk extends Rectangle {
    protected String tekst;
    protected Color kolor;


    public Przycisk(int x, int y, int szerokosc, int dlugosc ,String tekst, Color kolor) {
        super(x, y, szerokosc, dlugosc);
        this.tekst = tekst;
        this.kolor = kolor;
    }


    abstract void rysujPrzycisk(Graphics2D g);

}
