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

    public int getIloscPrzedmiotu(TypPrzedmiotu typPrzedmiotu) {
        return this.ilosciPrzemiotow.get(typPrzedmiotu);
    }

    public void dodajPrzedmiot(TypPrzedmiotu typPrzedmiotu) {
        int ilosc = this.getIloscPrzedmiotu(typPrzedmiotu);
        this.ilosciPrzemiotow.replace(typPrzedmiotu, ilosc + 1);
    }

    public void uzyjPrzedmiotu(TypPrzedmiotu typPrzedmiotu, Statystyki statystykiDoModyfikacji) throws OutOfItemException {
        int ilosc = this.getIloscPrzedmiotu(typPrzedmiotu);
        if (ilosc <= 0)
            throw new OutOfItemException(typPrzedmiotu);

        this.przedmioty.get(typPrzedmiotu).uzyj(statystykiDoModyfikacji);
    }
}
