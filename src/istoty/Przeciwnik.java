package istoty;

import core.Settings;
import core.fizyka.Ruch;
import obiekty.bronie.StrategiaAtaku;

import java.awt.*;

public class Przeciwnik extends Istota {
    private int licznikKlatekDoStrzalu;
    private final int moc;
    private final AIPrzeciwnika AI;
    private int licznikdokoncakroku;
    private int licznikdokoncadrogi;
    private int nrkroku;

    public Przeciwnik(
            int x,
            int y,
            int szerokosc,
            int wysokosc,
            int HP,
            StrategiaAtaku strategiaAtaku,
            int moc

    ) {

        super(x, y, szerokosc, wysokosc, Settings.Gracz.PREDKOSC - 2, HP, strategiaAtaku);
        this.moc = moc;
        this.licznikKlatekDoStrzalu = 0;
        this.AI = new AIPrzeciwnika();
        this.AI.generujtrase();
        this.licznikdokoncakroku = 0;
        this.licznikdokoncadrogi = 0;
        this.nrkroku = 0;
    }

    // Metoda pozwala ustawić lub podmienić strategię ataku w trakcie gry
    public void ustawStrategieAtaku(StrategiaAtaku nowaStrategia) {
        this.strategiaAtaku = nowaStrategia;
        this.licznikKlatekDoStrzalu = 0;
    }

    public int getObrazenia() {
        return this.getStrategiaAtaku().getObrazenia();
    }

    public int getMoc() {
        return moc;
    }

    @Override
    public Ruch pobierzNastepnyRuch() {
        Ruch r = new Ruch(
                AI.listakrokow.get(nrkroku).get(1) * predkosc, // zmiana po x dla kroku od AI
                AI.listakrokow.get(nrkroku).get(2) * predkosc // zmiana po y dla kroku od AI
        );

        licznikdokoncakroku++;
        licznikdokoncadrogi++;
        if (licznikdokoncakroku == AI.listakrokow.get(nrkroku).get(0)) {
            nrkroku++;
            licznikdokoncakroku = 0;
        }
        if (licznikdokoncadrogi == AI.getDlugoscwykonywaniadrogi()) {
            AI.generujtrase();
            licznikdokoncadrogi = 0;
            nrkroku = 0;
        }

        return r;
    }

    @Override
    public void update(Ruch r) {
        this.x += r.deltaX;
        this.y += r.deltaY;
        this.hitbox.setLocation(this.x, this.y);
    }

    @Override
    public void rysuj(Graphics g) {
        // Tymczasowy prostokąt dla przeciwnika przed wstawieniem pixel arta
        g.setColor(Color.RED);
        g.fillRect(this.x, this.y, this.szerokosc, this.wysokosc);
        // tymczasowe wyswietlanie HP przeciwnika dla zobrazowania
        g.setColor(Color.BLACK);
        g.drawString("" + this.HP, (int) (this.x + this.getsrodekX()) / 2, (int) this.getsrodekY());
    }

    // Jeśli można wystrzelić pocisk to dodajemy go do kolejki
    public void sprobujWystrzelicPociskWIstote(Istota cel) {
        // Sprawdzenie czy na pewno strategia ataku oraz cel istnieją
        if (strategiaAtaku == null || cel == null) {
            return;
        }

        // Cooldown zablokował strzał
        if (++licznikKlatekDoStrzalu < strategiaAtaku.getCzasOdnowienia()) {
            return;
        }

        licznikKlatekDoStrzalu = 0;
        this.pociskiDoWystrzelenia.add(strategiaAtaku.strzelaj(this, cel.getsrodekX(), cel.getsrodekY()));
    }
}
