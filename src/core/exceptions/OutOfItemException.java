package core.exceptions;

import obiekty.przedmioty.TypPrzedmiotu;

public class OutOfItemException extends Exception {
    public final TypPrzedmiotu typBrakujacegoPrzedmiotu;

    public OutOfItemException(TypPrzedmiotu typBrakujacegoPrzedmiotu) {
        this.typBrakujacegoPrzedmiotu = typBrakujacegoPrzedmiotu;
    }

    @Override
    public String getMessage() {
        return "W ekwipunku nie nie ma więcej przedmiotów typu " + this.typBrakujacegoPrzedmiotu;
    }
}
