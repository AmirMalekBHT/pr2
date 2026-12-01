package de.bht.pr2.lab03.parser;

import de.bht.pr2.lab03.model.*;
import de.bht.pr2.lab03.Exceptions.BuchParseException;
import java.util.ArrayList;
import java.util.List;


public class BuchParser {

    public AbstractBuch parse(String rowData) throws BuchParseException, NumberFormatException  {

        String[] daten = rowData.split(";");

        if(daten.length < 4 || daten.length > 5) {
            throw new BuchParseException("Falsche Anzahl an Daten: " + rowData);
        }

        String titel = daten[0];
        String typ = daten[1];

        try {
            double preis = Double.parseDouble(daten[2]);
            int auflage = Integer.parseInt(daten[3]);

            if(typ.equals("Buch") && daten.length == 4) {

                return new Buch(titel, typ, preis, auflage);

            }else if(typ.equals("Ebuch") && daten.length == 5) {

                int tolinoVersion = Integer.parseInt(daten[4]);
                return new Ebuch(titel, typ, preis, auflage, tolinoVersion);

            }else if(typ.equals("Hoerbuch") && daten.length == 5) {

                String abspielmodus = daten[4];
                return new Hoerbuch(titel, typ, preis, auflage, abspielmodus);

            }else{
                throw new BuchParseException("Falscher Buchtyp oder falsches Format: " + rowData);
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
            return null;
        }

    }

    public List<AbstractBuch> parseAlle( List<String> soldBooksData) throws BuchParseException {

        List<AbstractBuch> soldBooks = new ArrayList<>();

        for (String rowData : soldBooksData) {
            AbstractBuch buch = parse(rowData);
            soldBooks.add(buch);
        }

        return soldBooks;
    }
}