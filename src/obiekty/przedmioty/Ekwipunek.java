package obiekty.przedmioty;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import istoty.statystyki.Statystyki;

public class Ekwipunek {
    private int iloscWaluty = 0;
    private final Map<TypPrzedmiotu, Integer> ilosciPrzemiotow = new EnumMap<>(TypPrzedmiotu.class);
    private final Map<TypPrzedmiotu, Przedmiot> przedmioty = new EnumMap<>(TypPrzedmiotu.class);

    private final List<ObserwatorEkwipunku> obserwatorzyEkwipunku = new ArrayList<>();

    public Ekwipunek() {
        this.przedmioty.put(TypPrzedmiotu.LECZACY, new PrzedmiotLeczacy());
        this.przedmioty.put(TypPrzedmiotu.PRZYSPIESZAJACY, new PrzedmiotPrzyspieszajacy());
    }

    public void dodajObserwatoraEkwipunku(ObserwatorEkwipunku obserwator) {
        this.obserwatorzyEkwipunku.add(obserwator);
    }

    public void usunObserwatoraEkwipunku(ObserwatorEkwipunku obserwator) {
        this.obserwatorzyEkwipunku.remove(obserwator);
    }

    public int getIloscWaluty() {
        return this.iloscWaluty;
    }

    public void dodajWalute(int ilosc) {
        this.iloscWaluty += ilosc;
        this.obserwatorzyEkwipunku.forEach(ObserwatorEkwipunku::zmianaIlosciWaluty);
    }

    public void dodajPrzedmiot(TypPrzedmiotu typPrzedmiotu, int ile) {
        while (ile-- > 0)
            this.dodajPrzedmiot(typPrzedmiotu, 1);
    }

    public void dodajPrzedmiot(TypPrzedmiotu typPrzedmiotu) {
        this.zmienIloscPrzedmiotu(typPrzedmiotu, 1);
        this.obserwatorzyEkwipunku.forEach(o -> o.dodanoPrzedmiot(typPrzedmiotu));
    }

    private void zmienIloscPrzedmiotu(TypPrzedmiotu typPrzedmiotu, int oIle) {
        int ilosc = this.getIloscPrzedmiotu(typPrzedmiotu);
        this.ilosciPrzemiotow.put(typPrzedmiotu, ilosc + oIle);
    }

    public int getIloscPrzedmiotu(TypPrzedmiotu typPrzedmiotu) {
        Integer ilosc = this.ilosciPrzemiotow.get(typPrzedmiotu);
        return ilosc == null ? 0 : ilosc; // Zabezpieczenie przed NPE
    }

    public void uzyjPrzedmiotu(TypPrzedmiotu typPrzedmiotu, Statystyki statystyki) {
        int ilosc = this.getIloscPrzedmiotu(typPrzedmiotu);
        if (ilosc <= 0) {
            this.obserwatorzyEkwipunku.forEach(o -> o.brakPrzedmiotu(typPrzedmiotu));
            return;
        }

        this.przedmioty.get(typPrzedmiotu).uzyj(statystyki);
        this.zmienIloscPrzedmiotu(typPrzedmiotu, -1);
    }
}
