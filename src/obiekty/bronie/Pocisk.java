package obiekty.bronie;

import core.Settings;
import obiekty.Obiekt;

import java.awt.*;

public class Pocisk extends Obiekt {
    public final boolean wystrzelonyPrzezGracza;
    protected boolean czyAktywny;//czy pocisk jest aktywny (na mapie) i nadal ma być rysowany
    protected int celX;
    protected int celY;
    protected double pociskPredkoscX;//składowe prędkości
    protected double pociskPredkoscY;
    protected int obrazenia;

    public Pocisk(double x, double y, int celX, int celY, int obrazenia, double predkosc, boolean wystrzelonyPrzezGracza) {
        super(x, y, Settings.Pocisk.SZEROKOSC, Settings.Pocisk.DLUGOSC); 
        // w przyszłości jeśli będziemy chcieli dać różne wymiary dla różnyh pocisków to 
        // albo będziemy je przekazywać w konstruktorze albo zdefiniujemy w ustawieniach

        this.czyAktywny = true;
        this.celX = celX;
        this.celY = celY;
        this.obrazenia = obrazenia;
        this.przeliczPredkoscSkladowe(predkosc); 
        this.wystrzelonyPrzezGracza = wystrzelonyPrzezGracza;
    }

    private void przeliczPredkoscSkladowe(double predkosc) {
        double c = getDlugosc();
        if (c != 0) {
            double sinx = (this.celY - this.y) / c;
            double cosx = (this.celX - this.x) / c;
            this.pociskPredkoscX = predkosc * cosx;
            this.pociskPredkoscY = predkosc * sinx;
        }
    }

    public double getDlugosc() {
        return Math.sqrt(Math.pow(this.celX - this.x, 2) + Math.pow(this.celY - this.y, 2));
    }

    @Override
    public void update() {
        this.x += this.pociskPredkoscX;
        this.y += this.pociskPredkoscY;
    }

    @Override
    public void rysuj(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillOval((int) this.x, (int) this.y, this.szerokosc, this.wysokosc);
    }

    public boolean getczyAktywny() {
        return czyAktywny;
    }

    public void setCzyAktywny(boolean czyAktywny) {
        this.czyAktywny = czyAktywny;
    }

    public int getObrazenia() {
        return obrazenia;
    }
}
