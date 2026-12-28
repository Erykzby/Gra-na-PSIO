package obiekty.przedmioty;

import istoty.statystyki.TypStatystyk;

public class PrzedmiotPrzyspieszajacy extends Przedmiot {
    public PrzedmiotPrzyspieszajacy(int x, int y, String nazwa, int wartosc) {
        super(x, y, nazwa, TypStatystyk.PREDKOSC, wartosc);
    }
}
