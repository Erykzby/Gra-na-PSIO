package obiekty.przedmioty;

import core.Settings;
import istoty.statystyki.TypStatystyk;

public class PrzedmiotLeczacy extends Przedmiot {
    public PrzedmiotLeczacy() {
        super(TypPrzedmiotu.LECZACY, TypStatystyk.HP, Settings.Przedmiot.LECZACY_DODWANE_HP);
    }
}
