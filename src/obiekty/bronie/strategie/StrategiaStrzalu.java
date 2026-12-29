package obiekty.bronie.strategie;
import java.util.List;
import istoty.Istota;
import obiekty.bronie.Bron;
import obiekty.bronie.Pocisk;
public interface StrategiaStrzalu {
    List<Pocisk> strzelaj(Bron bron, Istota strzelajacy, int celX, int celY);
}
