package core.grafika.overlay;

import java.awt.Font;

import javax.swing.*;

public class PanelPrzedmiotu extends JPanel {
    private final JLabel klawiszLabel, ikonaLabel, iloscLabel;
    private final int rozmiarIkony;

    protected PanelPrzedmiotu(String klawisz, ImageIcon ikona, int ilosc) {
        this.rozmiarIkony = ikona.getIconWidth();

        this.klawiszLabel = new JLabel(klawisz);
        this.klawiszLabel.setFont(new Font("Arial", Font.BOLD, rozmiarIkony / 3));
        this.klawiszLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, rozmiarIkony / 2, 0));
        super.add(this.klawiszLabel);

        this.ikonaLabel = new JLabel(ikona);
        super.add(this.ikonaLabel);

        this.iloscLabel = new JLabel("x" + ilosc);
        this.iloscLabel.setFont(new Font("Arial", Font.BOLD, (rozmiarIkony / 3) + 10));
        this.iloscLabel.setBorder(BorderFactory.createEmptyBorder(rozmiarIkony / 4, 0, 0, 0));
        super.add(this.iloscLabel);

        super.setOpaque(false);
    }

    protected void aktualizuj(int ilosc) {
        this.iloscLabel.setText("x" + ilosc);
    }
}
