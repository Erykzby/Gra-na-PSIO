package obiekty.przedmioty;

import core.Settings;
import istoty.statystyki.TypStatystyk;

public class PrzedmiotPrzyspieszajacy extends Przedmiot {
    public PrzedmiotPrzyspieszajacy() {
        super(TypPrzedmiotu.PRZYSPIESZAJACY, TypStatystyk.PREDKOSC, Settings.Przedmiot.PRZYSPIESZAJACY_DODAWANA_PREDKOSC);
    }
}
