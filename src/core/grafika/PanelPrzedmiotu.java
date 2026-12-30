package core.grafika;

import java.awt.Font;

import javax.swing.*;

public class PanelPrzedmiotu extends JPanel {
    private final JLabel klawiszLabel, ikonaLabel, iloscLabel;

    protected PanelPrzedmiotu(String klawisz, ImageIcon ikona, int ilosc) {
        this.setOpaque(false);

        this.klawiszLabel = new JLabel(klawisz);
        this.klawiszLabel.setFont(new Font("Arial", Font.BOLD, 15));
        this.klawiszLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 5));
        super.add(this.klawiszLabel);
        
        this.ikonaLabel = new JLabel(ikona);
        super.add(this.ikonaLabel);
        
        this.iloscLabel = new JLabel("x" + ilosc);
        this.iloscLabel.setFont(new Font("Arial", Font.BOLD, 20));
        this.iloscLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        super.add(this.iloscLabel);
    }

    protected void aktualizuj(int ilosc) {
        this.iloscLabel.setText("x" + ilosc);
    }
}
