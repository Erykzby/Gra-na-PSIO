package core.grafika;

import javax.imageio.ImageIO;
import javax.swing.*;

import obiekty.przedmioty.Ekwipunek;
import obiekty.przedmioty.TypPrzedmiotu;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;

public class PanelEkwipunku extends JPanel {
    private final Map<TypPrzedmiotu, ImageIcon> ikonyPrzedmiotow = new EnumMap<>(TypPrzedmiotu.class);
    private final Ekwipunek ekwipunek;

    public PanelEkwipunku(Ekwipunek ekwipunek) {
        this.ekwipunek = ekwipunek;
        this.zaladujIkonyPrzedmiotow();

        super.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        super.setOpaque(false);
        int i = 1;
        for (TypPrzedmiotu typPrzedmiotu : TypPrzedmiotu.values()) {
            JLabel klawiszLabel = new JLabel("" + i++);
            super.add(klawiszLabel);
            
            ImageIcon ikona = this.ikonyPrzedmiotow.get(typPrzedmiotu);
            JLabel label = new JLabel(ikona);
            super.add(label);
            
            int ilosc = ekwipunek.getIloscPrzedmiotu(typPrzedmiotu);
            JLabel iloscLabel = new JLabel("" + ilosc);
            super.add(iloscLabel);
        }
    }

    private void zaladujIkonyPrzedmiotow() {
        final Map<TypPrzedmiotu, String> sciezkiDoIkonPrzedmiotow = new EnumMap<>(TypPrzedmiotu.class);
        sciezkiDoIkonPrzedmiotow.put(TypPrzedmiotu.LECZACY, "src/core/grafika/images/Ciernie.png");
        sciezkiDoIkonPrzedmiotow.put(TypPrzedmiotu.PRZYSPIESZAJACY, "src/core/grafika/images/Błoto.png");

        for (TypPrzedmiotu typPrzedmiotu : sciezkiDoIkonPrzedmiotow.keySet()) {
            this.zaladujIkonePrzedmiotu(typPrzedmiotu, sciezkiDoIkonPrzedmiotow.get(typPrzedmiotu));
        }
    }

    private void zaladujIkonePrzedmiotu(TypPrzedmiotu typPrzedmiotu, String sciezka) {
        try {
            BufferedImage obraz = ImageIO.read(new File(sciezka));
            Image przeskalowanyObraz = obraz.getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            this.ikonyPrzedmiotow.put(typPrzedmiotu, new ImageIcon(przeskalowanyObraz));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void aktualizuj() {
        
    }
}
