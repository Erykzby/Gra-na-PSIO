package core.fizyka;

import java.util.List;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pocisk;

public class SilnikFizyczny {
    private final SilnikRuchuIstot silnikRuchuIstot;
    private final SilnikPociskow silnikPociskow;

    public SilnikFizyczny(Gracz gracz, List<Przeciwnik> przeciwnicy, List<Pocisk> pociski) {
        this.silnikRuchuIstot = new SilnikRuchuIstot(gracz, przeciwnicy);
        this.silnikPociskow = new SilnikPociskow(gracz, przeciwnicy, pociski);
    }

    public void update() {
        this.silnikRuchuIstot.update();
        this.silnikPociskow.update();
    }
}
