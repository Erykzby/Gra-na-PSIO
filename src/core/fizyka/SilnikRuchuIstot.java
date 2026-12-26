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
           int[] blokada = this.updateIstota(przeciwnik);
           if (blokada[0] != 0 || blokada[1] != 0 )przeciwnik.Generujtrasezwykluczeniem(blokada[0], blokada[1]);
           int[] czywstrefie1 =  przeciwnik.getAI().czywstrefie(przeciwnik.getX(), przeciwnik.getY(), gracz.getX(), gracz.getY(), 1);
            if ((czywstrefie1[0] != 0 || czywstrefie1[1] != 0) && !przeciwnik.getCzyKorekta()) {
                przeciwnik.Generujtrasezwykluczeniem(blokada[0], blokada[1]);
            }
        }
    }

    private void updateGracz() {
        this.updateIstota(gracz);
    }

    private int[] updateIstota(Istota istota) {
        Ruch ruchIstoty = istota.pobierzNastepnyRuch();
        int[] blokada = this.wprowadzKorektyWRuchuIstoty(ruchIstoty, istota);
        istota.update(ruchIstoty);
        return blokada;
    }

    private int[] wprowadzKorektyWRuchuIstoty(Ruch ruch, Istota istota) {
        int[] blokada = {0,0};
        blokada = KorektorRuchu.skorygujRuchWzgledemMapy(ruch, istota);

        // sprawdzenie czy ruch nie spowoduje kolizji z inną istotą
        for (Przeciwnik przeciwnik : przeciwnicy) {
            int korekta[]  =KorektorRuchu.skorygujRuchWzgledemIstoty(ruch, istota, przeciwnik);

            if(korekta[0] != 0 && blokada[0] != 0 && korekta[0] != blokada[0] && blokada[0] != 2) blokada[0] = 2;
            else if(korekta[0] != 0 && blokada[0] == 0) blokada[0] = korekta[0];
            if(korekta[1] != 0 && blokada[1] != 0 && korekta[1] != blokada[1] && blokada[1] != 2) blokada[1] = 2;
            else if(korekta[1] != 0 && blokada[1] == 0) blokada[1] = korekta[1];
        }

         int[] korekta = KorektorRuchu.skorygujRuchWzgledemIstoty(ruch, istota, gracz);

        if(korekta[0] != 0 && blokada[0] != 0 && korekta[0] != blokada[0] && blokada[0] != 2) blokada[0] = 2;
        else if(korekta[0] != 0 && blokada[0] == 0 ) blokada[0] = korekta[0];
        if(korekta[1] != 0 && blokada[1] != 0 && korekta[1] != blokada[1] && blokada[1] != 2) blokada[1] = 2;
        else if(korekta[1] != 0 && blokada[1] == 0) blokada[1] = korekta[1];
        return blokada;
    }

    private void usunPokonanychPrzeciwnikow() {
        this.przeciwnicy.removeIf(przeciwnik -> !przeciwnik.czyZyje());
    }
}
