package obiekty.bronie;

import istoty.Gracz;
import istoty.Istota;
import obiekty.bronie.strategie.PojedynczyStrzal;
import obiekty.bronie.strategie.StrategiaStrzalu;

import java.util.List;

public abstract class Bron {
    protected int czasOdnowienia;
    protected double predkoscPocisku;
    protected int obrazenia;
    private StrategiaStrzalu strategia = new PojedynczyStrzal();//Domyślnie ustawiam na pojedynczy strzał, bo większość broni tak działa

    protected Bron(int czasOdnowienia, double predkoscPocisku, int obrazenia) {
        this.czasOdnowienia = czasOdnowienia;
        this.predkoscPocisku = predkoscPocisku;
        this.obrazenia = obrazenia;
    }

    public List<Pocisk> strzelajWiele(Istota strzelajacy, int celX, int celY) {
        return this.strategia.strzelaj(this, strzelajacy, celX, celY);
    }

    public void setStrategia(StrategiaStrzalu strategia) {
        this.strategia = strategia;
    }

    public int getCzasOdnowienia() {
        return this.czasOdnowienia;
    }

    public int getObrazenia() {
        return this.obrazenia;
    }

    public double getPredkoscPocisku() {
        return predkoscPocisku;
    }
}
