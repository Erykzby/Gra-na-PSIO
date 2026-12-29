package core.exceptions;

import obiekty.przedmioty.TypPrzedmiotu;

public class OutOfItemException extends Exception {
    public final TypPrzedmiotu typ;

    public OutOfItemException(TypPrzedmiotu typ) {
        this.typ = typ;
    }

    @Override
    public String getMessage() {
        return "W ekwipunku nie nie ma więcej przedmiotów typu " + this.typ;
    }
}
