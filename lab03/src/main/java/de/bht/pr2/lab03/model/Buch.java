package de.bht.pr2.lab03.model;

public class Buch extends AbstractBuch {

    public Buch(String titel, String typ, double preis, int auflage) {
        super(titel, typ, preis, auflage);
    }

    @Override
    public String toString() {
        return super.toString() + " // preis: " + this.getPreis();
    }
}