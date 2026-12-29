package de.bht.pr2.lab04.Modell;

import java.util.ArrayList;
import java.io.Serializable;
import static java.util.Objects.hash;

public class Certificate implements Serializable{
    private Student student;
    private ArrayList<Grade> grades;

    public Certificate(Student student){
        this.student = student;
        this.grades = new ArrayList<>();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj instanceof Certificate) {
            Certificate c = (Certificate) obj;

            return this.getStudent().equals(c.getStudent()) && this.getGrades().equals(c.getGrades());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return hash(student, grades);
    }

    public void addGrade(Grade grade){
        grades.add(grade);
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public ArrayList<Grade> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<Grade> grades) {
        this.grades = grades;
    }
}
