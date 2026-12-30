package Efekty;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Efekty implements Obserwowany{

    private Set<Efekt> aktywneEfekty = new HashSet<>();

    private ArrayList<EfektyObserwator> obserwatorzy = new ArrayList<EfektyObserwator>();

    public void dodajObserwatora(EfektyObserwator obserwator) {
        obserwatorzy.add(obserwator);
    }

    public void usunObserwatora(EfektyObserwator obserwator) {
        obserwatorzy.remove(obserwator);

    }

    @Override
    public void powiadomObserwatorow() {
        for(EfektyObserwator obserwator : obserwatorzy){
            obserwator.zmienionoEfekt(this);
        }
    }

    public void dodajEfekt(Efekt efekt){
        //przy dodaniu efektu zwraca true jeśli wcześniej ten efekt nie był aktywny.
        if(aktywneEfekty.add(efekt)){
            powiadomObserwatorow();
        }
    }

    public void usunEfekt(Efekt efekt){
        if(aktywneEfekty.remove(efekt)){
            powiadomObserwatorow();
        }
    }

    public Set<Efekt> getAktywneEfekty() {
        return aktywneEfekty;
    }
}
