package de.bht.pr2.lab04.Modell;
import java.io.Serializable;
import static java.util.Objects.hash;

public class Subscription implements Serializable{
    private Student student;
    private Course course;

    public Subscription(Student student, Course course){
        this.student = student;
        this.course = course;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj instanceof Subscription) {
            Subscription s = (Subscription) obj;

            return this.getStudent().equals(s.getStudent()) && this.getCourse().equals(s.getCourse());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return hash(student, course);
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
