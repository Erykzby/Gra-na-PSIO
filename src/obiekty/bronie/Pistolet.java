package obiekty.bronie;

import core.Settings;

public class Pistolet extends Bron {
    public Pistolet() {
        // Przy takich ustawieniach pistolet będzie strzelał co 60 klatek, czyli ok. 1 sekunde
        super(60, Settings.Pocisk.PREDKOSC, Settings.Bron.obrazeniaPistoleta);
    }
}
