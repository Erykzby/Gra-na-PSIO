package obiekty.bronie;

import core.Settings;

public class bronGracza extends Bron{
    public bronGracza() {
        // Przy takich ustawieniach gracz będzie strzelał co 15 klatek, czyli ok. 1/4 sekundy
        super(15, Settings.Pocisk.PREDKOSC*3, Settings.Bron.obrazeniaPistoleta);
    }
}
