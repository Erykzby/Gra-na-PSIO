package obiekty.przedmioty;

import java.util.EnumMap;
import java.util.Map;

import core.exceptions.OutOfItemException;
import istoty.statystyki.Statystyki;

public class Ekwipunek {
    private int iloscWaluty = 0;
    private final Map<TypPrzedmiotu, Integer> ilosciPrzemiotow = new EnumMap<>(TypPrzedmiotu.class);
    private final Map<TypPrzedmiotu, Przedmiot> przedmioty = new EnumMap<>(TypPrzedmiotu.class);

    public Ekwipunek() {
        this.przedmioty.put(TypPrzedmiotu.LECZACY, new PrzedmiotLeczacy());
        this.przedmioty.put(TypPrzedmiotu.PRZYSPIESZAJACY, new PrzedmiotPrzyspieszajacy());
    }

    public int getIloscWaluty() {
        return this.iloscWaluty;
    }

    public void dodajWalute(int ilosc) {
        this.iloscWaluty += ilosc;
    }

    public void dodajPrzedmiot(TypPrzedmiotu typPrzedmiotu) {
        this.zmienIloscPrzedmiotu(typPrzedmiotu, 1);
    }

    public void dodajPrzedmiot(TypPrzedmiotu typPrzedmiotu, int ile) {
        if (ile > 0)
            this.zmienIloscPrzedmiotu(typPrzedmiotu, ile);
    }

    public int getIloscPrzedmiotu(TypPrzedmiotu typPrzedmiotu) {
        Integer ilosc = this.ilosciPrzemiotow.get(typPrzedmiotu);
        return ilosc == null ? 0 : ilosc; // Zabezpieczenie przed NPE
    }

    private void zmienIloscPrzedmiotu(TypPrzedmiotu typPrzedmiotu, int oIle) {
        int ilosc = this.getIloscPrzedmiotu(typPrzedmiotu);
        this.ilosciPrzemiotow.put(typPrzedmiotu, ilosc + oIle);
    }

    public void uzyjPrzedmiotu(TypPrzedmiotu typPrzedmiotu, Statystyki statystyki) throws OutOfItemException {
        int ilosc = this.getIloscPrzedmiotu(typPrzedmiotu);
        if (ilosc <= 0)
            throw new OutOfItemException(typPrzedmiotu);

        this.przedmioty.get(typPrzedmiotu).uzyj(statystyki);
        this.zmienIloscPrzedmiotu(typPrzedmiotu, -1);
    }
}
