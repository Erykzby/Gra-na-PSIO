package istoty.przeciwnicy;

import core.Settings;
import core.grafika.animacje.AnimacjeSnajpera;
import istoty.AI.AISnajpera;
import istoty.statystyki.StatystykiBazowe;
import obiekty.bronie.Snajperka;

public class Snajper extends Przeciwnik {
    public Snajper(int x, int y) {
        super(
            x,
            y,
            Settings.Snajper.ROZMIAR,
            Settings.Snajper.ROZMIAR,
            StatystykiBazowe.statystykiSnajpera(),
            new Snajperka(),
            new AISnajpera(),
            new AnimacjeSnajpera(),
            Settings.Snajper.ILOSC_WALUTY_ZA_POKONANIE
        );
    }
}
