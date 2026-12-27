package istoty.statystyki;

import core.Settings;

public final class StatystykiBazowe {
    private StatystykiBazowe() { }

    public static Statystyki statystykiGracza() {
        return new Statystyki(Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP);
    }

    public static Statystyki statystykiSnajpera() {
        return new Statystyki(Settings.Snajper.PREDKOSC, Settings.Snajper.MAX_HP);
    }

    public static Statystyki statystykiGunnera() {
        return new Statystyki(Settings.Gunner.PREDKOSC, Settings.Gunner.MAX_HP);
    }

    public static Statystyki statystykiShotgunnera() {
        return new Statystyki(Settings.Shotgunner.PREDKOSC, Settings.Shotgunner.MAX_HP);
    }
}
