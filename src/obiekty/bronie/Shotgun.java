package obiekty.bronie;

import obiekty.bronie.strategie.WachlarzStrzalow;

public class Shotgun extends Bron {
    public Shotgun() {
        super(90, 6.0, 4);
        setStrategia(new WachlarzStrzalow(5, 30.0));
    }
}