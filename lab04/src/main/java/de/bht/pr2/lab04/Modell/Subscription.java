package de.bht.pr2.lab04.Modell;
import java.io.Serializable;

public class Subscription implements Serializable{
    private Student student;
    private Course course;

    public Subscription(Student student, Course course){
        this.student = student;
        this.course = course;
    }

    //Getter
    public Student getStudent() {
        return student;
    }
    public Course getCourse() {
        return course;
    }

    //Setter
    public void setStudent(Student student) { this.student = student; }
    public void setCourse(Course course) {
        this.course = course;
    }
}
