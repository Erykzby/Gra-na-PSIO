package core.fizyka;

import java.util.List;

import istoty.Gracz;
import istoty.przeciwnicy.Przeciwnik;
import obiekty.bronie.Pocisk;
import obiekty.przeszkody.Przeszkoda;

public class SilnikFizyczny {
    private final List<PodSilnikFizyczny> podSilnikiFizyczne;

    public SilnikFizyczny(Gracz gracz, List<Przeciwnik> przeciwnicy, List<Pocisk> pociski, List<Przeszkoda> przeszkody) {
        this.podSilnikiFizyczne = List.of(
            new SilnikRuchuIstot(gracz, przeciwnicy),
            new SilnikPociskow(gracz, przeciwnicy, pociski),
            new SilnikPrzeszkod(gracz, przeszkody)
        );
    }

    public void update() {
        this.podSilnikiFizyczne.forEach(silnik -> silnik.update());
    }
}
