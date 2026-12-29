package de.bht.pr2.lab04.Modell;
import java.io.Serializable;
import static java.util.Objects.hash;

public class Student implements Serializable {
    private String name;
    private int matrikelnummer;

    public Student(String name, int matrikelnummer){
        this.name = name;
        this.matrikelnummer = matrikelnummer;
    }
    @Override
    public String toString() {
        return "Name: " +name + ", matrikelnummer: " +matrikelnummer;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj instanceof Student) {
            Student s = (Student) obj;

            return this.matrikelnummer == s.matrikelnummer
                    && this.getName().equals(s.name);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return hash(name, matrikelnummer);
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


}
