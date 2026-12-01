package de.bht.pr2.lab03.part4;

import de.bht.pr2.lab03.Exceptions.BuchParseException;
import de.bht.pr2.lab03.model.AbstractBuch;
import de.bht.pr2.lab03.model.Buch;
import de.bht.pr2.lab03.model.Ebuch;
import de.bht.pr2.lab03.model.Hoerbuch;
import de.bht.pr2.lab03.parser.BuchParser;
import de.bht.pr2.lab03.store.BookStore;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GroupByBookType {

    public static void main(String[] args) throws BuchParseException {
    /* Das Ergebnis der Berechnungen sollte sein:

    Buecher Anzahl: 6
        Buch: 7 Minuten am Tag (2016)
        Buch: Der Heimweg (2016)
        Buch: Ohne Schuld (2020)
        Buch: Escape Room (2020)
        Buch: Der Heimweg (2020)
        Buch: Ohne Schuld (2016)
    Ebuecher Anzahl: 4
        Ebuch: Ohne Schuld (2020)
        Ebuch: Der Heimweg (2020)
        Ebuch: Zwei Handvoll Leben (2020)
        Ebuch: Kingsbridge - Der Morgen einer neuen Zeit (2020)
    Hoerbuecher Anzahl: 5
        Hoerbuch: QualityLand 2.0 (2019)
        Hoerbuch: Funken Mord (2018)
        Hoerbuch: QualityLand 2.0 (2018)
        Hoerbuch: Funken Mord (2019)
        Hoerbuch: Harry Potter - alle 7 Baende (2018)
         */

        List<String> soldBooksData = BookStore.getSoldBooks();
        BuchParser parser = new BuchParser();
        List<AbstractBuch> soldBooks = parser.parseAlle(soldBooksData);

        Set<Buch> uniqeBuecher = new HashSet<>();
        Set<Ebuch> uniqeEbuecher = new HashSet<>();
        Set<Hoerbuch> uniqeHoerbucher = new HashSet<>();

        for (AbstractBuch buch : soldBooks) {
            if (buch instanceof Buch) {
                uniqeBuecher.add((Buch) buch);

            } else if (buch instanceof Hoerbuch) {
                uniqeHoerbucher.add((Hoerbuch) buch);

            } else if (buch instanceof Ebuch) {
                uniqeEbuecher.add((Ebuch) buch);

            } else {
                throw new BuchParseException("Irgendwas ist schief gelaufen");
            }
        }

        System.out.println("Anzahl Buecher: " + uniqeBuecher.size());
        for (Buch buch : uniqeBuecher) {
            System.out.println(buch);
        }

        System.out.println();

        System.out.println("Anzahl Ebuecher: " + uniqeEbuecher.size());
        for (Ebuch ebuch : uniqeEbuecher) {
            System.out.println(ebuch);
        }

        System.out.println();

        System.out.println("Anzahl HoerBuecher: " + uniqeHoerbucher.size());
        for (Hoerbuch hoerbuch : uniqeHoerbucher) {
            System.out.println(hoerbuch);
        }

    }
}
