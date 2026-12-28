package istoty.statystyki;

public class PoleStatystyk<T> {
    protected T wartosc;

    public PoleStatystyk(T wartosc) {
        this.wartosc = wartosc;
    }

    public T getWartosc() {
        return this.wartosc;
    }

    public void setWartosc(T nowaWartosc) {
        if (nowaWartosc == null)
            throw new IllegalArgumentException("Pole nie może być null");
        
        this.wartosc = nowaWartosc;
    }
}
