package obiekty.przedmioty;

import istoty.statystyki.TypStatystyk;

public class PrzedmiotLeczacy extends Przedmiot {
    public PrzedmiotLeczacy(int x, int y, String nazwa, int wartosc) {
        super(x, y, nazwa, TypStatystyk.HP, wartosc);
    }
}
