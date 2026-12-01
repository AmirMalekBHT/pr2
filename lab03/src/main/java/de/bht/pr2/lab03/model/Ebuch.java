package de.bht.pr2.lab03.model;

public class Ebuch extends AbstractBuch {

    private int tolinoVersion;

    public Ebuch(String titel, String typ, double preis, int auflage, int tolinoVersion) {

        super(titel, typ, preis, auflage);
        this.tolinoVersion = tolinoVersion;
    }
    @Override
    public String toString() {
        return super.toString() + " // preis: " + this.getPreis()  + " // tolinoVersion: " + this.getTolinoVersion();
    }


    public int getTolinoVersion() {
        return tolinoVersion;
    }
    public void setTolinoVersion(int tolinoVersion) {
        this.tolinoVersion = tolinoVersion;
    }
}