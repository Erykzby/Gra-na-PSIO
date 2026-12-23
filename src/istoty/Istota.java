package istoty;

import core.fizyka.Ruch;
import obiekty.bronie.Pocisk;
import obiekty.bronie.Bron;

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
    protected Rectangle hitbox;

    protected Bron bron;
    protected Queue<Pocisk> pociskiDoWystrzelenia = new ArrayDeque<>();
    protected int licznikKlatekDoStrzalu = 0;

    public Istota(int x, int y, int szerokosc, int wysokosc, int predkosc, int HP, Bron bron) {
        this.x = x;
        this.y = y;
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
        this.predkosc = predkosc;
        this.HP = HP;
        this.bron = bron;
        this.hitbox = new Rectangle(this.x, this.y, szerokosc, wysokosc);
    }

    // Zwraca ruch jaki dana istota chce wykonać
    public abstract Ruch pobierzNastepnyRuch();
    public abstract void rysuj(Graphics g);

    // Wykonuje ruch już skorygowany przez silnik fizyczny
    public void update(Ruch r) {
        this.x += r.deltaX;
        this.y += r.deltaY;
        this.hitbox.setLocation(this.x, this.y);
        this.licznikKlatekDoStrzalu++;
    }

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

    public int getSrodekX() {
        return this.x + this.szerokosc / 2;
    }

    public int getSrodekY() {
        return this.y + this.wysokosc / 2;
    }

    public int getPredkosc() {
        return this.predkosc;
    }

    public int GetHP() {
        return HP;
    }

    public void zadajObrazenia(int obrazenia) {
        this.HP -= obrazenia;
    }

    public boolean czyZyje() {
        return this.HP > 0;
    }

    public Bron getBron() {
        return this.bron;
    }

    public Rectangle getHitbox() {
        return this.hitbox;
    }

    public Pocisk pobierzPociskDoWystrzelenia() {
        return this.pociskiDoWystrzelenia.poll();
    }

    // Jeśli można wystrzelić pocisk to dodajemy go do kolejki
    public void sprobujWystrzelicPocisk(int celX, int celY) {
        // Cooldown zablokował strzał
        if (this.licznikKlatekDoStrzalu < this.bron.getCzasOdnowienia()) {
            return;
        }

        this.licznikKlatekDoStrzalu = 0;
        this.pociskiDoWystrzelenia.add(this.bron.strzelaj(this, celX, celY));
    }

    public void setPredkosc(int predkosc) {
        this.predkosc = predkosc;
    }
}
