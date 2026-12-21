package core.fizyka;

import java.util.List;

import istoty.Gracz;
import istoty.Istota;
import istoty.Przeciwnik;

public class SilnikRuchuIstot implements PodSilnikFizyczny {
    private final Gracz gracz;
    private final List<Przeciwnik> przeciwnicy;

    protected SilnikRuchuIstot(Gracz gracz, List<Przeciwnik> przeciwnicy) {
        this.gracz = gracz;
        this.przeciwnicy = przeciwnicy;
    }

    public void update() {
        this.updatePrzeciwnicy();
        this.updateGracz();
        this.usunPokonanychPrzeciwnikow();
    }

    private void updatePrzeciwnicy() {
        for (Przeciwnik przeciwnik : this.przeciwnicy) {
            this.updateIstota(przeciwnik);
        }
    }

    private void updateGracz() {
        this.updateIstota(gracz);
    }

    private void updateIstota(Istota istota) {
        Ruch ruchIstoty = istota.pobierzNastepnyRuch();
        this.wprowadzKorektyWRuchuIstoty(ruchIstoty, istota);
        istota.update(ruchIstoty);
    }

    private void wprowadzKorektyWRuchuIstoty(Ruch ruch, Istota istota) {
        KorektorRuchu.skorygujRuchWzgledemMapy(ruch, istota);

        // sprawdzenie czy ruch nie spowoduje kolizji z inną istotą
        for (Przeciwnik przeciwnik : przeciwnicy) {
            KorektorRuchu.skorygujRuchWzgledemIstoty(ruch, istota, przeciwnik);
        }

        KorektorRuchu.skorygujRuchWzgledemIstoty(ruch, istota, gracz);
    }

    private void usunPokonanychPrzeciwnikow() {
        this.przeciwnicy.removeIf(przeciwnik -> !przeciwnik.czyZyje());
    }
}
