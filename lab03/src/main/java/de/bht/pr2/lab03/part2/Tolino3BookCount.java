package de.bht.pr2.lab03.part2;

import de.bht.pr2.lab03.Exceptions.BuchParseException;
import de.bht.pr2.lab03.model.AbstractBuch;
import de.bht.pr2.lab03.model.Ebuch;
import de.bht.pr2.lab03.parser.BuchParser;
import de.bht.pr2.lab03.store.BookStore;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Tolino3BookCount {

  public static void main(String[] args) throws BuchParseException {
    /* Das Ergebnis der Berechnungen sollte sein:
    Anzahl Ebuecher bei Tolino 3: 9
     */
    List<String> soldBooksData = BookStore.getSoldBooks();
    BuchParser parser = new BuchParser();
    List<AbstractBuch> soldBooks = parser.parseAlle(soldBooksData);

    int anzahlTolino3 = 0;
    List<Ebuch> tolio3Ebucher = new ArrayList<>();

    for(AbstractBuch buch : soldBooks){
      if (buch instanceof Ebuch &&
              ((Ebuch) buch).getTolinoVersion() == 3) {
        anzahlTolino3++;
        tolio3Ebucher.add( (Ebuch)buch );
      }
    }
    System.out.println("Anzahl Tolino 3 versionen: " +anzahlTolino3);
    System.out.println("folgende Bücher sind dabei: ");

    for (Ebuch ebuch: tolio3Ebucher){
      System.out.println(ebuch);
    }
  }
}
