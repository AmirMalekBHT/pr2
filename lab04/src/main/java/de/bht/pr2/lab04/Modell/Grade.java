package de.bht.pr2.lab04.Modell;
import java.io.Serializable;
import static java.util.Objects.hash;

public class Grade implements Serializable {

    private Subscription subscription;
    private double grade;



    public Grade(Subscription subscription, double grade) {
        this.subscription = subscription;
        this.grade = grade;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj instanceof Grade) {
            Grade g = (Grade) obj;
            return this.getGrade() == g.getGrade() && this. getSubscription().equals(g.getSubscription());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return hash(subscription, grade);
    }


    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    @Override
    public String toString() {
        return "Grade: " + grade;
    }
}
