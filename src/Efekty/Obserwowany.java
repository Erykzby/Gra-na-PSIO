package Efekty;

public interface Obserwowany {

   void dodajObserwatora(EfektyObserwator obserwator);
   void usunObserwatora(EfektyObserwator obserwator);
   void powiadomObserwatorow();
}
