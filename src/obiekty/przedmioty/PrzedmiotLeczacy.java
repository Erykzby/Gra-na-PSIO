package obiekty.przedmioty;

import istoty.statystyki.Statystyki;

public class PrzedmiotLeczacy extends Przedmiot {
    public final int wartosc;

    public PrzedmiotLeczacy(int x, int y, String nazwa, int wartosc) {
        super(x, y, nazwa);
        this.wartosc = wartosc;
    }

    @Override
    void uzyj(Statystyki statystyki) {
        statystyki.zmienHP(this.wartosc);
        this.czyUzyty = true;
    }
}
