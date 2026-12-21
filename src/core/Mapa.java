package core;

import istoty.*;
import obiekty.bronie.Pocisk;

import java.util.ArrayList;

import core.fizyka.SilnikFizyczny;

public class Mapa {
    private boolean czyGraAktywna = false;
    private final Gracz gracz;
    private final ArrayList<Pocisk> pociski = new ArrayList<>();
    private final ArrayList<Przeciwnik> przeciwnicy;
    private final SilnikFizyczny silnikFizyczny;

    public Mapa() {
        this.gracz = KonstruktorIstot.stworzGracza();
        this.przeciwnicy = KonstruktorIstot.stworzSnajpera(3);
        this.przeciwnicy.addAll(KonstruktorIstot.stworzStrzelca(3));

        this.silnikFizyczny = new SilnikFizyczny(gracz, przeciwnicy, pociski);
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

    public Gracz getGracz() { return gracz; }
    public ArrayList<Przeciwnik> getPrzeciwnicy() { return przeciwnicy; }
    public ArrayList<Pocisk> getPociski() { return pociski; }

}