package obiekty.bronie;

import core.Settings;

public class Snajperka extends Bron {
    public Snajperka() {
        // Atak co 150 klatek to ok. co 2,5s
        super(150, Settings.Pocisk.PREDKOSC *2.2, Settings.Bron.obrazeniaSnajperki);
    }
}
