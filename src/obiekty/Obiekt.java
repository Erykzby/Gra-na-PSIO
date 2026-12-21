package obiekty;

import java.awt.*;

public abstract class Obiekt {
    protected double x;
    protected double y;
    protected int szerokosc;
    protected int wysokosc;

    public Obiekt(double x, double y, int szerokosc, int wysokosc) {
        this.x = x;
        this.y = y;
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
    }

    public abstract void update();

    public abstract void rysuj(Graphics g);

    public double getSrodekX() {
        return this.x + this.szerokosc / 2;
    }

    public double getSrodekY() {
        return this.y + this.wysokosc / 2;
    }
}
