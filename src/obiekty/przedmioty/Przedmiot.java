package obiekty.przedmioty;

import core.Settings;
import obiekty.Obiekt;

public abstract class Przedmiot extends Obiekt {
    public final String nazwa;

    public Przedmiot(int x, int y, String nazwa) {
        super(x, y, Settings.Przedmiot.ROZMIAR_PRZEDMIOTU, Settings.Przedmiot.ROZMIAR_PRZEDMIOTU);
        this.nazwa = nazwa;
    }
}
