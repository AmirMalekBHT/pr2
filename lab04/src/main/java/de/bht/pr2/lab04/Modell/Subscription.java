package de.bht.pr2.lab04.Modell;
import java.io.Serializable;

public class Subscription implements Serializable{
    private Student student;
    private Course course;

    public Subscription(Student student, Course course){
        this.student = student;
        this.course = course;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

}
