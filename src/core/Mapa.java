package core;

import istoty.*;
import istoty.przeciwnicy.Przeciwnik;
import obiekty.bronie.Pocisk;

import java.util.ArrayList;

import core.fizyka.SilnikFizyczny;
import obiekty.przeszkody.Przeszkoda;
import obiekty.przeszkody.Pulapka;

public class Mapa {
    private boolean czyGraAktywna = false;
    private final SilnikFizyczny silnikFizyczny;

    private final Gracz gracz;
    private final ArrayList<Pocisk> pociski = new ArrayList<>();
    private final ArrayList<Przeciwnik> przeciwnicy = new ArrayList<>();
    private final ArrayList<Przeszkoda> przeszkody = new ArrayList<>();

    public Mapa() {
        this.gracz = Fabryka.stworzGracza();
        this.przeciwnicy.addAll(Fabryka.stworzSnajperow(1));
        this.przeciwnicy.addAll(Fabryka.stworzStrzelcow(1));
        this.przeciwnicy.addAll(Fabryka.stworzShotgunnerow(1));
        this.przeszkody.add(Fabryka.stworzBloto());
        this.przeszkody.add(Fabryka.stworzCiernie());

        this.silnikFizyczny = new SilnikFizyczny(gracz, przeciwnicy, pociski, przeszkody);
    }

    public void update() {
        if (!czyGraAktywna) {
            return;
        }

        if (gracz.czyZyje() && !przeciwnicy.isEmpty()) {
            this.silnikFizyczny.update();
        }
    }

    public boolean czyCzyGraAktywna() { return czyGraAktywna; }
    public void setCzyGraAktywna(boolean aktywna) { this.czyGraAktywna = aktywna; }

    public boolean czyPrzegrana() { return !gracz.czyZyje(); }
    public boolean czyWygrana() { return gracz.czyZyje() && przeciwnicy.isEmpty(); }

    public Gracz getGracz() { return this.gracz; }
    public ArrayList<Pocisk> getPociski() { return this.pociski; }
    public ArrayList<Przeciwnik> getPrzeciwnicy() { return this.przeciwnicy; }
    public ArrayList<Przeszkoda> getPrzeszkody() { return przeszkody; }
}