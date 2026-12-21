package core;

import core.grafika.Ekran;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Klawiatura extends KeyAdapter {
    private Ekran ekran;

    public Klawiatura(Ekran ekran){
        this.ekran = ekran;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_ESCAPE && this.ekran.getMapa().czyCzyGraAktywna()){
            this.ekran.pokazMenu();
        }
        else{
            this.ekran.startGry();
        }
    }
}
