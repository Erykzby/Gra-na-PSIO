package core.fizyka;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import istoty.Gracz;
import istoty.przeciwnicy.Przeciwnik;
import obiekty.bronie.Pocisk;
import obiekty.przeszkody.Przeszkoda;

public class SilnikFizyczny {
    private final SilnikRuchuIstot silnikRuchuIstot;
    private final SilnikPociskow silnikPociskow;
    private final SilnikPrzeszkod silnikPrzeszkod;

    public SilnikFizyczny(Gracz gracz, List<Przeciwnik> przeciwnicy, List<Pocisk> pociski, List<Przeszkoda> przeszkody) {
        this.silnikRuchuIstot = new SilnikRuchuIstot(gracz, przeciwnicy);
        this.silnikPociskow = new SilnikPociskow(gracz, przeciwnicy, pociski);
        this.silnikPrzeszkod = new SilnikPrzeszkod(gracz, przeszkody);
    }

    public void update() {
        this.silnikRuchuIstot.update();
        this.silnikPociskow.update();
        this.silnikPrzeszkod.update();

    }
}
