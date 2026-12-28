package core.fizyka;

import java.util.List;

import istoty.Gracz;
import istoty.Istota;
import istoty.przeciwnicy.Przeciwnik;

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
        int[] blokada = KorektorRuchu.skorygujRuchWzgledemMapy(ruch, istota);

        // sprawdzenie czy ruch nie spowoduje kolizji z inną istotą
        for (Przeciwnik przeciwnik : przeciwnicy) {
            blokada = polaczBlokade(blokada, KorektorRuchu.skorygujRuchWzgledemIstoty(ruch, istota, przeciwnik));
        }
        blokada = polaczBlokade(blokada, KorektorRuchu.skorygujRuchWzgledemIstoty(ruch, istota, gracz));

        return blokada;
    }

    private int[] polaczBlokade(int[] blokada, int[] korekta) {
        for (int i = 0; i < 2; i++) {
            if (korekta[i] != 0) {
                if (blokada[i] == 0) blokada[i] = korekta[i];
                else if (blokada[i] != korekta[i]) blokada[i] = 2;
            }
        }
        return blokada;
    }

    private void usunPokonanychPrzeciwnikow() {
        this.dodajGraczowiWaluteZaPokonanychPrzeciwnikow();
        this.przeciwnicy.removeIf(przeciwnik -> !przeciwnik.czyZyje());
    }
    
    private void dodajGraczowiWaluteZaPokonanychPrzeciwnikow() {
        int iloscWalutyDoDodania = this.przeciwnicy.stream()
                .filter(p -> !p.czyZyje())
                .mapToInt(p -> p.nagrodaZaPokonanie)
                .sum();

        if (iloscWalutyDoDodania > 0)
            this.gracz.dodajWalute(iloscWalutyDoDodania);
    }
}
