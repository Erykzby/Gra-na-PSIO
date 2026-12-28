package obiekty.przedmioty;

import java.util.ArrayList;
import java.util.List;

public class Ekwipunek {
    private int iloscWaluty = 0;
    private final List<Przedmiot> przedmioty = new ArrayList<>();

    public int getIloscWaluty() {
        return this.iloscWaluty;
    }

    public void dodajWalute(int ilosc) {
        this.iloscWaluty += ilosc;
    }

    public void dodajPrzedmiot(Przedmiot przedmiot) {
        this.przedmioty.add(przedmiot);
    }

    public void uzyjPrzedmiotu() {
        
    }
}
