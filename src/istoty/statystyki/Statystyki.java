package istoty.statystyki;

public class Statystyki {
    private int predkosc, HP;
    private int predkoscDo;

    public Statystyki(int predkosc, int HP) {
        this.predkosc = predkosc;
        this.predkoscDo = this.predkosc;
        this.HP = HP;
    }

    // HP
    public int getHP() {
        return this.HP;
    }

    public void zmienHP(int zmiana) {
        this.HP += zmiana;
    }

    public void mnoznikNaHP(double mnoznik) {
        this.HP *= mnoznik;
    }

    // Predkosc
    public int getPredkosc() {
        return this.predkosc;
    }

    public void zmienPredkosc(int zmiana) {
        this.predkosc += zmiana;
    }

    public void mnoznikNaPredkosc(double mnoznik) {
        this.predkosc *= mnoznik;
    }

    public void resetujPredkosc() {
        this.predkosc = this.predkoscDo;
    }

    public void mnoznikNaWszystko(double mnoznik) {
        this.mnoznikNaHP(mnoznik);
        this.mnoznikNaPredkosc(mnoznik);
    }
}
