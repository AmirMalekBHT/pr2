package de.bht.pr2.lab04.Modell;
import java.io.Serializable;

public class Course implements Serializable{
    private String name;
    private String studyCourse;

    public Course(String name, String studiengang) {
        this.name = name;
        this.studyCourse = studiengang;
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