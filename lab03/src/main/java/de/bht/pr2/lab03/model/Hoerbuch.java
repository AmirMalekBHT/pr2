package de.bht.pr2.lab03.model;

public class Hoerbuch extends AbstractBuch {

    private String abspielmodus;

    public Hoerbuch(String titel, String typ, double preis, int auflage, String abspielmodus) {

        super(titel, typ, preis, auflage);
        this.abspielmodus = abspielmodus;
    }
    @Override
    public String toString() {
        return super.toString() + " // preis: " + this.getPreis()  + " // abspielmodus: " + this.getAbspielmodus();
    }

    public String getAbspielmodus() {
        return abspielmodus;
    }
    public void setAbspielmodus(String abspielmodus) {
        this.abspielmodus = abspielmodus;
    }
}