package de.bht.pr2.lab04.Modell;
import java.io.Serializable;

public class Student implements Serializable {
    private String name;
    private int matrikelnummer;

    public Student(String name, int matrikelnummer){
        this.name = name;
        this.matrikelnummer = matrikelnummer;
    }

    public void setMatrikelnummer(int matrikelnummer) {
        this.matrikelnummer = matrikelnummer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMatrikelnummer() {
        return matrikelnummer;
    }
    public String getName(){
        return name;
    }

    @Override
    public String toString() {
        return "Name: " +name + ", matrikelnummer: " +matrikelnummer;
    }
}
