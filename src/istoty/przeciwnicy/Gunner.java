package istoty.przeciwnicy;

import core.Settings;
import core.grafika.animacje.AnimacjeGunnera;
import istoty.AI.AIGunnera;
import istoty.statystyki.StatystykiBazowe;
import obiekty.bronie.Pistolet;

public class Gunner extends Przeciwnik {
    public Gunner(int x, int y) {
        super(
            x,
            y,
            Settings.Gunner.ROZMIAR,
            Settings.Gunner.ROZMIAR,
            StatystykiBazowe.statystykiGunnera(),
            new Pistolet(),
            new AIGunnera(),
            new AnimacjeGunnera(),
            Settings.Gunner.ILOSC_WALUTY_ZA_POKONANIE
        );
    }

}
