package core.fizyka;

import istoty.Gracz;
import obiekty.przeszkody.Bloto;
import obiekty.przeszkody.Przeszkoda;
import obiekty.przeszkody.Pulapka;

import java.util.List;

public class SilnikPrzeszkod implements PodSilnikFizyczny{
    private Gracz gracz;
    private List<Przeszkoda> przeszkody;

    public SilnikPrzeszkod(Gracz gracz, List<Przeszkoda> przeszkody){
        this.gracz = gracz;
        this.przeszkody = przeszkody;
    }

    public void update() {
        sprawdzKolizjeZGraczem();
    }


    private void sprawdzKolizjeZGraczem() {
        for(Przeszkoda przeszkoda : this.przeszkody) {
            if (this.czyKolizja(przeszkoda, gracz)) {
                if (przeszkoda instanceof Pulapka efekt) {
                    efekt.zastosujEfekt(gracz);
                }
            }else{
                sprawdzWyjscieZblota(przeszkoda);
            }

        }
    }

    private void sprawdzWyjscieZblota(Przeszkoda przeszkoda){
        if(!this.czyKolizja(przeszkoda, gracz)){
            if(przeszkoda instanceof Bloto bloto && przeszkoda.getCzyBylaKolizja() == true){
                bloto.usunEfekt(this.gracz);
            }
        }


    }

    private boolean czyKolizja(Przeszkoda przeszkoda, Gracz gracz) {
        return przeszkoda.getHitbox().contains(gracz.getSrodekX(), gracz.getSrodekY());
    }
}
