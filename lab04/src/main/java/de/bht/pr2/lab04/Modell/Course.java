package de.bht.pr2.lab04.Modell;
import java.io.Serializable;
import static java.util.Objects.hash;

public class Course implements Serializable{
    private String name;
    private String studyCourse;

    public Course(String name, String studiengang) {
        this.name = name;
        this.studyCourse = studiengang;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj instanceof Course) {
            Course c = (Course) obj;


            return this.getName().equals(c.getName());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return hash(name, studyCourse);
        }

    @Override
    public String toString() {
        return "name = " + name + ", studyCourse = " + studyCourse;
    }



    public void setName(String name) {
        this.name = name;
    }

    public void setStudyCourse(String studyCourse) {
        this.studyCourse = studyCourse;
    }

    public String getStudyCourse() {
        return studyCourse;
    }

    public String getName() {
        return name;
    }
}