package obiekty.bronie;

import core.Settings;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Point2D;

public class Pocisk {
    public final boolean wystrzelonyPrzezGracza;
    protected double x, y;
    protected int szerokosc, dlugosc;
    protected boolean czyAktywny;//czy pocisk jest aktywny (na mapie) i nadal ma być rysowany
    protected int celX;
    protected int celY;
    protected double pociskPredkoscX;//składowe prędkości
    protected double pociskPredkoscY;
    protected int obrazenia;

    public Pocisk(double x, double y, int celX, int celY, int obrazenia, double predkosc, boolean wystrzelonyPrzezGracza) {
        this.x = x;
        this.y = y;
        this.szerokosc = Settings.Pocisk.SZEROKOSC;
        this.dlugosc = Settings.Pocisk.DLUGOSC;

        this.czyAktywny = true;
        this.celX = celX;
        this.celY = celY;
        this.obrazenia = obrazenia;
        this.przeliczPredkoscSkladowe(predkosc); 
        this.wystrzelonyPrzezGracza = wystrzelonyPrzezGracza;
    }

    private void przeliczPredkoscSkladowe(double predkosc) {
        double c = getDystansDoCelu();
        if (c != 0) {
            double sinx = (this.celY - this.y) / c;
            double cosx = (this.celX - this.x) / c;
            this.pociskPredkoscX = predkosc * cosx;
            this.pociskPredkoscY = predkosc * sinx;
        }
    }

    private double getDystansDoCelu() {
        return Math.sqrt(Math.pow(this.celX - this.x, 2) + Math.pow(this.celY - this.y, 2));
    }

    public void update() {
        this.x += this.pociskPredkoscX;
        this.y += this.pociskPredkoscY;
    }

    public void rysuj(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillOval((int) this.x, (int) this.y, this.szerokosc, this.dlugosc);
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

    public Point2D getSrodek() {
        return new Point2D.Double(this.x, this.y);
    }
}
