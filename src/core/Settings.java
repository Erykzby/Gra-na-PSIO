package core;


public final class Settings {
    private Settings() {
    } // zablokowanie możliwości tworzenia instancji klasy

    public static final class Mapa {
        public static final int SZEROKOSC = 1600;
        public static final int WYSOKOSC = 1200;
    }

    public static final class Gracz {
        public static final int MAX_HP = 100;
        public static final int ROZMIAR = 40;
        public static final int PREDKOSC = 5;
    }

    public static final class Pocisk {
        public static final double PREDKOSC = 5;
        public static final int SZEROKOSC = 5;
        public static final int DLUGOSC = 5;
        public static final int OBRAZENIA = 5;
    }

    public static final class Gunner {
        public static final int MAX_HP = 10;
        public static final int ROZMIAR = 40;
        public static final int PREDKOSC = 3;
        public static final double MNOZNIKTRUDNOSCI = 1.2;
        public static final int ILOSC_WALUTY_ZA_POKONANIE = 5;
    }
    public static final class Snajper {
        public static final int MAX_HP = 10;
        public static final int ROZMIAR = 40;
        public static final int PREDKOSC = 3;
        public static final double MNOZNIKTRUDNOSCI = 1.2;
        public static final int ILOSC_WALUTY_ZA_POKONANIE = 10;
    }
    public static final class Shotgunner {
        public static final int MAX_HP = 10;
        public static final int ROZMIAR = 40;
        public static final int PREDKOSC = 3;
        public static final double MNOZNIKTRUDNOSCI = 1.2;
        public static final int ILOSC_WALUTY_ZA_POKONANIE = 10;
    }

    public static final class PrzyciskWMenu {
        public static final int szerPrzycisku = 200;
        public static final int wysPrzycisku = 75;
        public static final int zaokrąglenie = 20;
    }

    public static final class Bron {
        public static final int obrazeniaPistoletu = 5;
        public static final int czasOdnowieniaPistoletu = 60;

        public static final int obrazeniaSnajperki = 20;
        public static final int czasOdnowieniaSnajperki = 150;
        public static final double mnoznikPredkosciSnajperki = 2.2;

        public static final int obrazeniaShotguna = 4;
        public static final int czasOdnowieniaShotguna = 90;
        public static final double predkoscPociskuShotguna = 6.0;
        public static final int liczbaPociskowShotguna = 5;
        public static final double rozrzutKatShotguna = 30.0;

        public static final int obrazeniaPierscieniowki = 6;
        public static final int czasOdnowieniaPierscieniowki = 120;
        public static final double predkoscPociskuPierscieniowki = 5.5;
        public static final int liczbaPociskowPierscieniowki = 16;
    }

    public static final class Przedmiot {
        public static final int ROZMIAR = 80;
        public static final int WALUTA_ROZMIAR = 60;
        public static final int LECZACY_DODWANE_HP = 30;
        public static final int PRZYSPIESZAJACY_DODAWANA_PREDKOSC = 2;
    }

    public static final class Przeszkody{
        public static final class StogSiana{
            public static final int szerokosc = 50;
            public static final int dlugosc = 50;
        }
        public static final class Bloto{
            public static final int zmianaPredkosci = 3;
            public static final int szerokosc = 150;
            public static final int dlugosc = 150;
            public static final int czasOdnowienia = 1;
        }
        public static final class Ciernie{
            public static final int szerokosc = 50;
            public static final int dlugosc = 50;
            public static final int obrazenia = 1;
            public static final int czasOdnowienia = 100;
        }
    }
}
