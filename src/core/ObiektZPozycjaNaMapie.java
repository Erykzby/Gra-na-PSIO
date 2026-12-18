package core;

public interface ObiektZPozycjaNaMapie {
    double getsrodekX();

    double getsrodekY();

    boolean czyWewnatrzHitboxu(double x, double y);

    boolean czyWewnatrzHitboxu(ObiektZPozycjaNaMapie o);
}
