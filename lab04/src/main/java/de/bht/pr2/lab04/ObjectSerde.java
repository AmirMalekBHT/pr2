package de.bht.pr2.lab04;

import de.bht.pr2.lab04.Modell.Certificate;
import de.bht.pr2.lab04.Modell.Grade;

import java.io.*;

public class ObjectSerde {

    public void serialize(Certificate certificate, String path) {

        try (
                FileOutputStream fos = new FileOutputStream(path);
                ObjectOutputStream oos = new ObjectOutputStream(fos)){

            oos.writeObject(certificate);

        } catch (IOException e) {
            throw new RuntimeException("Speichern fehlgeschlagen", e);
        }
    }


    public Certificate deserialize(String path) {

        try (
                FileInputStream fis = new FileInputStream(path);
                ObjectInputStream ois = new ObjectInputStream(fis)){

            Certificate certificate = (Certificate) ois.readObject();

            return certificate;

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Lesen fehlgeschlagen", e);
        }
    }

    public void exportiereAlsText(Certificate certificate, String path) {

        try (FileOutputStream fos = new FileOutputStream(path);
             OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
             BufferedWriter bw = new BufferedWriter(osw)) {

            bw.write("Zeugnis");
            bw.newLine();

            bw.write("Name: " + certificate.getStudent().getName());
            bw.newLine();

            bw.write("Matrikelnummer: "
                    + certificate.getStudent().getMatrikelnummer());
            bw.newLine();

            bw.newLine();

            for (Grade grade : certificate.getGrades()) {

                String fach = grade.getSubscription().getCourse().getName();

                bw.write(fach + ": " + grade.getGrade());
                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
