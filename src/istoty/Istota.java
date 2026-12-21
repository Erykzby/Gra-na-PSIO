package istoty;

import core.fizyka.Ruch;
import obiekty.bronie.Pocisk;
import obiekty.bronie.StrategiaAtaku;

import java.awt.*;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Queue;

public abstract class Istota implements Serializable {
    protected int x;
    protected int y;
    protected int szerokosc;
    protected int wysokosc;
    protected int HP;
    protected int predkosc;
    protected StrategiaAtaku strategiaAtaku;
    protected Queue<Pocisk> pociskiDoWystrzelenia = new ArrayDeque<>();
    protected int licznikKlatekDoStrzalu;
    protected Rectangle hitbox;

    public Istota(int x, int y, int szerokosc, int wysokosc, int predkosc, int HP, StrategiaAtaku strategiaAtaku) {
        this.x = x;
        this.y = y;
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
        this.predkosc = predkosc;
        this.HP = HP;
        this.strategiaAtaku = strategiaAtaku;
        this.hitbox = new Rectangle(this.x, this.y, szerokosc, wysokosc);
    }

    // Zwraca ruch jaki dana istota chce wykonać
    public abstract Ruch pobierzNastepnyRuch();

    // Wykonuje ruch już skorygowany przez silnik fizyczny
    public abstract void update(Ruch ruch);

    public abstract void rysuj(Graphics g);

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getSzerokosc() {
        return this.szerokosc;
    }

    public int getWysokosc() {
        return this.wysokosc;
    }

    public double getsrodekX() {
        return this.x + this.szerokosc / 2;
    }

    public double getsrodekY() {
        return this.y + this.wysokosc / 2;
    }

    public void zadajObrazenia(int obrazenia) {
        this.HP -= obrazenia;
    }

    // w ten sposób zarówno gracz i przeciwnicy strzelają w ten sam sposób co
    // łatwiej będzie odczytać z poziomu mapy.
    public Pocisk pobierzPociskDoWystrzelenia() {
        return this.pociskiDoWystrzelenia.poll();
    }

    public int GetHP() {
        return HP;
    }

    public Rectangle getHitbox() {
        return this.hitbox;
    }

    public StrategiaAtaku getStrategiaAtaku() {
        return strategiaAtaku;
    }

    public boolean czyZyje() {
        return this.HP > 0;
    }

    public int getPredkosc() {
        return this.predkosc;
    }
}
