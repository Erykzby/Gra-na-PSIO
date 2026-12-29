package obiekty.bronie.strategie;
//Klasa reprezentująca strzał w formie zwykłej (pojedyncze wystrzały), a mogą być też inne sposoby na atak
import istoty.Gracz;
import istoty.Istota;
import obiekty.bronie.Bron;
import obiekty.bronie.Pocisk;
import java.util.List;
//Logika bron.strzelaj():
public class PojedynczyStrzal implements StrategiaStrzalu {
    public List<Pocisk> strzelaj(Bron bron, Istota strzelajacy, int celX, int celY) {
        return List.of(new Pocisk(
                strzelajacy.getSrodekX(),
                strzelajacy.getSrodekY(),
                celX,
                celY,
                bron.getObrazenia(),
                bron.getPredkoscPocisku(),
                strzelajacy instanceof Gracz
        ));
    }
}