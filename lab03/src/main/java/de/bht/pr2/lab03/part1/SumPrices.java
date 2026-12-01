package de.bht.pr2.lab03.part1;
import de.bht.pr2.lab03.model.*;
import de.bht.pr2.lab03.parser.BuchParser;
import de.bht.pr2.lab03.store.BookStore;
import de.bht.pr2.lab03.Exceptions.BuchParseException;

import java.util.List;
import java.util.Locale;


public class SumPrices {

  public static void main(String[] args)throws BuchParseException {
    /* Das Ergebnis der Berechnungen sollte sein:

    Summe Buch:     € 381.88
    Summe Ebuch:    € 255.82
    Summe Hoerbuch: € 344.58
    Summe Alle:     € 982.28
   */


    List<String> soldBooksData = BookStore.getSoldBooks();
    BuchParser parser = new BuchParser();


    List<AbstractBuch> soldBooks = parser.parseAlle(soldBooksData);

    double summeBuch = 0;
    double summeEbuch = 0;
    double summeHoerbuch = 0;


    for (AbstractBuch buch : soldBooks) {
      if (buch instanceof Buch) {
        summeBuch += buch.getPreis();

      } else if (buch instanceof Ebuch) {
        summeEbuch += buch.getPreis();

      } else if (buch instanceof Hoerbuch) {
        summeHoerbuch += buch.getPreis();

      }
    }

    double summeAlle = summeBuch + summeEbuch + summeHoerbuch;

    System.out.println("Summe Buch: " + summeBuch);
    System.out.println("Summe Ebuch: " + summeEbuch);
    System.out.println("Summe Hoerbuch: " + summeHoerbuch);
    System.out.println("Summe Alle: " + summeAlle);
  }
}
