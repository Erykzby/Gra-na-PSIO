package core.fizyka;

import java.awt.geom.Point2D;
import java.util.List;

import core.Settings;
import istoty.Gracz;
import istoty.Istota;
import istoty.przeciwnicy.Przeciwnik;
import obiekty.bronie.Pocisk;

public class SilnikPociskow implements PodSilnikFizyczny {
    private final Gracz gracz;
    private final List<Przeciwnik> przeciwnicy;
    private final List<Pocisk> pociski;

    protected SilnikPociskow(Gracz gracz, List<Przeciwnik> przeciwnicy, List<Pocisk> pociski) {
        this.gracz = gracz;
        this.przeciwnicy = przeciwnicy;
        this.pociski = pociski;
    }

    @Override
    public void update() {
        this.wystrzelPociskiDoWystrzelenia();
        this.updatePociski();
        this.usunNieaktywnePociski();
    }

    private void wystrzelPociskiDoWystrzelenia() {
        this.wystrzelPocisk(gracz.pobierzPociskDoWystrzelenia());

        for (Przeciwnik przeciwnik : przeciwnicy) {
            przeciwnik.sprobujWystrzelicPocisk(gracz.getSrodekX(), gracz.getSrodekY());
            this.wystrzelPocisk(przeciwnik.pobierzPociskDoWystrzelenia());
        }
    }

    private void wystrzelPocisk(Pocisk pocisk) {
        if (pocisk == null) {
            return;
        }

        this.pociski.add(pocisk);
    }

    private void updatePociski() {
        for (Pocisk pocisk : this.pociski) {
            this.updatePocisk(pocisk);
        }
    }

    private void updatePocisk(Pocisk pocisk) {
        pocisk.update();

        // oznaczenie pocisku jako do usunięcia przy wyjsciu poza mape
        if (this.czyPozaMapa(pocisk)) {
            pocisk.setCzyAktywny(false);
            return;
        }

        this.sprawdzKolizjeZIstotami(pocisk);
    }

    private boolean czyPozaMapa(Pocisk pocisk) {
        Point2D srodek = pocisk.getSrodek();
        return this.czyPozaMapaWOsiX(srodek.getX()) || this.czyPozaMapaWOsiY(srodek.getY());
    }

    private boolean czyPozaMapaWOsiX(double x) {
        return x < 0 || x > Settings.Mapa.SZEROKOSC;
    }

    private boolean czyPozaMapaWOsiY(double y) {
        return y < 0 || y > Settings.Mapa.WYSOKOSC;
    }

    private void sprawdzKolizjeZIstotami(Pocisk pocisk) {
        if (pocisk.wystrzelonyPrzezGracza) {
            for (Przeciwnik przeciwnik : this.przeciwnicy) {
                this.sprawdzKolizjeZIstota(pocisk, przeciwnik);

                // po kolizji przerywamy pętle aby zaoszczędzić na dalszym sprawdzaniu
                if (!pocisk.getczyAktywny()) {
                    return;
                }
            }
        } else {
            this.sprawdzKolizjeZIstota(pocisk, gracz);
        }
    }

    private void sprawdzKolizjeZIstota(Pocisk pocisk, Istota istota) {
        if (this.czyKolizja(pocisk, istota)) {
            istota.zadajObrazenia(pocisk.getObrazenia());
            pocisk.setCzyAktywny(false); // oznaczenie pocisku jako do usuniecia
        }
    }

    private boolean czyKolizja(Pocisk pocisk, Istota istota) {
        return istota.getHitbox().contains(pocisk.getSrodek());
    }

    private void usunNieaktywnePociski() {
        this.pociski.removeIf(pocisk -> !pocisk.getczyAktywny());
    }
}
