package core;

import istoty.*;
import obiekty.bronie.Pocisk;

import java.util.ArrayList;

public class Mapa {
    private boolean czyGraAktywna = false;
    private final Gracz gracz;
    private final ArrayList<Pocisk> pociski = new ArrayList<>();
    private final ArrayList<Przeciwnik> przeciwnicy;
    private final SilnikFizyczny silnikFizyczny = new SilnikFizyczny();

    public Mapa() {
        this.gracz = KonstruktorIstot.stworzGracza();
        this.przeciwnicy = KonstruktorIstot.stworzSnajpera(3);
        this.przeciwnicy.addAll(KonstruktorIstot.stworzStrzelca(1));
    }

    public void update() {
        if (!czyGraAktywna) {
            return;
        }

        if (gracz.CzyZyje && !przeciwnicy.isEmpty()) {
            silnikFizyczny.update(gracz, przeciwnicy);

            Pocisk p = gracz.pobierzPociskDoWystrzelenia();
            if (p != null) {
                pociski.add(p);
            }

            for (Przeciwnik przeciwnik : przeciwnicy) {
                przeciwnik.update(gracz);

                Pocisk p2 = przeciwnik.pobierzPociskDoWystrzelenia();
                if (p2 != null) {
                    pociski.add(p2);
                }
            }

            silnikFizyczny.updatePociski(pociski, gracz, przeciwnicy);
            if (gracz.GetHP() <= 0) {
                gracz.CzyZyje = false;
            }
        }
    }

    public boolean czyCzyGraAktywna() { return czyGraAktywna; }
    public void setCzyGraAktywna(boolean aktywna) { this.czyGraAktywna = aktywna; }

    public boolean czyPrzegrana() { return !gracz.CzyZyje; }
    public boolean czyWygrana() { return gracz.CzyZyje && przeciwnicy.isEmpty(); }

    public Gracz getGracz() { return gracz; }
    public ArrayList<Przeciwnik> getPrzeciwnicy() { return przeciwnicy; }
    public ArrayList<Pocisk> getPociski() { return pociski; }

}