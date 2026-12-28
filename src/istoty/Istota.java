package istoty;

import Efekty.Efekty;
import core.fizyka.Ruch;
import obiekty.bronie.Pocisk;
import obiekty.bronie.Bron;
import istoty.statystyki.Statystyki;
import istoty.statystyki.StatystykiBazowe;
import Efekty.EfektyObserwator;
import Efekty.Efekt;

import java.awt.*;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Queue;


public abstract class Istota implements Serializable, EfektyObserwator {
    protected int x;
    protected int y;
    protected int szerokosc;
    protected int wysokosc;
    protected Rectangle hitbox;
    public final Statystyki statystyki;

    protected Bron bron;
    protected Queue<Pocisk> pociskiDoWystrzelenia = new ArrayDeque<>();
    protected int licznikKlatekDoStrzalu = 0;

    protected Efekty efekty;

    public Istota(int x, int y, int szerokosc, int wysokosc, Statystyki statystyki, Bron bron) {
        this.x = x;
        this.y = y;
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
        this.statystyki = statystyki;
        this.bron = bron;
        this.hitbox = new Rectangle(this.x, this.y, szerokosc, wysokosc);
        this.efekty = new Efekty();
        this.efekty.dodajObserwatora(this);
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

    public void zadajObrazenia(int obrazenia) {
        this.statystyki.zwiekszHP(-obrazenia);
    }

    public boolean czyZyje() {
        return this.statystyki.getHP() > 0;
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

    public Efekty getEfekty() { return efekty; }

    public void zmienionoEfekt(Efekty efekty) {
        this.zresetujPredkoscDoDomyslnej();
        for(Efekt efekt : efekty.getAktywneEfekty()){
            efekt.zastosujEfekt(this);
        }
    }

    private void zresetujPredkoscDoDomyslnej() {
        int predkoscDomyslna = StatystykiBazowe.statystykiIstoty(this).getPredkosc();
        this.statystyki.zwiekszPredkosc(predkoscDomyslna - this.statystyki.getPredkosc());
    }

    // Jeśli można wystrzelic pocisk to dodajemy go do kolejki
    public void sprobujWystrzelicPocisk(int celX, int celY) {
        // Cooldown zablokował strzał
        if (this.licznikKlatekDoStrzalu < this.bron.getCzasOdnowienia()) {
            return;
        }

        this.licznikKlatekDoStrzalu = 0;
        this.pociskiDoWystrzelenia.addAll(this.bron.strzelajWiele(this, celX, celY));
    }//addAll, żeby obsłużyć też strategie wielopociskowe
}
