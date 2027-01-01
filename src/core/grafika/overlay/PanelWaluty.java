package core.grafika.overlay;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;

import core.Settings;

public class PanelWaluty extends JPanel {
    private final JLabel ikonaLabel, iloscLabel;
    private final ImageIcon ikona = zaladujIkone();
    private Timer animacjaIlosciWaluty;

    protected PanelWaluty(int iloscWaluty) {
        this.ikonaLabel = new JLabel(ikona);
        super.add(ikonaLabel);

        this.iloscLabel = new JLabel("" + iloscWaluty);
        this.iloscLabel.setFont(new Font("Arial", Font.BOLD, (int) (this.ikona.getIconWidth() / 2)));;
        super.add(iloscLabel);

        super.setOpaque(false);
    }

    private ImageIcon zaladujIkone() {
        final String sciezka = "src/core/grafika/images/przedmioty/ziemniak.png";

        try {
            BufferedImage obraz = ImageIO.read(new File(sciezka));
            Image przeskalowanyObraz = obraz.getScaledInstance(Settings.Przedmiot.WALUTA_ROZMIAR,Settings.Przedmiot.WALUTA_ROZMIAR, Image.SCALE_SMOOTH);
            return new ImageIcon(przeskalowanyObraz);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void aktualizuj(int iloscWaluty) {
        this.iloscLabel.setText("" + iloscWaluty);
        
        if (this.animacjaIlosciWaluty != null)
            this.animacjaIlosciWaluty.stop();

        this.iloscLabel.setForeground(new Color(0x00B000));
        this.animacjaIlosciWaluty = new Timer(250, _ -> this.iloscLabel.setForeground(Color.DARK_GRAY));
        this.animacjaIlosciWaluty.setRepeats(false);
        this.animacjaIlosciWaluty.start();
    }
}
