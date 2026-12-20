package de.bht.pr2.lab03.model;

import java.util.Objects;

public abstract class AbstractBuch {

    // Gemeinsame Attribute
    private String titel;
    private String typ;
    private double preis;
    private int auflage;

    // Konstruktor
    public AbstractBuch(String titel, String typ, double preis, int auflage) {

        this.titel = titel;
        this.typ = typ;
        this.preis = preis;
        this.auflage = auflage;

    }

    // Getter
    public String getTitel() {
        return titel;
    }
    public String getTyp() {
        return typ;
    }
    public double getPreis() {
        return preis;
    }
    public int getAuflage() {
        return auflage;
    }

    @Override
    public String toString() {
        return "titel: " + titel + " // typ: " + typ + " // auflage: " + auflage;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof AbstractBuch)) {
            return false;
        }

        AbstractBuch other = (AbstractBuch) obj;

        return titel.equals(other.titel)
                && typ.equals(other.typ)
                && auflage == other.auflage;
    }

    @Override
    public int hashCode() {
        return Objects.hash(titel, typ, auflage);
    }
}