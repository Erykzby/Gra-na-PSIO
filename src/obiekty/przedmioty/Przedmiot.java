package obiekty.przedmioty;

import istoty.statystyki.Statystyki;
import istoty.statystyki.TypStatystyk;

public abstract class Przedmiot implements Comparable<Przedmiot> {
    public final TypPrzedmiotu typPrzedmiotu;
    public final TypStatystyk statystykaKtorejDotyczy;
    public final int wartosc;

    public Przedmiot(TypPrzedmiotu typPrzedmiotu, TypStatystyk statystyka, int wartosc) {
        this.typPrzedmiotu = typPrzedmiotu;
        this.statystykaKtorejDotyczy = statystyka;
        this.wartosc = wartosc;
    }
    
    void uzyj(Statystyki statystyki) {
        statystyki.zwiekszWartoscStatystyki(statystykaKtorejDotyczy, wartosc);
    }

    @Override
    public int compareTo(Przedmiot drugiPrzedmiot) {
        return this.typPrzedmiotu.compareTo(drugiPrzedmiot.typPrzedmiotu);
    }
}
