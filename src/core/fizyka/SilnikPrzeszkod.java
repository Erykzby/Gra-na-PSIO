package core.fizyka;

import istoty.Gracz;
import obiekty.przeszkody.Przeszkoda;
import obiekty.przeszkody.Pulapka;

import java.util.List;

public class SilnikPrzeszkod implements PodSilnikFizyczny{
    private Gracz gracz;
    private List<Przeszkoda> przeszkody;
    private Pulapka aktywnaPulapka = null;
    private boolean naPulapce = false;

    public SilnikPrzeszkod(Gracz gracz, List<Przeszkoda> przeszkody){
        this.gracz = gracz;
        this.przeszkody = przeszkody;
    }

    public void update() {
        sprawdzKolizjeZGraczem();
    }

    private void sprawdzKolizjeZGraczem() {
        this.naPulapce = false;
        for (Przeszkoda przeszkoda : this.przeszkody) {
            if (this.czyKolizja(przeszkoda, gracz)) {
                if (przeszkoda instanceof Pulapka zEfektem) {
                    zEfektem.zastosujEfekt(gracz);
                    aktywnaPulapka = zEfektem;
                    naPulapce = true;
                }
            }
        }
        if (!naPulapce && aktywnaPulapka != null) {
            aktywnaPulapka.usunEfekt(gracz);
            aktywnaPulapka = null;
        }
    }

    private boolean czyKolizja(Przeszkoda przeszkoda, Gracz gracz) {
        return przeszkoda.getHitbox().contains(gracz.getSrodekX(), gracz.getSrodekY());
    }
}
