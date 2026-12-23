import core.grafika.Ekran;

import javax.swing.*;

public class Main {
    void main() {
        System.setProperty("sun.java2d.opengl", "true"); //To w 90% eliminuje stuttering
        JFrame window = new JFrame("Mateusz");//Tworzenie okna gry
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//Konieczna linia, żeby po zamknięciu okna program na pewno się skończył

        Ekran ekran = new Ekran();
    
        window.add(ekran);//Wstawianie panelu do okna
        window.pack();//Dopasowanie wymiarów
        window.setLocationRelativeTo(null);//Wyśrodkowanie okna na środku ekranu
        window.setVisible(true);//Okno widoczne dla użytkownika (domyślnie jest ukryte)
        window.setResizable(false);//Blokada przeciw zmianie rozmiaru okna myszą

    }
}