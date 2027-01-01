package core.grafika.overlay;

import javax.imageio.ImageIO;
import javax.swing.*;

import core.Settings;
import obiekty.przedmioty.Ekwipunek;
import obiekty.przedmioty.ObserwatorEkwipunku;
import obiekty.przedmioty.TypPrzedmiotu;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;

public class PanelEkwipunku extends JPanel implements ObserwatorEkwipunku {
    private final Map<TypPrzedmiotu, ImageIcon> ikonyPrzedmiotow = new EnumMap<>(TypPrzedmiotu.class);
    private final Map<TypPrzedmiotu, PanelPrzedmiotu> panelePrzedmiotow = new EnumMap<>(TypPrzedmiotu.class);
    private final PanelWaluty panelWaluty;
    private final Ekwipunek ekwipunek;

    public PanelEkwipunku(Ekwipunek ekwipunek) {
        this.ekwipunek = ekwipunek;
        this.ekwipunek.dodajObserwatoraEkwipunku(this);

        this.zaladujIkonyPrzedmiotow();
        this.stworzPanelePrzedmiotow();
        this.panelWaluty = new PanelWaluty(this.ekwipunek.getIloscWaluty());
        super.add(panelWaluty);

        super.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        super.setOpaque(false);
    }

    private void zaladujIkonyPrzedmiotow() {
        final Map<TypPrzedmiotu, String> sciezkiDoIkonPrzedmiotow = new EnumMap<>(TypPrzedmiotu.class);
        sciezkiDoIkonPrzedmiotow.put(TypPrzedmiotu.LECZACY, "src/core/grafika/images/przedmioty/barszcz.png");
        sciezkiDoIkonPrzedmiotow.put(TypPrzedmiotu.PRZYSPIESZAJACY, "src/core/grafika/images/przedmioty/schabowy.png");

        for (TypPrzedmiotu typPrzedmiotu : sciezkiDoIkonPrzedmiotow.keySet()) {
            this.zaladujIkonePrzedmiotu(typPrzedmiotu, sciezkiDoIkonPrzedmiotow.get(typPrzedmiotu));
        }
    }

    private void zaladujIkonePrzedmiotu(TypPrzedmiotu typPrzedmiotu, String sciezka) {
        try {
            Image obraz = ImageIO.read(new File(sciezka));
            Image przeskalowanyObraz = obraz.getScaledInstance(Settings.Przedmiot.ROZMIAR, Settings.Przedmiot.ROZMIAR,
                    Image.SCALE_SMOOTH);
            this.ikonyPrzedmiotow.put(typPrzedmiotu, new ImageIcon(przeskalowanyObraz));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void stworzPanelePrzedmiotow() {
        int i = 1; // TODO zdefiniowac klawisze w settings
        for (TypPrzedmiotu typPrzedmiotu : TypPrzedmiotu.values()) {
            String klawisz = "" + i++;
            ImageIcon ikona = ikonyPrzedmiotow.get(typPrzedmiotu);
            int ilosc = this.ekwipunek.getIloscPrzedmiotu(typPrzedmiotu);
            PanelPrzedmiotu panelPrzedmiotu = new PanelPrzedmiotu(klawisz, ikona, ilosc);

            this.panelePrzedmiotow.put(typPrzedmiotu, panelPrzedmiotu);
            super.add(panelPrzedmiotu);
        }
    }

    @Override
    public void brakPrzedmiotu(TypPrzedmiotu typPrzedmiotu) {
        this.panelePrzedmiotow.get(typPrzedmiotu).probaUzyciaBrakujacegoPrzedmiotu();
    }

    @Override
    public void dodanoPrzedmiot(TypPrzedmiotu typPrzedmiotu) {
        this.zmianaIlosciPrzedmiotu(typPrzedmiotu);
    }

    @Override
    public void uzytoPrzedmiotu(TypPrzedmiotu typPrzedmiotu) {
        this.zmianaIlosciPrzedmiotu(typPrzedmiotu);
    }

    private void zmianaIlosciPrzedmiotu(TypPrzedmiotu typPrzedmiotu) {
        int ilosc = this.ekwipunek.getIloscPrzedmiotu(typPrzedmiotu);
        this.panelePrzedmiotow.get(typPrzedmiotu).aktualizujIlosc(ilosc);
    }

    @Override
    public void zmianaIlosciWaluty() {
        this.panelWaluty.aktualizuj(this.ekwipunek.getIloscWaluty());
    }
}
