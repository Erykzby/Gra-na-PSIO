package Efekty;

import istoty.Istota;

public class Spowolnienie implements Efekt{
    public Spowolnienie(){
    }


    @Override
    public void zastosujEfekt(Istota istota) {
        istota.statystyki.mnoznikNaPredkosc(0.5);
    }

    @Override
    public void usunEfekt(Istota istota) {
        istota.statystyki.mnoznikNaPredkosc(2);

    }
}
