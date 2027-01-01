package obiekty.przedmioty;

public interface ObserwatorEkwipunku {
    void dodanoPrzedmiot(TypPrzedmiotu typPrzedmiotu);
    void uzytoPrzedmiotu(TypPrzedmiotu typPrzedmiotu);
    void brakPrzedmiotu(TypPrzedmiotu typPrzedmiotu);
    void zmianaIlosciWaluty();
}
