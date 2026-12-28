package obiekty.przedmioty;

import istoty.statystyki.Statystyki;

public class PrzedmiotPrzyspieszajacy extends Przedmiot {
    public final int wartosc;

    public PrzedmiotPrzyspieszajacy(int x, int y, String nazwa, int wartosc) {
        super(x, y, nazwa);
        this.wartosc = wartosc;
    }

    @Override
    void uzyj(Statystyki statystyki) {
        statystyki.zmienPredkosc(szerokosc);
        this.czyUzyty = true;
    }
}
