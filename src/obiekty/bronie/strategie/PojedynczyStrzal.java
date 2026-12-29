package obiekty.bronie.strategie;
//Klasa reprezentująca strzał w formie zwykłej (pojedyncze wystrzały), a mogą być też inne sposoby na atak
import istoty.Gracz;
import istoty.Istota;
import obiekty.bronie.Bron;
import obiekty.bronie.Pocisk;
import java.util.List;
//Logika bron.strzelaj():
public class PojedynczyStrzal extends AbstrakcyjnaStrategiaStrzalu {
    public List<Pocisk> strzelaj(Bron bron, Istota strzelajacy, int celX, int celY) {
        return List.of(utworzPocisk(bron, strzelajacy, celX, celY));
    }
}