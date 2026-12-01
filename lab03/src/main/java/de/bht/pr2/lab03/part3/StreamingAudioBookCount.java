package de.bht.pr2.lab03.part3;

import de.bht.pr2.lab03.Exceptions.BuchParseException;
import de.bht.pr2.lab03.model.AbstractBuch;
import de.bht.pr2.lab03.model.Ebuch;
import de.bht.pr2.lab03.model.Hoerbuch;
import de.bht.pr2.lab03.parser.BuchParser;
import de.bht.pr2.lab03.store.BookStore;

import java.util.ArrayList;
import java.util.List;

public class StreamingAudioBookCount {

  public static void main(String[] args) throws BuchParseException {
    /* Das Ergebnis der Berechnungen sollte sein:

    Anzahl Hoerbuecher per Streaming: 5

     */
    List<String> soldBooksData = BookStore.getSoldBooks();
    BuchParser parser = new BuchParser();
    List<AbstractBuch> soldBooks = parser.parseAlle(soldBooksData);

    int anzahlStreaming = 0;
    List<Hoerbuch> hoerbuecher = new ArrayList<>();

    for(AbstractBuch buch : soldBooks){
      if (buch instanceof Hoerbuch &&
              ((Hoerbuch) buch).getAbspielmodus().equals("Streaming")) {
        anzahlStreaming++;
        hoerbuecher.add( (Hoerbuch) buch );
      }
    }
    System.out.println("Anzahl Tolino 3 versionen: " +anzahlStreaming);
    System.out.println("folgende Bücher sind dabei: ");

    for (Hoerbuch hoerbuch: hoerbuecher){
      System.out.println(hoerbuch);
    }
  }
}
