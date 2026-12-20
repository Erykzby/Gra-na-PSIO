package obiekty.bronie;

import core.Settings;
import istoty.Gracz;
import istoty.Istota;

import java.io.Serializable;

public abstract class Bron implements Serializable {//Narazie łatwiej będzie jeśli jeszcze nie będzie dziedziczyć po Obiekcie
    protected int czasOdnowienia;
    protected double predkoscPocisku;
    protected int obrazenia;

    protected Bron(int czasOdnowienia, double predkoscPocisku, int obrazenia) {
        this.czasOdnowienia = czasOdnowienia;
        this.predkoscPocisku = predkoscPocisku;
        this.obrazenia = obrazenia;
    }

    //Tworzenie i zwracanie pocisku
    protected Pocisk strzelaj(Istota strzelajacy, double celX, double celY, double predkosc, int obrazenia) {
        Pocisk pocisk = new Pocisk(
                strzelajacy.getsrodekX(),
                strzelajacy.getsrodekY(),
                Settings.Pocisk.SZEROKOSC,
                Settings.Pocisk.DLUGOSC,
                celX,
                celY,
                strzelajacy instanceof Gracz,
                obrazenia
        );
        pocisk.ustawPredkosc(predkosc);
        return pocisk;
    }

    public int getCzasOdnowieniaBazowy() {
        return czasOdnowienia;
    }
}
