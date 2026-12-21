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

    public Pocisk(int x, int y, int szerokosc, int wysokosc, int celX, int celY, boolean wystrzelonyPrzezGracza, int obrazenia) {
        super(x, y, szerokosc, wysokosc);
        this.czyAktywny = true;
        this.celX = celX;
        this.celY = celY;
        this.wystrzelonyPrzezGracza = wystrzelonyPrzezGracza;
        this.obrazenia = obrazenia;

        this.ustawPredkosc(Settings.Pocisk.PREDKOSC); // domyslna narazie dopoki bron nie ustawi swojej TODO danie tego do konstruktora
    }

    //Metoda potrzebna, aby poszczególne bronie mogły ustawić własną prędkość pocisku. Trzeba przeliczyć wszystko od nowa
    public void ustawPredkosc(double nowaPredkosc) {
        przeliczPredkoscSkladowe(nowaPredkosc);
    }

    //Wyznacza składowe prędkości X i Y na podstawie aktualnej prędkości oraz kierunku do celu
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
