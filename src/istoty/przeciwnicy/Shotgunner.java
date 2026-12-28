package istoty.przeciwnicy;

import core.Settings;
import core.grafika.animacje.AnimacjeShotgunnera;
import istoty.AI.AIShotgunnera;
import istoty.statystyki.StatystykiBazowe;
import obiekty.bronie.Pistolet;

public class Shotgunner extends Przeciwnik {
    public Shotgunner(int x, int y) {
        super(
            x,
            y,
            Settings.Shotgunner.ROZMIAR,
            Settings.Shotgunner.ROZMIAR,
            StatystykiBazowe.statystykiShotgunnera(),
            new Pistolet(), // TODO: do podmiany na shotguna po jego implementacji
            new AIShotgunnera(),
            new AnimacjeShotgunnera(),
            Settings.Shotgunner.ILOSC_WALUTY_ZA_POKONANIE
        );
    }
}
