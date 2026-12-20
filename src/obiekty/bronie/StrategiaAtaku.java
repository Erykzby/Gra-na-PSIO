package obiekty.bronie;

import istoty.Istota;

import java.io.Serializable;

//Główny interfejs wzorca Strategia:
public interface StrategiaAtaku extends Serializable {
    // Ta metoda będzie tworzyć pocisk i zwracać go
    Pocisk atakuj(Istota strzelajacy, double celX, double celY);

    // Potrzebujemy znać liczbę klatek timera, po których oddany zostanie kolejny strzał
    int getCzasOdnowienia();
    int getObrazenia();
}