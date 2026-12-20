package de.bht.pr2.lab04.Modell;
import java.io.Serializable;

public class Grade implements Serializable {

    private Subscription subscription;
    private double grade;



    public Grade(Subscription subscription, double grade) {
        this.subscription = subscription;
        this.grade = grade;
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
